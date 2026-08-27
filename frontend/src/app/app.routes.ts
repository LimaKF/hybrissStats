import { Routes } from '@angular/router';
import { LoginComponent } from './auth/login/login.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { VisaoGeralComponent } from './dashboard/visao-geral/visao-geral.component';
import { ProdutosComponent } from './dashboard/produtos/produtos.component';
import { EmpresasComponent } from './dashboard/empresas/empresas.component';
import { DescontosComponent } from './dashboard/descontos/descontos.component';
import { authGuard } from './auth/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  {
    path: 'dashboard',
    component: DashboardComponent,
    canActivate: [authGuard],
    children: [
      { path: '', redirectTo: 'visao-geral', pathMatch: 'full' },
      { path: 'visao-geral', component: VisaoGeralComponent },
      { path: 'produtos', component: ProdutosComponent },
      { path: 'empresas', component: EmpresasComponent },
      { path: 'descontos', component: DescontosComponent },
    ]
  }
];