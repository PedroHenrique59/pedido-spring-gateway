import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

interface Item { product:string; quantity:number; unitPrice:number; }
interface Order { id:number; customerName:string; total:number; status:string; createdAt:string; items:Item[]; }

@Component({
  standalone:true,
  imports:[CommonModule,FormsModule],
  template:`
    <h2>Meus pedidos</h2>
    <button (click)="load()">Atualizar</button>
    <p>{{message()}}</p>

    <section class="card">
      <h3>Novo pedido</h3>
      <input [(ngModel)]="customerName" placeholder="Cliente">
      <input [(ngModel)]="product" placeholder="Produto">
      <input [(ngModel)]="quantity" type="number" placeholder="Quantidade">
      <input [(ngModel)]="unitPrice" type="number" placeholder="Preço">
      <button (click)="create()">Criar pedido</button>
    </section>

    <section *ngFor="let order of orders()" class="order">
      <strong>#{{order.id}} - {{order.customerName}}</strong>
      <span>Status: {{order.status}}</span>
      <span>Total: {{order.total | currency:'BRL'}}</span>
      <small>{{order.createdAt | date:'dd/MM/yyyy HH:mm'}}</small>
    </section>
  `,
  styles:[`
    .card,.order{border:1px solid #ddd;border-radius:8px;padding:16px;margin:16px 0;display:grid;gap:10px}
    input,button{padding:10px}
    .order{background:#fafafa}
  `]
})
export class OrdersComponent implements OnInit {
  orders=signal<Order[]>([]);
  message=signal('');
  customerName='Pedro'; product='Notebook'; quantity=1; unitPrice=4500;

  constructor(private http:HttpClient){}
  ngOnInit(){this.load();}

  load(){
    this.http.get<Order[]>('/orders').subscribe({
      next:r=>this.orders.set(r),
      error:e=>this.message.set(e.status===401?'Faça login primeiro.':'Erro ao carregar pedidos.')
    });
  }

  create(){
    const body={customerName:this.customerName,items:[{
      product:this.product,quantity:Number(this.quantity),unitPrice:Number(this.unitPrice)
    }]};
    this.http.post<Order>('/orders',body).subscribe({
      next:()=>{this.message.set('Pedido criado. O evento foi enviado ao Kafka.');this.load();},
      error:()=>this.message.set('Erro ao criar pedido.')
    });
  }
}
