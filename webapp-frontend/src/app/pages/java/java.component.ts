import { Component } from '@angular/core';
import { signal } from '@angular/core';
import { CommonModule } from '@angular/common';

import { User } from '../../models/user';
import { UserJavaService } from '../../services/user_java';


@Component({
  imports: [CommonModule],
  selector: 'app-java-root',
  standalone: true,
  styleUrl: '../../app.css',
  templateUrl: `./java.component.html`
})
export class AppJava {
  users= signal<User[]>([]);
  error = '';

  constructor(private userService: UserJavaService) {}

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