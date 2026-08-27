import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface CodigoDesconto {
  id?: number;
  codigo?: string;
  percentual: number;
  produtoId: number;
  ativo?: boolean;
}

@Injectable({ providedIn: 'root' })
export class DescontoService {
  private apiUrl = 'http://localhost:8080/api/descontos';
  constructor(private http: HttpClient) {}

  listar(): Observable<CodigoDesconto[]> { return this.http.get<CodigoDesconto[]>(this.apiUrl); }

  gerar(produtoId: number, percentual: number): Observable<CodigoDesconto> {
    return this.http.post<CodigoDesconto>(
      `${this.apiUrl}/gerar?produtoId=${produtoId}&percentual=${percentual}`, {}
    );
  }
}