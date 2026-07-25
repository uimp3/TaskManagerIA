export interface Task {
  id: number;
  title: string;
  description?: string;
  priority: string;
  status: string;
  dueDate?: string; // yyyy-MM-dd (tal como lo devuelve el backend)
  createdAt?: string; // ISO timestamp
}

