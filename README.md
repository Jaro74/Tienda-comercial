## 🎯 Objetivo
> **Estado:** *Proyecto en desarrollo (no finalizado).*  
> Aún faltan módulos y pruebas por implementar; se entregan funcionalidades básicas y estructura preparada para crecer.
> Se ampliará con un nuevo proyecto con SPRING BOOT

- Desarrollar una aplicación de **gestión comercial** (clientes, proveedores, productos y ventas) con **roles y autenticación**.
- Seguir **arquitectura por capas** y buenas prácticas (reutilización de código con utilidades de tablas y mensajes).
- Dejar una base extensible para distintos negocios (tienda genérica) con foco en mantenibilidad y pruebas automatizadas.

## 🧱 Stack

-Lenguaje/Runtime: Java 24
-Interfaz gráfica: Swing
-Gestión de dependencias / build: Maven
-IDE: NetBeans
-Persistencia: JPA (con JpaController generados)
-Patrón: Arquitectura en capas (IGU/UI, Lógica, Persistencia)

## ✨ Características principales

-Login con roles (p. ej. administrador, usuario):
-Administrador: acceso a pantalla de administración de roles (alta/baja/modificación).
-Usuario: acceso directo a pantalla secundaria con módulos de Proveedores, Clientes, Productos y Ventas.
-Modelado de dominio con herencia:
-Clase abstracta Persona → implementada por Usuario, Proveedor, Cliente.
-Clase Dirección → variantes DirecciónEnvío y DirecciónFísica.
-Utilidades para evitar duplicación:
-MensajesUtiles (diálogos de información/confirmación/error).
-TablaUtils (config común de JTable, modelos, ancho de columnas, etc.).
-TablaCargar (carga/refresh de datos en tablas).
-IGU principal (login) y IGU secundaria (navegación a módulos).

## 🗺️ Arquitectura

-Arquitectura por capas generada y organizada en:
-IGU (UI): formularios Swing (login, secundaria, módulos).
-Lógica/Servicios: validaciones de negocio y orquestación.
-Persistencia: entidades JPA y JpaController para CRUD.

## ✅ Requisitos previos

-JDK 24 instalado y configurado.
-Maven (si compilas fuera de NetBeans).
-Base de datos compatible con JPA (por ejemplo, H2/MySQL/SQLite/JPA Provider).

>⚠️ Ajusta la configuración en persistence.xml según el motor que utilices.

## 🔐 Configuración

-Edita src/main/resources/META-INF/persistence.xml:
-Unidad de persistencia.
-Propiedades de conexión (javax.persistence.jdbc.url, user, password, driver).
-Estrategia de DDL (hibernate.hbm2ddl.auto si aplicas Hibernate: update / validate / create).
-Variables sensibles (usuarios/contraseñas) pueden moverse a variables de entorno y leerse en tiempo de ejecución si lo prefieres.

##▶️ Puesta en marcha

NetBeans (recomendado)

-Abrir el proyecto (pom.xml) en NetBeans.
-Asegura que el Proyecto usa JDK 24 (Propiedades del Proyecto → Build → Compiling/Run).
-Configura la unidad de persistencia (si usas asistentes de NetBeans/JPA).
-Run (F6) para ejecutar la IGU principal (login).

## 🧭 Roadmap
- [ ] Implementar suite de **tests** (unitarios, integración JPA con H2/Testcontainers) y **JaCoCo**.
- [ ] Validaciones avanzadas y mensajes de error contextualizados.
- [ ] Filtros/búsquedas en tablas (clientes, proveedores, productos).
- [ ] Exportación a CSV/PDF de listados.
- [ ] Internacionalización (i18n).
- [ ] Hacer el proyecto con SPRING BOOT
