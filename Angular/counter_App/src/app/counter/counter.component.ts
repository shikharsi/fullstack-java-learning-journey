import { CommonModule } from '@angular/common';
import { Component, computed, effect, Input, signal } from '@angular/core';
import { PipeShortNamePipe } from '../pipe/pipe-short-name.pipe';
import { ConvertPipe } from '../pipe/convert.pipe';

interface User{
  name:string;
  age:number;
}

@Component({
  selector: 'app-counter',
  standalone: true,
  imports: [CommonModule,PipeShortNamePipe,ConvertPipe],
  templateUrl: './counter.component.html',
  styleUrl: './counter.component.css'
})
export class CounterComponent {
  // count : number = 0;
  // val=20;
  num=signal(10);

  // // this.num.update(a => a+1);

  // Increment(){
  //   this.num.update(a => a+1);
  // }
  // Decrement(){
  //   if(this.num()>0)  this.num.update(a => a-1);
  // }
  // Reset(){
  //   this.num.set(0);
  // }
  // handleAdd(){
  //   this.count++;
  // }
  // handleMinus(){
  //   if(this.count > 0){
  //     this.count--;
  //   }
  // }
  // handleReset(){
  //   this.count = 0;
  // }

  // handle(value: string){
  //   if(value === 'plus'){
  //     this.count++;
  //   }
  //   else if (value === 'minus' && this.count > 0){
  //     this.count--;
  //   }
  //   else if (value === 'reset'){
  //     this.count = 0;
  //   }
  // }

  // name : string="";
  // city : string="";
  // email : string="";
  // updateName(val:string){
  //   this.name=val;
  // }

  // getEmail(mail:string){
  //   this.email=mail;
  // }

  // age:number = 0;

  // updateAge(val: string){
  //   this.age = Number(val);
  // }


  // count=signal<number>(0);
  // name=signal<string>('Angular');
  // isActive=signal<boolean>(true);
  // numbers=signal<number[]>([10,45,35,4,56]);
  // user=signal<{name:string,age:number}>({name:'Shikhar',age:25});
  // user=signal<User>({name:'Shikhar',age:25});

  // addNumber(){
  //   this.numbers.update(arr => [...arr,66]);
  // }

  // count=signal<number>(2);
  // doubleCount=computed<number>(() => this.count() *2);
  // tripleCount=computed<number>(() => this.count() *3);
  
  // constructor(){
  //   effect(()=>{
  //     console.log("Count Value "+this.count());
  //   })
  // }

  // increment(){
  //   this.count.set(this.count()+1);
  // }

  // fName=signal('Shikhar');
  // sName=signal('Singhal');
  // fullName=computed<string>(() => `${this.fName()} ${this.sName()}`);

  // lName='shikhar';
  // uName='SHIKHAR';
  // today=new Date();
  // amount=2000;
  fullName='Shikhar Singhal'
  usd=10;
  usdToINR=90;

}
