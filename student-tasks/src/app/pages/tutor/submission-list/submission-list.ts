import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { TaskService } from '../../../services/task';
import { forkJoin } from 'rxjs';

@Component({
  selector: 'app-submission-list',
  imports: [CommonModule],
  templateUrl: './submission-list.html',
  styleUrl: './submission-list.css',
})
export class SubmissionList implements OnInit {
  taskId!: number;
  submissions: any[] = [];
  loading = true;

  constructor(
    private taskService: TaskService,
    private route: ActivatedRoute,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.taskId = Number(this.route.snapshot.paramMap.get('taskId'));
    this.taskService.getSubmissionsByTask(this.taskId).subscribe({
      next: (data: any) => {
        const submissions = Array.isArray(data) ? data : [data];
        const studentRequests = submissions.map((s: any) =>
          this.taskService.getStudentById(s.studentId)
        );
        forkJoin(studentRequests).subscribe({
          next: (students: any) => {
            this.submissions = submissions.map((s: any, i: number) => ({
              ...s,
              studentName: students[i]?.name ?? 'Студент ' + s.studentId
            }));
            this.loading = false;
            this.cdr.detectChanges();
          }
        });
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  openReview(submissionId: number): void {
    this.router.navigate(['/tutor/submissions', submissionId, 'review']);
  }

  goBack(): void {
    this.router.navigate(['/tasks']);
  }
}
