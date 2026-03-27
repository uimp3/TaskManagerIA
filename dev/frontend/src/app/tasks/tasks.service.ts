import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Task } from './task.model';

@Injectable({ providedIn: 'root' })
export class TasksService {
  // En esta fase inicial, asumimos que el backend corre localmente.
  private readonly baseUrl = 'http://localhost:8085';

  constructor(private readonly http: HttpClient) {}

  list(): Observable<Task[]> {
    return this.http.get<Task[]>(`${this.baseUrl}/tasks`);
  }

  create(payload: {
    title: string;
    description?: string | null;
    priority?: string | null;
    dueDate?: string | null; // yyyy-MM-dd
  }): Observable<Task> {
    return this.http.post<Task>(`${this.baseUrl}/tasks`, payload);
  }

  generateSubtasks(id: number, useAi: boolean = false): Observable<Task[]> {
    const url = `${this.baseUrl}/tasks/${id}/subtasks${useAi ? '?ai=true' : ''}`;
    return this.http.post<Task[]>(url, {});
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/tasks/${id}`);
  }
}

