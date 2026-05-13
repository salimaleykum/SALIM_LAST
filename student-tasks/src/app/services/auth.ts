import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  login(studentId: number, role: 'student' | 'tutor', groupId: number = 1): void {
    localStorage.setItem('currentUser', JSON.stringify({ studentId, role, groupId }));
  }

  logout(): void {
    localStorage.removeItem('currentUser');
  }

  getUser(): any {
    const user = localStorage.getItem('currentUser');
    return user ? JSON.parse(user) : null;
  }

  isLoggedIn(): boolean {
    return this.getUser() !== null;
  }

  isStudent(): boolean {
    return this.getUser()?.role === 'student';
  }

  isTutor(): boolean {
    return this.getUser()?.role === 'tutor';
  }

  getStudentId(): number {
    return this.getUser()?.studentId ?? 1;
  }

  getGroupId(): number {
    return this.getUser()?.groupId ?? 1;
  }
}
