import { Component } from '@angular/core';
import { signal } from '@angular/core';
import { CommonModule } from '@angular/common';

import { User } from '../../models/user';
import { UserPythonService } from '../../services/user_python';


@Component({
  imports: [CommonModule],
  selector: 'app-python-root',
  standalone: true,
  styleUrl: '../../app.css',
  templateUrl: `./python.component.html`
})
export class AppPython {
  users= signal<User[]>([]);
  error = '';

  constructor(private userService: UserPythonService) {}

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