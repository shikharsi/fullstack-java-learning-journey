import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CounterComponent } from './counter/counter.component';
import { ToDoComponent } from './to-do/to-do.component';
import { SignalPractiseComponent } from './signal-practise/signal-practise.component';
import {StoreService} from './core/store.service';
import { CardsComponent } from './cards/cards.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet,CounterComponent,ToDoComponent,SignalPractiseComponent,CardsComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  // constructor(public storeService:StoreService){

  // }
  // title = 'counter_App';

}
