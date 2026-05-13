import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { TaskService } from '../../services/task';
import { AuthService } from '../../services/auth';
import { forkJoin } from 'rxjs';

@Component({
  selector: 'app-task-detail',
  imports: [CommonModule],
  templateUrl: './task-detail.html',
  styleUrl: './task-detail.css',
})
export class TaskDetail implements OnInit {
  task: any = null;
  submission: any = null;
  loading = true;

  constructor(
    private taskService: TaskService,
    private route: ActivatedRoute,
    private router: Router,
    private cdr: ChangeDetectorRef,
    private authService: AuthService
  ) {}


  isStudent = false;
  ngOnInit(): void {
    this.isStudent = this.authService.isStudent();
    const id = Number(this.route.snapshot.paramMap.get('id'));

    if (this.isStudent) {
      forkJoin([
        this.taskService.getTaskById(id),
        this.taskService.getSubmissionsByTask(id)
      ]).subscribe({
        next: ([task, submissions]: any) => {
          this.task = task;
          const studentId = this.authService.getStudentId();
          this.submission = submissions.find((s: any) => s.studentId === studentId) ?? null;
          this.loading = false;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error(err);
          this.loading = false;
          this.cdr.detectChanges();
        }
      });
    } else {
      this.taskService.getTaskById(id).subscribe({
        next: (task) => {
          this.task = task;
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
  }

  goBack(): void {
    this.router.navigate(['/tasks']);
  }

  goToSubmit(): void {
    this.router.navigate(['/tasks', this.task.id, 'submit']);
  }

  goToResult(): void {
    this.router.navigate(['/tasks', this.task.id, 'result']);
  }
}
