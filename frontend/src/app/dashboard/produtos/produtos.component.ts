import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ProdutoService, Produto } from '../../core/produto.service';

@Component({
  selector: 'app-produtos',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './produtos.component.html',
  styleUrl: './produtos.component.css'
})
export class ProdutosComponent implements OnInit {
  produtos: Produto[] = [];
  form: FormGroup;
  carregando = true;

  constructor(private produtoService: ProdutoService, private fb: FormBuilder) {
    this.form = this.fb.group({
      nome: ['', Validators.required],
      precoBase: [null, [Validators.required, Validators.min(0.01)]]
    });
  }

  ngOnInit() { this.carregarProdutos(); }

  carregarProdutos() {
    this.carregando = true;
    this.produtoService.listar().subscribe({
      next: (produtos) => { this.produtos = produtos; this.carregando = false; },
      error: () => { this.carregando = false; }
    });
  }

  criar() {
    if (this.form.invalid) return;
    this.produtoService.criar(this.form.value).subscribe(() => {
      this.form.reset();
      this.carregarProdutos();
    });
  }

  remover(id: number | undefined) {
    if (!id || !confirm('Remover este produto?')) return;
    this.produtoService.deletar(id).subscribe(() => this.carregarProdutos());
  }
}