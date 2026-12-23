import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';


@Component({
  imports: [CommonModule],
  selector: 'app-home',
  standalone: true,
  styleUrl: '../../app.css',
  template: `<h1>Users</h1>`
})
export class HomeComponent {}