import { CommonModule } from '@angular/common';
import { OnInit, Component } from '@angular/core';
import { RouterModule } from '@angular/router';
@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterModule],
  template: `
 <main class="main">
 <div class="container">
 <div class="details-panel">
 <div *ngIf = "selectedProduct"> <img [src]="selectedProduct.image" [alt]="selectedProduct.name" />

 <h2>{{ selectedProduct.name }} </h2>

 <p>{{ selectedProduct.description }} </p>
 </div>

 <p *ngIf = "!selectedProduct">Clickonspecificitems </p>

 <button class="add-btn" [routerLink]="['/add']">addproducts </button>
 </div>

 <div class="products-list">
 <div class="product-card" (click)="showDetails(product)" *ngFor = "let product of products"> <img [src]="product.image" [alt]="product.name" />

 <h3>{{ product.name }} </h3>
 </div>
 </div>
 </div>
 </main>
   `,
  styles: [`
.container {
  display: inline-block;
  height: 100vh;
}
.details-panel {
  flex: 1;
  padding: 20px;
  border-right: 1px solid #ccc;
  text-align: center;
}
.products-list {
  flex: 2;
  display: flex;
  flex-direction: column;
  gap: 10px;
  padding: 20px;
}
.product-card {
  border: 1px solid #ccc;
  padding: 10px;
  cursor: pointer;
  text-align: center;
  transition: 0.2s transform;
}
.product-card:hover {
  transform: scale 1.05;;
}
.add-btn {
  margin-top: 20px;
  padding: 10px;
  border: none;
  border-radius: 8px;
  background: #2196F3;
  color: white;
  cursor: pointer;
}
.add-btn:hover {
  background: #0b7dda;;
}

`],
})

export class HomeComponent implements OnInit {
  selectedProduct: any = null;
  products: any[] = [];
  ngOnInit(){
const saved = JSON.parse(localStorage.getItem('products') || '[]');
this.products = [];
}
  showDetails(product: any){
this.selectedProduct = product;
}
}
