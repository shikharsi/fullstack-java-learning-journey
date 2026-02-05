import { Component, input, output } from '@angular/core';
import { FormFieldComponent } from '../form-field/form-field.component';

@Component({
  selector: 'app-button',
  standalone: true,
  imports: [FormFieldComponent],
  templateUrl: './button.component.html',
  styleUrl: './button.component.css'
})
export class ButtonComponent {
  label=input<string>();
  clicked=output<string>();

  onClick(){
    console.log("Card Button Clicked (Child)...");
    this.clicked.emit("Button clicked successfully..");
  }

  email = '';

  onEmailChange(value: string){
    console.log('Email:', value);
    this.email = value;
  }
}
