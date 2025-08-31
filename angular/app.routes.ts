import { Routes } from '@angular/router';
import { AppComponent } from './app.component';
import { AddProductComponent } from './add-product/add-product.component';
import { HomeComponent } from './home.component/home.component.component';
export const routes: Routes = [{path: '', component: HomeComponent}, {path: 'add', component: AddProductComponent}];
