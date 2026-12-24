import { Especialidad } from './especialidad.model';

export interface Medico {
  id?: number;
  nombre: string;
  especialidad: Partial<Especialidad>;
}
