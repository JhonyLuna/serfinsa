import { Routes } from '@angular/router';
import { ProductoFormComponent } from './components/producto-form/producto-form';
import { ProductoListComponent } from './components/producto-list/producto-list';
import { LoginComponent } from './components/login/login.component';
import { AuthGuard } from './guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'products', component: ProductoListComponent, canActivate: [AuthGuard] },
  { path: 'products/new', component: ProductoFormComponent, canActivate: [AuthGuard] },
  { path: 'products/edit/:id', component: ProductoFormComponent, canActivate: [AuthGuard] },
  { path: '**', redirectTo: 'login' }
];
