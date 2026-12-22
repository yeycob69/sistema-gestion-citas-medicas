package edu.pe.unamba.citas.config;

import edu.pe.unamba.citas.model.CitaMedica;
import edu.pe.unamba.citas.model.Especialidad;
import edu.pe.unamba.citas.model.Usuario;
import edu.pe.unamba.citas.repository.CitaMedicaRepository;
import edu.pe.unamba.citas.repository.EspecialidadRepository;
import edu.pe.unamba.citas.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner cargarDatosIniciales(UsuarioRepository usuarioRepository,
                                                  EspecialidadRepository especialidadRepository,
                                                  CitaMedicaRepository citaRepository,
                                                  PasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepository.count() == 0) {
                usuarioRepository.save(new Usuario("admin", passwordEncoder.encode("123456"), "ADMIN"));
                usuarioRepository.save(new Usuario("recepcion", passwordEncoder.encode("123456"), "USER"));
            }

            if (especialidadRepository.count() == 0) {
                Especialidad general = especialidadRepository.save(
                        new Especialidad("Medicina General", "Consultas medicas generales y chequeos preventivos"));
                Especialidad pediatria = especialidadRepository.save(
                        new Especialidad("Pediatria", "Atencion medica integral para ninos y adolescentes"));
                especialidadRepository.save(
                        new Especialidad("Cardiologia", "Diagnostico y control de enfermedades del corazon"));

                if (citaRepository.count() == 0) {
                    citaRepository.save(new CitaMedica(
                            "Juan Perez Quispe",
                            "Dra. Maria Lopez",
                            LocalDate.now().plusDays(1),
                            "09:00",
                            "Control general anual",
                            "PROGRAMADA",
                            general
                    ));
                    citaRepository.save(new CitaMedica(
                            "Lucia Mendoza",
                            "Dr. Carlos Ramos",
                            LocalDate.now().plusDays(2),
                            "11:30",
                            "Control pediatrico",
                            "PROGRAMADA",
                            pediatria
                    ));
                }
            }
        };
    }
}
