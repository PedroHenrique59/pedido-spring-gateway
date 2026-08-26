import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from './auth.service';

@Component({
  standalone: true,
  imports: [FormsModule],
  template: `
    <section class="card">
      <h2>Login</h2>
      <input [(ngModel)]="email" placeholder="E-mail">
      <input [(ngModel)]="password" type="password" placeholder="Senha">
      <button (click)="login()">Entrar</button>
      <hr>
      <h3>Primeiro acesso</h3>
      <input [(ngModel)]="name" placeholder="Nome">
      <button (click)="register()">Cadastrar</button>
      <p>{{message()}}</p>
    </section>
  `,
  styles: [`.card{max-width:500px;margin:auto;display:grid;gap:12px}input,button{padding:10px;font-size:16px}`]
})
export class LoginComponent {
  name=''; email=''; password=''; message=signal('');
  constructor(private auth: AuthService, private router: Router) {}

  register() {
    this.auth.register(this.name,this.email,this.password).subscribe({
      next:()=>this.message.set('Cadastro realizado. Faça login.'),
      error:e=>this.message.set(e.error?.message ?? 'Erro no cadastro')
    });
  }

  login() {
    this.auth.login(this.email,this.password).subscribe({
      next:()=>this.router.navigateByUrl('/orders'),
      error:()=>this.message.set('Credenciais inválidas')
    });
  }
}
