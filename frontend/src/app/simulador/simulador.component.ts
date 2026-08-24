import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PrecoService } from './preco.service';

@Component({
  selector: 'app-simulador',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './simulador.component.html',
  styleUrls: ['./simulador.component.css']
})
export class SimuladorComponent {
  clienteId: string = '';
  mensagem: string = '';
  tipoMensagem: 'sucesso' | 'erro' | '' = '';
  isLoading: boolean = false;

  constructor(private precoService: PrecoService) {}

  buscarPreco() {
    if (!this.clienteId.trim()) {
      this.mostrarMensagem('erro', 'Por favor, digite o ID do cliente.');
      return;
    }
    this.isLoading = true;
    this.tipoMensagem = '';

    this.precoService.calcularPreco(this.clienteId).subscribe({
      next: (text) => {
        this.mostrarMensagem('sucesso', text);
        this.isLoading = false;
      },
      error: (err) => {
        this.mostrarMensagem('erro', 'Erro ao conectar com a API. O servidor está rodando?');
        this.isLoading = false;
      }
    });
  }

  mostrarMensagem(tipo: 'sucesso' | 'erro', texto: string) {
    this.tipoMensagem = tipo;
    this.mensagem = texto;
  }
}