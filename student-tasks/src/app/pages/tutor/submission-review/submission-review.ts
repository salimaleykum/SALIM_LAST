import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { TaskService } from '../../../services/task';

@Component({
  selector: 'app-submission-review',
  imports: [CommonModule, FormsModule],
  templateUrl: './submission-review.html',
  styleUrl: './submission-review.css',
})
export class SubmissionReview implements OnInit {
  submissionId!: number;
  submission: any = null;
  loading = true;
  grade: number = 0;
  comment: string = '';
  submitting = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private taskService: TaskService,
    private route: ActivatedRoute,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.submissionId = Number(this.route.snapshot.paramMap.get('id'));
    this.taskService.getSubmissionById(this.submissionId).subscribe({
      next: (data) => {
        this.submission = data;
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

  review(): void {
    if (this.grade < 0 || this.grade > 100) {
      this.errorMessage = 'Оценка должна быть от 0 до 100';
      return;
    }
    this.submitting = true;
    this.taskService.reviewSubmission(this.submissionId, this.grade, this.comment).subscribe({
      next: () => {
        this.successMessage = 'Оценка выставлена успешно!';
        this.submitting = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error(err);
        this.submitting = false;
        this.errorMessage = 'Ошибка при выставлении оценки.';
        this.cdr.detectChanges();
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/tasks']);
  }
}
