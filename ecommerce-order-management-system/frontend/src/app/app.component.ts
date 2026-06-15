import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Product } from './product.model';
import { OrderRequest } from './order.model';
import { EcommerceService } from './ecommerce.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.component.html'
})
export class AppComponent implements OnInit {
  products: Product[] = [];
  orders: any[] = [];
  product: Product = { name: '', brand: '', category: '', price: 0, stock: 0 };
  order: OrderRequest = { customerName: '', customerEmail: '', productId: 0, quantity: 1 };

  constructor(private ecommerceService: EcommerceService) {}

  ngOnInit(): void {
    this.loadProducts();
    this.loadOrders();
  }

  loadProducts(): void {
    this.ecommerceService.getProducts().subscribe(res => this.products = res);
  }

  loadOrders(): void {
    this.ecommerceService.getOrders().subscribe(res => this.orders = res);
  }

  saveProduct(): void {
    this.ecommerceService.saveProduct(this.product).subscribe(() => {
      this.product = { name: '', brand: '', category: '', price: 0, stock: 0 };
      this.loadProducts();
    });
  }

  deleteProduct(id?: number): void {
    if (!id) return;
    this.ecommerceService.deleteProduct(id).subscribe(() => this.loadProducts());
  }

  createOrder(): void {
    this.ecommerceService.createOrder(this.order).subscribe(() => {
      this.order = { customerName: '', customerEmail: '', productId: 0, quantity: 1 };
      this.loadProducts();
      this.loadOrders();
    });
  }
}
