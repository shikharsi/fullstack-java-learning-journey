import { Component, input } from '@angular/core';
import { ButtonComponent } from '../button/button.component';

@Component({
  selector: 'app-cards',
  standalone: true,
  imports: [ButtonComponent],
  templateUrl: './cards.component.html',
  styleUrl: './cards.component.css'
})
export class CardsComponent {
  title=input<string>();
  description=input<string>();
  message = "";
  onSave(msg: string){
    console.log(msg);
    this.message = msg;
  }
}
