# 🍳 EduCocina MM (Master Martini)

> Plataforma educativa y comunitaria de cocina y repostería profesional, conectada con microservicios en la nube e integrada con los insumos y productos de la marca Master Martini.

---

## 🚀 Características Principales del Proyecto

* **Arquitectura de Microservicios en la Nube (AWS):** Backend distribuido y escalable desplegado en instancias de Amazon EC2 (`ms-usuarios`, `ms-cursos` y `ms-productos`), asegurando alta disponibilidad y rendimiento óptimo.
* **Aplicación Móvil Nativa (Android):** Desarrollada con **Jetpack Compose** bajo un diseño moderno, fluido y 100% adaptativo (Material Design 3).
* **Gestión de Cursos y Módulos Interactivos:** Estructura modular pensada para guiar al estudiante paso a paso, incluyendo visualización de videos, recetas detalladas y emisión de diplomas digitales.
* **Galería Comunitaria y Moderación:** Espacio interactivo donde los usuarios pueden compartir sus evidencias fotográficas de cocina y los administradores supervisar el contenido.
* **Canal Directo de Soporte:** Integración nativa con WhatsApp flotante para atención personalizada y resolución de dudas en tiempo real.

---

## 🛠️ Tecnologías y Herramientas Utilizadas

### **Frontend (Móvil)**
* **Kotlin & Jetpack Compose:** Framework moderno de UI declarativa para Android.
* **Android Studio & IntelliJ IDEA:** Entornos de desarrollo principales.
* **Retrofit & Corrutinas de Kotlin:** Consumo eficiente de APIs REST asíncronas.
* **Navigation Compose:** Gestión fluida de pantallas y rutas dentro de la aplicación.

### **Backend & Infraestructura (Cloud)**
* **Java & Spring Boot:** Desarrollo robusto de los microservicios (`ms-usuarios`, `ms-cursos`, `ms-productos`).
* **Docker & Docker Compose:** Contenerización y despliegue automatizado de microservicios y bases de datos MySQL en servidores **AWS EC2**.
* **Git & GitHub:** Control de versiones profesional ejecutado íntegramente desde la consola de comandos.

---

## ♿ Enfoque en Accesibilidad

En **EduCocina MM** entendemos que la educación digital debe ser inclusiva y accesible para todos los usuarios. Para lograrlo, la aplicación incorpora:

* **Soporte de Tema Oscuro y Claro:** Adaptación automática y manual de contrastes para reducir la fatiga visual y facilitar la lectura en distintas condiciones de iluminación.
* **Diseño Inclusivo y Tipografías Escalables:** Uso de componentes estandarizados de Material 3 con áreas táctiles amplias y jerarquías claras que facilitan la navegación a personas con dificultades motoras o visuales.
* **Flujos Simplificados:** Pantallas de autenticación y navegación directas con validaciones visuales y de texto claras en los campos de error.

---

## 🛒 Conexión con los Productos de la Marca (Master Martini)

La aplicación actúa como un puente directo entre el contenido educativo y el catálogo comercial de **Master Martini**:
* **Visor de Catálogos e Insumos:** Integración con el microservicio de productos (`ms-productos`) para recomendar los insumos y herramientas profesionales adecuados para cada receta o módulo de repostería.
* **Identidad de Marca:** Interfaz personalizada con la paleta de colores corporativa y los elementos visuales oficiales (`logo_master_martini` y `footer_master_martini`), reforzando la experiencia de fidelización del cliente y estudiante.
