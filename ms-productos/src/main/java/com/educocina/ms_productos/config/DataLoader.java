package com.educocina.ms_productos.config;

import com.educocina.ms_productos.model.Producto;
import com.educocina.ms_productos.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductoRepository productoRepository;

    public DataLoader(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public void run(String... args) {
        if (productoRepository.count() == 0) {
            // Paquete del Curso 1: Ganache de Chocolate Semiamargo
            productoRepository.save(new Producto(
                    "Cobertura Chocolate Semiamargo Ariba 1kg",
                    "Chocolate real semiamargo en discos de facil fundicion para ganache y bombones.",
                    "Master Martini",
                    true,
                    "Chocolateria",
                    14990,
                    25,
                    "https://educocina-media.s3.amazonaws.com/productos/ariba-semiamargo.jpg",
                    1L
            ));
            productoRepository.save(new Producto(
                    "Crema Vegetal Decor Up 1L",
                    "Crema vegetal de alto rendimiento y estabilidad para emulsiones y rellenos.",
                    "Master Martini",
                    true,
                    "Reposteria",
                    5490,
                    30,
                    "https://educocina-media.s3.amazonaws.com/productos/decor-up.jpg",
                    1L
            ));
            productoRepository.save(new Producto(
                    "Termometro Digital de Cocina",
                    "Complemento ideal para controlar la temperatura exacta del ganache.",
                    "EduCocina Store",
                    false,
                    "Utensilios",
                    8990,
                    15,
                    "https://educocina-media.s3.amazonaws.com/productos/termometro.jpg",
                    1L
            ));

            // Paquete del Curso 2: Decoracion con Crema Vegetal Estable
            productoRepository.save(new Producto(
                    "Crema Vegetal Bravo Crem 1L",
                    "Crema profesional para batir y decorar tortas de vitrina con punto firme.",
                    "Master Martini",
                    true,
                    "Reposteria",
                    4990,
                    20,
                    "https://educocina-media.s3.amazonaws.com/productos/bravo-crem.jpg",
                    2L
            ));
            productoRepository.save(new Producto(
                    "Set de Boquillas y Mangas Pasteleras",
                    "Kit reutilizable con 6 boquillas de acero inoxidable para decoracion.",
                    "EduCocina Store",
                    false,
                    "Utensilios",
                    6990,
                    18,
                    "https://educocina-media.s3.amazonaws.com/productos/boquillas.jpg",
                    2L
            ));

            // Paquete del Curso 3: Masa Hojaldrada con Margarina Profesional
            productoRepository.save(new Producto(
                    "Margarina de Hojaldre Gioia 2kg",
                    "Margarina en placa de alta plasticidad para laminado y pliegues crocantes.",
                    "Master Martini",
                    true,
                    "Panaderia",
                    9490,
                    15,
                    "https://educocina-media.s3.amazonaws.com/productos/gioia-hojaldre.jpg",
                    3L
            ));
            productoRepository.save(new Producto(
                    "Harina Repostera Especial 1kg",
                    "Harina refinada ideal para masas laminadas y pasteleria fina.",
                    "Molino Sur",
                    false,
                    "Panaderia",
                    2490,
                    40,
                    "https://educocina-media.s3.amazonaws.com/productos/harina.jpg",
                    3L
            ));

            // Producto general de la tienda (sin curso especifico)
            productoRepository.save(new Producto(
                    "Crema de Avellanas Caravella 1kg",
                    "Crema untable de avellana y cacao lista para rellenos y cobertura.",
                    "Master Martini",
                    true,
                    "Chocolateria",
                    12990,
                    12,
                    "https://educocina-media.s3.amazonaws.com/productos/caravella-avellana.jpg",
                    null
            ));
        }
    }
}