import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { DescontoService, CodigoDesconto } from '../../core/desconto.service';
import { ProdutoService, Produto } from '../../core/produto.service';

@Component({
  selector: 'app-descontos',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './descontos.component.html',
  styleUrl: './descontos.component.css'
})
export class DescontosComponent implements OnInit {
  codigos: CodigoDesconto[] = [];
  produtos: Produto[] = [];
  form: FormGroup;
  carregando = true;

  constructor(
    private descontoService: DescontoService,
    private produtoService: ProdutoService,
    private fb: FormBuilder
  ) {
    this.form = this.fb.group({
      produtoId: ['', Validators.required],
      percentual: [null, [Validators.required, Validators.min(1), Validators.max(100)]]
    });
  }

  ngOnInit() {
    this.carregarCodigos();
    this.produtoService.listar().subscribe(p => this.produtos = p);
  }

  carregarCodigos() {
    this.carregando = true;
    this.descontoService.listar().subscribe({
      next: (c) => { this.codigos = c; this.carregando = false; },
      error: () => { this.carregando = false; }
    });
  }

  gerar() {
    if (this.form.invalid) return;
    const { produtoId, percentual } = this.form.value;
    this.descontoService.gerar(produtoId, percentual).subscribe(() => {
      this.form.reset();
      this.carregarCodigos();
    });
  }

  nomeProduto(produtoId: number): string {
    return this.produtos.find(p => p.id === produtoId)?.nome ?? `Produto #${produtoId}`;
  }
}