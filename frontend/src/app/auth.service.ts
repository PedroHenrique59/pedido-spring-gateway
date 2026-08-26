import { Injectable, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { tap } from 'rxjs';

export interface LoginResponse {
  token: string;
  userId: number;
  name: string;
  email: string;
}

@Injectable({providedIn: 'root'})
export class AuthService {
  token = signal<string | null>(localStorage.getItem('token'));

  constructor(private http: HttpClient) {}

  login(email: string, password: string) {
    return this.http.post<LoginResponse>('/auth/login', {email, password}).pipe(
      tap(r => {
        localStorage.setItem('token', r.token);
        localStorage.setItem('userId', String(r.userId));
        this.token.set(r.token);
      })
    );
  }

  register(name: string, email: string, password: string) {
    return this.http.post('/auth/register', {name, email, password});
  }

  logout() {
    localStorage.clear();
    this.token.set(null);
  }
}
