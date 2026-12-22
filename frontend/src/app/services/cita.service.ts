import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CitaMedica } from '../models/cita.model';

@Injectable({ providedIn: 'root' })
export class CitaService {
  private apiUrl = 'http://localhost:8080/api/citas';

  constructor(private http: HttpClient) {}

  listar(): Observable<CitaMedica[]> {
    return this.http.get<CitaMedica[]>(this.apiUrl);
  }

  guardar(cita: CitaMedica): Observable<CitaMedica> {
    return this.http.post<CitaMedica>(this.apiUrl, cita);
  }

  cambiarEstado(id: number, estado: string): Observable<CitaMedica> {
    return this.http.patch<CitaMedica>(`${this.apiUrl}/${id}/estado`, { estado });
  }

  eliminar(id: number): Observable<string> {
    return this.http.delete(`${this.apiUrl}/${id}`, { responseType: 'text' });
  }
}
