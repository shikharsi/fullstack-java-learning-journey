import { Component, signal } from '@angular/core';

@Component({
  selector: 'app-to-do',
  standalone: true,
  imports: [],
  templateUrl: './to-do.component.html',
  styleUrl: './to-do.component.css'
})
export class ToDoComponent {
  newToDo=signal('');
  todos=signal<{text:string; done:boolean;}[]>([]);

  addToDo(){
    const text=this.newToDo().trim();
    if(text===''){
      return;
    }
    this.todos.update(list=>[...list,{text,done:false}]);
    this.newToDo.set('');
  }

  toggelToDo(index:number){
    this.todos.update(list=>
      list.map((item,i)=>
        i===index?{...item,done:!item.done}:item
      )
    );
  }

  removeToDo(index:number){
    this.todos.update(list=>
      list.filter((list,i)=>i!==index)
    );
  }
}
