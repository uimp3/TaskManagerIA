import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators, FormGroup } from '@angular/forms';

import { TasksService } from './tasks.service';
import { Task } from './task.model';

@Component({
  selector: 'app-tasks',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './tasks.component.html',
  styleUrl: './tasks.component.scss'
})
export class TasksComponent implements OnInit {
  readonly tasks = signal<Task[]>([]);
  readonly loading = signal<boolean>(true);
  readonly error = signal<string | null>(null);

  readonly createLoading = signal<boolean>(false);
  readonly createError = signal<string | null>(null);
  readonly createSuccess = signal<string | null>(null);

  readonly subtasksLoading = signal<Record<number, boolean>>({});
  readonly subtasksError = signal<Record<number, string | null>>({});

  readonly taskForm: FormGroup;

  constructor(
    private readonly tasksService: TasksService,
    private readonly fb: FormBuilder
  ) {
    this.taskForm = this.fb.group({
      title: ['', [Validators.required, Validators.maxLength(120)]],
      description: ['', [Validators.maxLength(2000)]],
      priority: ['none'], // default (matches backend default)
      dueDate: [''] // yyyy-MM-dd (input type=date returns '' when empty)
    });
  }

  ngOnInit(): void {
    this.tasksService.list().subscribe({
      next: (data) => {
        this.tasks.set(data);
        this.loading.set(false);
      },
      error: (err) => {
        this.loading.set(false);
        this.error.set('No se pudo cargar las tareas.');
        // eslint-disable-next-line no-console
        console.error(err);
      }
    });
  }

  get titleControl() {
    return this.taskForm.get('title')!;
  }

  submitCreate(): void {
    this.createError.set(null);
    this.createSuccess.set(null);

    if (this.taskForm.invalid) {
      this.taskForm.markAllAsTouched();
      return;
    }

    this.createLoading.set(true);

    const v = this.taskForm.value;
    const payload = {
      title: v.title as string,
      description: v.description?.trim() ? v.description : null,
      priority: (v.priority as string) ? (v.priority as string) : null,
      dueDate: (v.dueDate as string) ? (v.dueDate as string) : null
    };

    this.tasksService.create(payload).subscribe({
      next: (created) => {
        // prepend para que aparezca "inmediatamente"
        this.tasks.set([created, ...this.tasks()]);
        this.createSuccess.set('Tarea creada correctamente.');
        this.createLoading.set(false);
        this.taskForm.reset({
          title: '',
          description: '',
          priority: 'none',
          dueDate: ''
        });
      },
      error: (err) => {
        this.createLoading.set(false);
        // eslint-disable-next-line no-console
        console.error(err);
        this.createError.set('No se pudo crear la tarea.');
      }
    });
  }

  generateSubtasksFor(task: Task, useAi: boolean = false): void {
    const map = { ...this.subtasksLoading() };
    map[task.id] = true;
    this.subtasksLoading.set(map);
    this.subtasksError.set({ ...this.subtasksError(), [task.id]: null });

    this.tasksService.generateSubtasks(task.id, useAi).subscribe({
      next: (created) => {
        // prepend created subtasks so they appear at top
        this.tasks.set([...created, ...this.tasks()]);
        map[task.id] = false;
        this.subtasksLoading.set(map);
      },
      error: (err) => {
        map[task.id] = false;
        this.subtasksLoading.set(map);
        // eslint-disable-next-line no-console
        console.error(err);
        this.subtasksError.set({ ...this.subtasksError(), [task.id]: 'No se pudieron generar subtareas.' });
      }
    });
  }

  deleteTask(task: Task): void {
    // optimistic UI: remove immediately
    const current = this.tasks();
    this.tasks.set(current.filter(t => t.id !== task.id));

    this.tasksService.delete(task.id).subscribe({
      next: () => {
        // nothing else needed; already removed
      },
      error: (err) => {
        // restore list on error
        this.tasks.set(current);
        // eslint-disable-next-line no-console
        console.error(err);
        this.error.set('No se pudo eliminar la tarea.');
      }
    });
  }
}

