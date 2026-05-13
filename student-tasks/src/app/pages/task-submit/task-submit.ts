import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { TaskService } from '../../services/task';
import { AuthService } from '../../services/auth';

@Component({
  selector: 'app-task-submit',
  imports: [CommonModule, FormsModule],
  templateUrl: './task-submit.html',
  styleUrl: './task-submit.css',
})
export class TaskSubmit implements OnInit {
  taskId!: number;
  answerText = '';
  selectedFile: File | null = null;
  submitting = false;
  errorMessage = '';

  constructor(
    private taskService: TaskService,
    private route: ActivatedRoute,
    private router: Router,
    private cdr: ChangeDetectorRef,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.taskId = Number(this.route.snapshot.paramMap.get('id'));
  }

  onFileSelected(event: any): void {
    const file = event.target.files[0];
    const allowedTypes = ['application/pdf', 'application/msword',
      'application/vnd.openxmlformats-officedocument.wordprocessingml.document',
      'application/zip', 'image/jpeg', 'image/png'];
    if (file && file.size <= 20 * 1024 * 1024 && allowedTypes.includes(file.type)) {
      this.selectedFile = file;
      this.errorMessage = '';
    } else {
      this.errorMessage = 'Файл должен быть до 20MB и одного из типов: pdf, doc, zip, jpg, png';
      this.selectedFile = null;
    }
    this.cdr.detectChanges();
  }

  submit(): void {
    this.submitting = true;

    if (this.selectedFile) {
      this.taskService.uploadFile(this.selectedFile).subscribe({
        next: (fileName) => {
          this.saveSubmission(fileName);
        },
        error: (err) => {
          console.error(err);
          this.submitting = false;
          this.errorMessage = 'Ошибка при загрузке файла.';
          this.cdr.detectChanges();
        }
      });
    } else {
      this.saveSubmission('');
    }
  }

  private saveSubmission(filePath: string): void {
    this.taskService.submitSolution(this.taskId, this.answerText, filePath, this.authService.getStudentId()).subscribe({
      next: () => {
        this.router.navigate(['/tasks', this.taskId, 'result']);
      },
      error: (err) => {
        console.error(err);
        this.submitting = false;
        this.errorMessage = 'Ошибка при отправке.';
        this.cdr.detectChanges();
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/tasks', this.taskId]);
  }
}
