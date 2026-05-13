import { Routes } from '@angular/router';
import { TaskList } from './pages/task-list/task-list';
import { TaskDetail } from './pages/task-detail/task-detail';
import { TaskSubmit } from './pages/task-submit/task-submit';
import { TaskResult } from './pages/task-result/task-result';
import { TaskCreate } from './pages/tutor/task-create/task-create';
import { SubmissionReview } from './pages/tutor/submission-review/submission-review';
import { SubmissionList } from './pages/tutor/submission-list/submission-list';
import { Login } from './pages/login/login';


export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: Login },
  { path: 'tasks', component: TaskList },
  { path: 'tasks/:id', component: TaskDetail },
  { path: 'tasks/:id/submit', component: TaskSubmit },
  { path: 'tasks/:id/result', component: TaskResult },
  { path: 'tutor/tasks/create', component: TaskCreate },
  { path: 'tutor/tasks/:taskId/submissions', component: SubmissionList },
  { path: 'tutor/submissions/:id/review', component: SubmissionReview }
];
