import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TaskResult } from './task-result';

describe('TaskResult', () => {
  let component: TaskResult;
  let fixture: ComponentFixture<TaskResult>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TaskResult],
    }).compileComponents();

    fixture = TestBed.createComponent(TaskResult);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
