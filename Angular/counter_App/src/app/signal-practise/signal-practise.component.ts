import { Component } from '@angular/core';
import { ChildComponent } from '../child/child.component';

@Component({
  selector: 'app-signal-practise',
  standalone: true,
  imports: [ChildComponent],
  templateUrl: './signal-practise.component.html',
  styleUrl: './signal-practise.component.css'
})
export class SignalPractiseComponent {
  username:string='Angular..';

  // message:string='';
  // onMessage(msg:string){
  //   this.message=msg;
  // }
}
