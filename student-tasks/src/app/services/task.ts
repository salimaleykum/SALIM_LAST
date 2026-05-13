import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class TaskService {
  private apiUrl = 'http://localhost:8080/api/v1';

  constructor(private http: HttpClient) {}

  // Tasks


getTasksByGroup(groupId: number): Observable<any[]> {
  return this.http.get<any>(`${this.apiUrl}/tasks/group/${groupId}`).pipe(
    map(data => Array.isArray(data) ? data : [data])
  );
}

  getTaskById(id: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/tasks/${id}`);
  }

  // Submissions
  submitSolution(taskId: number, answerText: string, filePath: string = '', studentId: number = 1): Observable<any> {
    const body = {
      taskId: taskId,
      studentId: studentId,
      answerText: answerText,
      filePath: filePath
    };
    return this.http.post<any>(`${this.apiUrl}/submissions`, body);
  }

  getSubmissionsByTask(taskId: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/submissions/task/${taskId}`);
  }

  getSubmissionsByStudent(studentId: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/submissions/student/${studentId}`);
  }

  createTask(task: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/tasks`, task);
  }

  getSubmissionById(id: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/submissions/${id}`);
  }

  reviewSubmission(id: number, grade: number, comment: string): Observable<any> {
    return this.http.put<any>(`${this.apiUrl}/submissions/${id}/review?grade=${grade}&comment=${comment}`, {});
  }

  uploadFile(file: File): Observable<string> {
    const formData = new FormData();
    formData.append('file', file);
    return this.http.post(`${this.apiUrl}/submissions/upload`, formData, { responseType: 'text' });
  }

  getStudentById(id: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/students/${id}`);
  }

}
