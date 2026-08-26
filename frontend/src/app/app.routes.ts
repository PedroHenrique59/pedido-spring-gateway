import { Routes } from '@angular/router';
import { LoginComponent } from './login.component';
import { OrdersComponent } from './orders.component';

export const routes: Routes = [
  { path: '', redirectTo: 'orders', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'orders', component: OrdersComponent }
];
