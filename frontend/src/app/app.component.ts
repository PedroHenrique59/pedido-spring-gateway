import { Component } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink],
  template: `
    <header>
      <h1>Pedido Lab</h1>
      <nav>
        <a routerLink="/orders">Pedidos</a>
        <a routerLink="/login">Login</a>
      </nav>
    </header>
    <main><router-outlet /></main>
  `,
  styles: [`
    header { display:flex; justify-content:space-between; padding:16px 32px; background:#1f2937; color:white; }
    nav { display:flex; gap:16px; align-items:center; }
    a { color:white; text-decoration:none; }
    main { max-width:1000px; margin:30px auto; padding:0 20px; }
  `]
})
export class AppComponent {}
