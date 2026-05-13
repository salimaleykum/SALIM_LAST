import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth';
import { TaskService } from '../../services/task';

@Component({
  selector: 'app-login',
  imports: [CommonModule, FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  studentId: number = 1;
  role: 'student' | 'tutor' = 'student';
  loading = false;
  errorMessage = '';

  constructor(
    private authService: AuthService,
    private taskService: TaskService,
    private router: Router
  ) {}

  login(): void {
    this.loading = true;
    this.errorMessage = '';

    if (this.role === 'tutor') {
      this.authService.login(this.studentId, 'tutor', 0);
      this.router.navigate(['/tasks']);
    } else {
      this.taskService.getStudentById(this.studentId).subscribe({
        next: (student) => {
          this.authService.login(student.id, 'student', student.groupId);
          this.router.navigate(['/tasks']);
        },
        error: () => {
          this.loading = false;
          this.errorMessage = 'Студент с таким ID не найден';
        }
      });
    }
  }
}
