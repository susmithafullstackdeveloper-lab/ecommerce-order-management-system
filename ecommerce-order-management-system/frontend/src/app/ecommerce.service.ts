import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Product } from './product.model';
import { OrderRequest } from './order.model';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class EcommerceService {
  private baseUrl = 'http://localhost:8081/api';

  constructor(private http: HttpClient) {}

  getProducts(): Observable<Product[]> {
    return this.http.get<Product[]>(`${this.baseUrl}/products`);
  }

  saveProduct(product: Product): Observable<Product> {
    return this.http.post<Product>(`${this.baseUrl}/products`, product);
  }

  deleteProduct(id: number): Observable<string> {
    return this.http.delete(`${this.baseUrl}/products/${id}`, { responseType: 'text' });
  }

  createOrder(order: OrderRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/orders`, order);
  }

  getOrders(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/orders`);
  }
}
