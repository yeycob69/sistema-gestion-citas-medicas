import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CitaService } from '../../services/cita.service';
import { EspecialidadService } from '../../services/especialidad.service';
import { MedicoService } from '../../services/medico.service';
import { AuthService } from '../../services/auth.service';
import { CitaMedica } from '../../models/cita.model';
import { Especialidad } from '../../models/especialidad.model';
import { Medico } from '../../models/medico.model';

@Component({
  selector: 'app-citas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './citas.component.html'
})
export class CitasComponent implements OnInit {
  lista: CitaMedica[] = [];
  especialidades: Especialidad[] = [];
  medicosDisponibles: Medico[] = [];
  especialidadIdSeleccionada: number | null = null;
  error = '';
  exito = '';

  nueva: CitaMedica = {
    paciente: '',
    medico: '',
    fecha: '',
    hora: '',
    motivo: '',
    especialidad: {}
  };

  constructor(
    private citaService: CitaService,
    private especialidadService: EspecialidadService,
    private medicoService: MedicoService,
    public auth: AuthService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargarEspecialidades();
    this.cargarCitas();
  }

  cargarEspecialidades(): void {
    this.especialidadService.listar().subscribe({
      next: (data) => {
        this.especialidades = data;
        if (data.length > 0 && !this.especialidadIdSeleccionada) {
          this.especialidadIdSeleccionada = data[0].id ?? null;
          this.alCambiarEspecialidad();
        }
        this.cdr.detectChanges();
      }
    });
  }

  alCambiarEspecialidad(): void {
    if (!this.especialidadIdSeleccionada) {
      this.medicosDisponibles = [];
      this.nueva.medico = '';
      return;
    }
    this.medicoService.listarPorEspecialidad(Number(this.especialidadIdSeleccionada)).subscribe({
      next: (data) => {
        this.medicosDisponibles = data;
        this.nueva.medico = data.length > 0 ? data[0].nombre : '';
        this.cdr.detectChanges();
      }
    });
  }

  cargarCitas(): void {
    this.citaService.listar().subscribe({
      next: (data) => {
        this.lista = data;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'No se pudo cargar la agenda de citas.';
      }
    });
  }

  registrar(): void {
    this.error = '';
    this.exito = '';
    if (!this.especialidadIdSeleccionada) {
      this.error = 'Seleccione una especialidad médica.';
      return;
    }
    if (!this.nueva.medico.trim()) {
      this.error = 'Seleccione o ingrese el nombre del doctor.';
      return;
    }

    const payload: CitaMedica = {
      ...this.nueva,
      especialidad: { id: Number(this.especialidadIdSeleccionada) }
    };

    this.citaService.guardar(payload).subscribe({
      next: (creada) => {
        this.exito = `Cita reservada para ${creada.paciente} con ${creada.medico}.`;
        this.cargarCitas();
        const medicoActual = this.medicosDisponibles.length > 0 ? this.medicosDisponibles[0].nombre : '';
        this.nueva = { paciente: '', medico: medicoActual, fecha: '', hora: '', motivo: '', especialidad: {} };
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'No se pudo registrar la cita médica';
      }
    });
  }

  actualizarEstado(id: number | undefined, estado: string): void {
    if (id) {
      this.error = '';
      this.citaService.cambiarEstado(id, estado).subscribe({
        next: () => this.cargarCitas(),
        error: (err) => {
          this.error = err.error?.mensaje || 'No se pudo actualizar el estado';
        }
      });
    }
  }

  borrar(id?: number): void {
    if (!id || !this.auth.esAdmin()) return;
    this.error = '';
    this.citaService.eliminar(id).subscribe({
      next: () => {
        this.exito = 'Cita eliminada correctamente.';
        this.cargarCitas();
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'Solo el Administrador puede eliminar citas';
      }
    });
  }
}
