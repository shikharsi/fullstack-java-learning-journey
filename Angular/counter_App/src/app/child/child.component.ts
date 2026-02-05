import { Component, EventEmitter, input, Output, output, signal } from '@angular/core';

@Component({
  selector: 'app-child',
  standalone: true,
  imports: [],
  templateUrl: './child.component.html',
  styleUrl: './child.component.css'
})
export class ChildComponent {
  // name=input<string>();

//  @Output() notify = new EventEmitter<string>();
//   sentToParent(){
//     this.notify.emit('Hello from child...');
//   }

  message=signal('Message from Parent..');
  updateMessage(){
    this.message.set('Updates Message from Parent..');
  }
}
