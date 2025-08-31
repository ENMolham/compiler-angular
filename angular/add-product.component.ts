import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
@Component({
  selector: 'app-add-product',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
 <div class="form-container">
 <h2>AddNewProduct </h2>
 <input type="file" (change)="onFileSelected($event)" />
 <input type="text" placeholder="اسم المنتج" [(ngModel)]="title" />

 <textarea placeholder="الوصف" [(ngModel)]="description"> </textarea>

 <button (click)="saveProduct()">Save </button>
 </div>
   `,
  styles: [`
.form-container {
  display: flex;
  flex-direction: column;
  gap: 10px;
  padding: 20px;
}
input, textarea {
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 8px;
}
button {
  background: #4CAF50;
  color: white;
  padding: 10px;
  border: none;
  border-radius: 8px;
  cursor: pointer;
}
button:hover {
  background: #45a049;;
}

`],
})

export class AddProductComponent {
  title: string = '';
  description: string = '';
  imageBase64: string = '';
  constructor(private router: Router) {
}
  onFileSelected(event: any){
const file = event.target.files[0];
if (!file) {
this.imageBase64 = '';
return;
}
const reader = new FileReader();
reader.onload = () => {
this.imageBase64 = reader.result as string;
};
reader.readAsDataURL(file);
}
  saveProduct(){
if (!this.title || !this.description) {
alert('يرجى تعبئة اسم المنتج والوصف');
return;
}
if (!this.imageBase64) {
alert('يرجى اختيار صورة للمنتج والانتظار حتى يتم تحميلها');
return;
}
const newProduct = {name: this.title, description: this.description, image: this.imageBase64};
const products = JSON.parse(localStorage.getItem('products') || '[]');
products.push(newProduct);
localStorage.setItem('products', JSON.stringify(products));
this.router.navigate(['/']);
}
}
