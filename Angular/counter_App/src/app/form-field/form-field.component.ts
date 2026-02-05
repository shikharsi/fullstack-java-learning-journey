import { Component, input, output } from '@angular/core';

@Component({
  selector: 'app-form-field',
  standalone: true,
  imports: [],
  templateUrl: './form-field.component.html',
  styleUrl: './form-field.component.css'
})
export class FormFieldComponent {
  label=input<string>();
  // value=input<string>();
  type=input<string>('text');
  valueChange = output<string>();

  onInput(value:string){
    console.log('Child Value:',value);
    this.valueChange.emit(value);
  }
}
