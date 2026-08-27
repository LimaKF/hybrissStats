import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface ResumoDashboard {
  totalVendas: number;
  receitaTotal: number;
  receitaPorProduto: { [nome: string]: number };
}

@Injectable({ providedIn: 'root' })
export class DashboardService {
  private apiUrl = 'http://localhost:8080/api/dashboard';

  constructor(private http: HttpClient) {}

  getResumo(): Observable<ResumoDashboard> {
    return this.http.get<ResumoDashboard>(`${this.apiUrl}/resumo`);
  }
}