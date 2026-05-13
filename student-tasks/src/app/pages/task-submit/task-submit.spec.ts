import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TaskSubmit } from './task-submit';

describe('TaskSubmit', () => {
  let component: TaskSubmit;
  let fixture: ComponentFixture<TaskSubmit>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TaskSubmit],
    }).compileComponents();

    fixture = TestBed.createComponent(TaskSubmit);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
