import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { httpResource } from '@angular/common/http';
import { User } from './models/user';

@Component({
  imports: [RouterOutlet],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('webapp-frontend');

  // GET request automatically done when starting...
  users = httpResource<User[]>(() => 'https://typicode.com');
}
