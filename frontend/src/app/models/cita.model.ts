import { Especialidad } from './especialidad.model';

export interface CitaMedica {
  id?: number;
  paciente: string;
  medico: string;
  fecha: string;
  hora: string;
  motivo: string;
  estado?: string;
  especialidad: Partial<Especialidad>;
}
