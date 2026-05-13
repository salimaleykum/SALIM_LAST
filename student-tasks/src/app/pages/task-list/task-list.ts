import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { TaskService } from '../../services/task';
import { forkJoin } from 'rxjs';
import { AuthService } from '../../services/auth';

@Component({
  selector: 'app-task-list',
  imports: [CommonModule],
  templateUrl: './task-list.html',
  styleUrl: './task-list.css',
})
export class TaskList implements OnInit {
  tasks: any[] = [];
  loading = true;
  isTutor = false;
  isStudent = false;

  constructor(
    private taskService: TaskService,
    private router: Router,
    private cdr: ChangeDetectorRef,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.isTutor = this.authService.isTutor();
    this.isStudent = this.authService.isStudent();

    if (this.isTutor) {
      forkJoin([
        this.taskService.getTasksByGroup(1),
        this.taskService.getTasksByGroup(2),
      ]).subscribe({
        next: ([group1, group2]: any) => {
          this.tasks = [...group1, ...group2];
          this.loading = false;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error('error', err);
          this.loading = false;
          this.cdr.detectChanges();
        }
      });
    } else {
      const groupId = this.authService.getGroupId();
      forkJoin([
        this.taskService.getTasksByGroup(groupId),
        this.taskService.getSubmissionsByStudent(this.authService.getStudentId())
      ]).subscribe({
        next: ([tasks, submissions]: any) => {
          this.tasks = tasks.map((task: any) => {
            const submission = submissions.find((s: any) => s.taskId === task.id);
            const deadline = new Date(task.deadline);
            let status = 'Не начато';
            if (submission) {
              if (submission.status === 'CHECKED') status = 'Проверено';
              else if (submission.status === 'SUBMITTED') status = 'Отправлено';
            } else if (deadline < new Date()) {
              status = 'Просрочено';
            }
            return { ...task, status, grade: submission?.grade ?? null };
          });
          this.loading = false;
          this.cdr.detectChanges();
        },
        error: (err) => {
          console.error('error', err);
          this.loading = false;
          this.cdr.detectChanges();
        }
      });
    }
  }

  openTask(id: number): void {
    this.router.navigate(['/tasks', id]);
  }

  submitTask(id: number): void {
    this.router.navigate(['/tasks', id, 'submit']);
  }

  goToCreate(): void {
    this.router.navigate(['/tutor/tasks/create']);
  }

  reviewSubmission(taskId: number): void {
    this.router.navigate(['/tutor/tasks', taskId, 'submissions']);
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
