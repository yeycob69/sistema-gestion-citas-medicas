import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EspecialidadService } from '../../services/especialidad.service';
import { MedicoService } from '../../services/medico.service';
import { AuthService } from '../../services/auth.service';
import { Especialidad } from '../../models/especialidad.model';
import { Medico } from '../../models/medico.model';

@Component({
  selector: 'app-especialidades',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './especialidades.component.html'
})
export class EspecialidadesComponent implements OnInit {
  lista: Especialidad[] = [];
  medicos: Medico[] = [];
  nueva: Especialidad = { nombre: '', descripcion: '' };
  nuevoMedicoNombre = '';
  nuevoMedicoEspecialidadId: number | null = null;
  error = '';
  exito = '';

  constructor(
    private service: EspecialidadService,
    private medicoService: MedicoService,
    public auth: AuthService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.cargar();
    this.cargarMedicos();
  }

  cargar(): void {
    this.service.listar().subscribe({
      next: (data) => {
        this.lista = data;
        if (data.length > 0 && !this.nuevoMedicoEspecialidadId) {
          this.nuevoMedicoEspecialidadId = data[0].id ?? null;
        }
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'No se pudo cargar la lista de especialidades.';
      }
    });
  }

  cargarMedicos(): void {
    this.medicoService.listar().subscribe({
      next: (data) => {
        this.medicos = data;
        this.cdr.detectChanges();
      }
    });
  }

  medicosDeEspecialidad(id?: number): Medico[] {
    if (!id) return [];
    return this.medicos.filter((m) => m.especialidad.id === id);
  }

  registrar(): void {
    this.error = '';
    this.exito = '';
    this.service.guardar(this.nueva).subscribe({
      next: (creada) => {
        this.exito = `Especialidad "${creada.nombre}" agregada correctamente.`;
        this.cargar();
        this.nueva = { nombre: '', descripcion: '' };
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'Error al guardar especialidad';
      }
    });
  }

  registrarMedico(): void {
    this.error = '';
    this.exito = '';
    if (!this.nuevoMedicoNombre.trim() || !this.nuevoMedicoEspecialidadId) {
      this.error = 'Ingrese el nombre del doctor y seleccione una especialidad.';
      return;
    }
    const payload: Medico = {
      nombre: this.nuevoMedicoNombre.trim(),
      especialidad: { id: Number(this.nuevoMedicoEspecialidadId) }
    };
    this.medicoService.guardar(payload).subscribe({
      next: (creado) => {
        this.exito = `Médico "${creado.nombre}" asignado a ${creado.especialidad.nombre}.`;
        this.nuevoMedicoNombre = '';
        this.cargarMedicos();
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'Error al registrar médico';
      }
    });
  }

  borrar(id?: number): void {
    if (!id || !this.auth.esAdmin()) return;
    this.error = '';
    this.exito = '';
    this.service.eliminar(id).subscribe({
      next: () => {
        this.exito = 'Especialidad eliminada correctamente.';
        this.cargar();
        this.cargarMedicos();
      },
      error: (err) => {
        this.error = err.error?.mensaje || 'No se puede eliminar la especialidad porque tiene citas o médicos asociados.';
      }
    });
  }
}
