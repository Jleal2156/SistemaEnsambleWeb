# 🏭 Sistema de Monitoreo del Ensamble de Prendas

## 📌 Descripción

El presente proyecto consiste en el desarrollo de una aplicación web para el monitoreo del proceso de ensamble de prendas en una empresa textil.
El sistema permite gestionar operarios, registrar información del proceso productivo y facilitar la toma de decisiones mediante el control de datos en tiempo real.

---

## 🎯 Objetivo

Desarrollar una solución web que permita registrar, consultar, actualizar y eliminar información relacionada con los operarios y procesos de ensamble de prendas, utilizando tecnologías Java Web.

---

## ⚙️ Tecnologías utilizadas

* ☕ Java (Servlets y JSP)
* 🗄️ MySQL
* 🔌 JDBC
* 🌐 Apache Tomcat
* 💻 NetBeans IDE
* 🎨 HTML, CSS, JavaScript
* 🧰 Bootstrap (para diseño)

---

## 🚀 Funcionalidades

✔ Registro de operarios
✔ Listado de operarios
✔ Edición de datos
✔ Eliminación de registros
✔ Validaciones en formularios
✔ Login básico de acceso
✔ Interfaz tipo dashboard

---

## 🔐 Credenciales de acceso

```text
Usuario: admin
Contraseña: 1234
```

---

## 🗄️ Base de Datos

```sql
CREATE DATABASE ensamble;

USE ensamble;

CREATE TABLE operario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    turno VARCHAR(50)
);
```

---

## ▶️ Ejecución del proyecto

1. Clonar repositorio:

```bash
git clone https://github.com/TU_USUARIO/SistemaEnsamble.git
```

2. Abrir en NetBeans

3. Configurar servidor Apache Tomcat

4. Ejecutar el proyecto

5. Acceder desde el navegador:

```text
http://localhost:8080/SistemaEnsamble
```

---

## 📂 Estructura del proyecto

```
src/
 ├── conexion/
 ├── dao/
 ├── modelo/
 └── servlet/

web/
 ├── index.jsp
 ├── formulario.jsp
 ├── lista.jsp
 └── editar.jsp
```

---

## 🧠 Metodología

El desarrollo del proyecto se basó en el modelo de desarrollo de software por capas:

* Capa de presentación (JSP)
* Capa lógica (Servlets)
* Capa de datos (DAO + JDBC)

---

## 📊 Resultados

El sistema permite gestionar la información del proceso de ensamble de manera eficiente, mejorando el control y seguimiento de la producción.

---

## 📌 Autor

👤 Nombre del Aprendiz
📚 Programa: Análisis y Desarrollo de Software
🏫 SENA

---

## 📄 Licencia

Este proyecto es de uso académico.
