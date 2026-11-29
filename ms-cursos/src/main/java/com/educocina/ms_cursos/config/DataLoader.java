package com.educocina.ms_cursos.config;

import com.educocina.ms_cursos.model.Curso;
import com.educocina.ms_cursos.model.Evidencia;
import com.educocina.ms_cursos.repository.CursoRepository;
import com.educocina.ms_cursos.repository.EvidenciaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CursoRepository cursoRepository;
    private final EvidenciaRepository evidenciaRepository;

    public DataLoader(CursoRepository cursoRepository, EvidenciaRepository evidenciaRepository) {
        this.cursoRepository = cursoRepository;
        this.evidenciaRepository = evidenciaRepository;
    }

    @Override
    public void run(String... args) {
        if (cursoRepository.count() == 0) {
            Curso curso1 = cursoRepository.save(new Curso(
                    "Ganache de Chocolate Semiamargo",
                    "Tecnica base para lograr un ganache brillante y estable usando cobertura Master Martini.",
                    "Chocolateria",
                    "Basico",
                    25,
                    "https://educocina-media.s3.amazonaws.com/videos/ganache-chocolate.mp4",
                    "https://educocina-media.s3.amazonaws.com/portadas/ganache.jpg",
                    2L,
                    "Chef Administrador"
            ));

            cursoRepository.save(new Curso(
                    "Decoracion con Crema Vegetal Estable",
                    "Batido correcto, punto firme y tecnicas de boquilla para tortas de vitrina.",
                    "Reposteria",
                    "Intermedio",
                    40,
                    "https://educocina-media.s3.amazonaws.com/videos/crema-vegetal.mp4",
                    "https://educocina-media.s3.amazonaws.com/portadas/crema-vegetal.jpg",
                    2L,
                    "Chef Administrador"
            ));

            cursoRepository.save(new Curso(
                    "Masa Hojaldrada con Margarina Profesional",
                    "Pliegues simples y dobles para lograr capas crocantes en medialunas y empanadas.",
                    "Panaderia",
                    "Avanzado",
                    55,
                    "https://educocina-media.s3.amazonaws.com/videos/hojaldre.mp4",
                    "https://educocina-media.s3.amazonaws.com/portadas/hojaldre.jpg",
                    2L,
                    "Chef Administrador"
            ));

            if (evidenciaRepository.count() == 0) {
                evidenciaRepository.save(new Evidencia(
                        curso1,
                        1L,
                        "Maria Gonzalez",
                        "https://educocina-media.s3.amazonaws.com/evidencias/maria-ganache-publica.jpg",
                        "Me quedo muy brillante siguiendo la temperatura indicada.",
                        true
                ));

                evidenciaRepository.save(new Evidencia(
                        curso1,
                        1L,
                        "Maria Gonzalez",
                        "https://educocina-media.s3.amazonaws.com/evidencias/maria-practica-privada.jpg",
                        "Primer intento, prefiero dejarlo solo para revision.",
                        false
                ));
            }
        }
    }
}
