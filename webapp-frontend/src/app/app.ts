import { Component } from '@angular/core';
import { signal } from '@angular/core';
import { CommonModule } from '@angular/common';

import { User } from './models/user';
import { UserService } from './services/user';


@Component({
  imports: [CommonModule],
  selector: 'app-root',
  standalone: true,
  styleUrl: './app.css',
  template: `
    <h1>Users</h1>

    <button type="button" (click)="getAllUsers()">
      Obtain ALL Users
    </button>

    <p *ngIf="error">{{ error }}</p>

    <ul>
      <li *ngFor="let user of users()">
        {{ user.name }} — {{ user.email }}
      </li>
    </ul>
  `
})
export class App {
  users= signal<User[]>([]);
  error = '';

  constructor(private userService: UserService) {}

  getAllUsers(): void {
    this.error = '';

    this.userService.getAllUsers().subscribe({
      next: users => this.users.set(users),
      error: err => {
        console.error('Error obtaining Users:', err);
        this.error = 'Could not pick any User.';
      }
    });
  }
}