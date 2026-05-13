import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { TaskService } from '../../services/task';

@Component({
  selector: 'app-task-result',
  imports: [CommonModule],
  templateUrl: './task-result.html',
  styleUrl: './task-result.css',
})
export class TaskResult implements OnInit {
  taskId!: number;
  submission: any = null;
  loading = true;

  constructor(
    private taskService: TaskService,
    private route: ActivatedRoute,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.taskId = Number(this.route.snapshot.paramMap.get('id'));
    this.taskService.getSubmissionsByTask(this.taskId).subscribe({
      next: (data: any) => {
        this.submission = Array.isArray(data) ? data[0] : data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/tasks']);
  }
}
