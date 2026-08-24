import { Component } from '@angular/core';
import { SimuladorComponent } from './simulador/simulador.component';

@Component({
  selector: 'app-root',
  imports: [SimuladorComponent],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {}