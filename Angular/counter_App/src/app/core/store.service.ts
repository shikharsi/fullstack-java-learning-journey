import { Injectable, signal } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class StoreService {

  constructor() { }
  num=signal(10);
  
    // this.num.update(a => a+1);
  
    Increment(){
      this.num.update(a => a+1);
    }
    Decrement(){
      if(this.num()>0)  this.num.update(a => a-1);
    }
    Reset(){
      this.num.set(0);
    }
}
