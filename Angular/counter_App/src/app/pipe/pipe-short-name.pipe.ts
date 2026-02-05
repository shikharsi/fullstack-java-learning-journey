import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'pipeShortName',
  standalone: true
})
export class PipeShortNamePipe implements PipeTransform {

  transform(fullName: string): string {
    const temp=fullName.split(' ');
    if(temp.length<2) return fullName;
    const fName=temp[0].charAt(0).toUpperCase();
    const lName=temp[1];
    return `${fName}. ${lName}`
  }

}
