import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PrecoService {
  
  constructor(private http: HttpClient) {}

  // Chama a API que vocês construíram
  calcularPreco(clienteId: string): Observable<string> {
    return this.http.get(`/api/ecommerce/preco?cliente=${clienteId}`, { 
      responseType: 'text' 
    });
  }
}