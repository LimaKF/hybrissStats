import { Component, ElementRef, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DashboardService } from '../../core/dashboard.service';
import Chart from 'chart.js/auto';

@Component({
  selector: 'app-visao-geral',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './visao-geral.component.html',
  styleUrl: './visao-geral.component.css'
})
export class VisaoGeralComponent implements OnInit {
  @ViewChild('graficoCanvas') graficoCanvas!: ElementRef<HTMLCanvasElement>;

  totalVendas = 0;
  receitaTotal = 0;
  carregando = true;

  constructor(private dashboardService: DashboardService) {}

  ngOnInit() {
    this.dashboardService.getResumo().subscribe({
      next: (resumo) => {
        this.totalVendas = resumo.totalVendas;
        this.receitaTotal = resumo.receitaTotal;
        this.carregando = false;
        setTimeout(() => this.montarGrafico(resumo.receitaPorProduto), 0);
      },
      error: () => { this.carregando = false; }
    });
  }

  montarGrafico(receitaPorProduto: { [nome: string]: number }) {
    new Chart(this.graficoCanvas.nativeElement, {
      type: 'bar',
      data: {
        labels: Object.keys(receitaPorProduto),
        datasets: [{
          label: 'Receita por produto (R$)',
          data: Object.values(receitaPorProduto),
          backgroundColor: '#cc0000'
        }]
      },
      options: { responsive: true, plugins: { legend: { display: false } } }
    });
  }
}