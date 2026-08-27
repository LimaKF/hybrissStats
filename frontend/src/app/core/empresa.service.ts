import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Empresa {
  id?: number;
  login: string;
  nome: string;
  senhaHash?: string; // ao criar, aqui vai a senha em texto puro — o backend criptografa
}

@Injectable({ providedIn: 'root' })
export class EmpresaService {
  private apiUrl = 'http://localhost:8080/api/empresas';
  constructor(private http: HttpClient) {}

  listar(): Observable<Empresa[]> { return this.http.get<Empresa[]>(this.apiUrl); }
  criar(empresa: Empresa): Observable<Empresa> { return this.http.post<Empresa>(this.apiUrl, empresa); }
  deletar(id: number): Observable<void> { return this.http.delete<void>(`${this.apiUrl}/${id}`); }
}