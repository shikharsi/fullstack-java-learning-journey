import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SignalPractiseComponent } from './signal-practise.component';

describe('SignalPractiseComponent', () => {
  let component: SignalPractiseComponent;
  let fixture: ComponentFixture<SignalPractiseComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SignalPractiseComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SignalPractiseComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
