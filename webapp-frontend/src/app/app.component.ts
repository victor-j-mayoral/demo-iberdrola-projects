import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

import { RouterLink, RouterOutlet } from '@angular/router';

import { HomeComponent } from './pages/index/home.component';
import { AppJava } from './pages/java/java.component';
import { AppPython } from './pages/python/python.component';


@Component({
  imports: [CommonModule, RouterLink, RouterOutlet, HomeComponent, AppJava, AppPython],
  selector: 'app-root',
  standalone: true,
  styleUrl: './app.css',
  templateUrl: `./app.component.html`
})
export class AppComponent {}