import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { EmpresaService, Empresa } from '../../core/empresa.service';

@Component({
  selector: 'app-empresas',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './empresas.component.html',
  styleUrl: './empresas.component.css'
})
export class EmpresasComponent implements OnInit {
  empresas: Empresa[] = [];
  form: FormGroup;
  carregando = true;

  constructor(private empresaService: EmpresaService, private fb: FormBuilder) {
    this.form = this.fb.group({
      login: ['', Validators.required],
      nome: ['', Validators.required],
      senhaHash: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

  ngOnInit() { this.carregarEmpresas(); }

  carregarEmpresas() {
    this.carregando = true;
    this.empresaService.listar().subscribe({
      next: (e) => { this.empresas = e; this.carregando = false; },
      error: () => { this.carregando = false; }
    });
  }

  criar() {
    if (this.form.invalid) return;
    this.empresaService.criar(this.form.value).subscribe(() => {
      this.form.reset();
      this.carregarEmpresas();
    });
  }

  remover(id: number | undefined) {
    if (!id || !confirm('Remover esta empresa?')) return;
    this.empresaService.deletar(id).subscribe(() => this.carregarEmpresas());
  }
}