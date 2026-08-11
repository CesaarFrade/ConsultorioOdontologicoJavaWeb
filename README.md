# 🦷 Consultorio Odontológico - Java Web

Sistema web para la gestión de un consultorio odontológico: administración de **usuarios**, **odontólogos** y **pacientes**, con autenticación de sesión, altas, bajas, edición y listado de registros.

Proyecto desarrollado con **JSP + Servlets + JPA (EclipseLink)** sobre **Jakarta EE 8**, con interfaz basada en el template **SB Admin 2** (Bootstrap 4).

---

## ✨ Funcionalidades

- **Login / logout** con sesión HTTP (`SvLogin`) y control de acceso.
- **Gestión de usuarios** (CRUD): alta, edición, eliminación y listado con rol.
- **Gestión de odontólogos** (CRUD): datos personales + especialidad.
- **Gestión de pacientes** (CRUD): datos personales, obra social y tipo de sangre.
- Listados con **DataTables** (búsqueda y ordenamiento).
- Dashboard/índice con plantilla administrativa SB Admin 2.
- Modelo de datos extensible (turnos, horarios, responsables y secretarios ya modelados en JPA).

## 🧱 Tecnologías

| Capa | Tecnología |
|------|------------|
| Lenguaje | Java 8 |
| Plataforma | Jakarta EE 8 (Java EE 8) |
| Frontend | JSP, HTML5, Bootstrap 4, jQuery, Font Awesome, DataTables |
| Template | [Start Bootstrap SB Admin 2](https://startbootstrap.com/theme/sb-admin-2) |
| ORM | JPA 2.2 con EclipseLink 2.7.10 |
| Base de datos | MySQL (Connector/J 8.0.17) |
| Build | Maven (WAR) |
| Servidor | GlassFish / Payara / Apache Tomcat |

## 📁 Estructura del proyecto

```
ConsultorioOdontologicoJavaWeb/
├── ConsultorioOdontologico/            # Proyecto Maven (WAR)
│   ├── pom.xml
│   └── src/main/
│       ├── java/
│       │   ├── com/mycompany/consultorioodontologico/
│       │   │   ├── logica/             # Entidades JPA + lógica de negocio
│       │   │   │   ├── Persona.java    # Clase base (herencia TABLE_PER_CLASS)
│       │   │   │   ├── Odontologo.java
│       │   │   │   ├── Paciente.java
│       │   │   │   ├── Secretario.java
│       │   │   │   ├── Responsable.java
│       │   │   │   ├── Usuario.java
│       │   │   │   ├── Horario.java
│       │   │   │   ├── Turno.java
│       │   │   │   └── Controladora.java
│       │   │   └── persistencia/       # Controladores JPA (DAO)
│       │   └── servlets/               # Controladores HTTP (MVC)
│       │       ├── SvLogin.java
│       │       ├── SvUsuarios.java     / SvEditUsuarios / SvElimUsuarios
│       │       ├── SvOdontologos.java  / SvEditOdontologos / SvElimOdontologos
│       │       └── SvPacientes.java    / SvEditPacientes / SvElimPacientes
│       ├── resources/
│       │   └── META-INF/persistence.xml
│       └── webapp/
│           ├── index.jsp, login.jsp, loginError.jsp, sinLogin.jsp
│           ├── altaUsuario.jsp / editarUsuario.jsp / verUsuarios.jsp
│           ├── altaOdontologo.jsp / editarOdontologo.jsp / verOdontologos.jsp
│           ├── altaPaciente.jsp / editarPaciente.jsp / verPacientes.jsp
│           └── components/  + vendor/ (SB Admin 2)
├── DCOdontologíaUML.drawio             # Diagrama UML (draw.io)
├── DiagramaClasesOdontologíaFoto.png   # Diagrama de clases
└── startbootstrap-sb-admin-2-gh-pages/ # Template base sin personalizar
```

## 🗄️ Modelo de datos

- `Persona` (base, con herencia `TABLE_PER_CLASS`): id, nombre, apellidos, sexo, teléfono, dirección, fecha de nacimiento.
- `Odontologo` → `Persona` + especialidad, horario (1:1) y usuario (1:1).
- `Paciente` → `Persona` + obra social, tipo de sangre y responsable (1:1).
- `Secretario`, `Responsable` → `Persona`.
- `Turno` → fecha, hora, odontólogo (N:1) y paciente (N:1).
- `Horario` → hora de inicio y fin.
- `Usuario` → nombre de usuario, contraseña y rol.

Los diagramas UML se encuentran en la raíz del repositorio:

| Archivo | Descripción |
|---------|-------------|
| `DCOdontologíaUML.drawio` | Diagrama editable (abrir en [draw.io](https://app.diagrams.net)) |
| `DiagramaClasesOdontologíaFoto.png` | Diagrama de clases exportado |

## ⚙️ Requisitos previos

- **JDK 8** o superior
- **Apache Maven 3.x**
- **MySQL** (puerto por defecto `3307` en la configuración)
- Servidor de aplicaciones **GlassFish / Payara / Tomcat** (compatible con Jakarta EE 8)

## 🚀 Puesta en marcha

### 1. Crear la base de datos

La unidad de persistencia está configurada en `src/main/resources/META-INF/persistence.xml`:

```xml
jdbc:mysql://localhost:3307/clinica_odonto
usuario: root
contraseña: (vacía)
```

Crea la base de datos manualmente (las tablas se generan automáticamente con JPA, ya que `schema-generation` está en `create`):

```sql
CREATE DATABASE clinica_odonto;
```

> ⚠️ Si tu MySQL usa otro puerto o credenciales, edítalos en `persistence.xml`.

### 2. Compilar

```bash
cd ConsultorioOdontologico
mvn clean package
```

Se genera el archivo `target/ConsultorioOdontologico-1.0-SNAPSHOT.war`.

### 3. Desplegar

Despliega el `.war` en tu servidor de aplicaciones (p. ej. administrador de GlassFish/Payara o la carpeta `webapps` de Tomcat) y accede a:

```
http://localhost:8080/ConsultorioOdontologico/
```

### 4. Primer ingreso

1. Regístrate como usuario desde el formulario **Alta de Usuario** (o inserta un `Usuario` directamente en la base).
2. Inicia sesión desde `login.jsp`.

## 🔌 Endpoints (Servlets)

| URL | Método | Acción |
|-----|--------|--------|
| `/SvLogin` | POST | Inicia sesión |
| `/SvUsuarios` | GET / POST | Listar / crear usuarios |
| `/SvEditUsuarios` | POST | Editar usuario |
| `/SvElimUsuarios` | POST | Eliminar usuario |
| `/SvOdontologos` | GET / POST | Listar / crear odontólogos |
| `/SvEditOdontologos` | POST | Editar odontólogo |
| `/SvElimOdontologos` | POST | Eliminar odontólogo |
| `/SvPacientes` | GET / POST | Listar / crear pacientes |
| `/SvEditPacientes` | POST | Editar paciente |
| `/SvElimPacientes` | POST | Eliminar paciente |

## 🗺️ Roadmap

- [ ] Gestión de **turnos** (agendar, cancelar, listar).
- [ ] Gestión de **horarios** por odontólogo.
- [ ] Registro de **responsables** y **secretarios** desde la UI.
- [ ] Mejorar la seguridad de contraseñas (hash) y control de roles.

## 👤 Autor

**César Frade** · [@CesaarFrade](https://github.com/CesaarFrade)

Proyecto académico para la materia de Programación con Tecnologías Web (Java).
