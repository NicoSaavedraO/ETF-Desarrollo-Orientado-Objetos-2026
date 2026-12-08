# ETF-Desarrollo-Orientado-Objetos-2026

# EcoPrint

Sistema de gestión de órdenes para una imprenta, utilizando **Java**, **JavaFX** y **MySQL**.
El sistema se implementó con la estructura de **Modelo**, **Vista** y **Controlador**, junto a la implementación de un
**Repository** y el **DAO** para una gestión integra de clientes y órdenes de impresión (`Documento` y `Afiche`).

---

## Características Principales

* **Gestión de Órdenes (CRUD):** Registro, edición, avance de estado y eliminación con confirmación y persistencia en MySQL.
* **Polimorfismo y Reglas de Negocio:**
    * Cálculo dinámico de costos según tipo de trabajo (`Documento` por páginas y modalidad Blanco y negro / Color; `Afiche` por tamaño A2 / A3 y acabado Mate / Brillante).
    * Ciclo de vida controlado (`Pendiente` $\rightarrow$ `En proceso` $\rightarrow$ `Finalizada`), bloqueando la edición o eliminación de órdenes finalizadas.
* **Búsqueda en Tiempo Real:** Filtrado instantáneo por código de orden o nombre de cliente sin recargar la base de datos.
* **Interfaz Estilizada (CSS):** Vistas FXML desacopladas de la lógica con hoja de estilos externa (`ecoprint.css`).

---
## Nota
Para conectarse debes reemplazar `tu_usuario_SQL` y `tu_contraseña_SQL`
en `src/main/java/ConexionDB/ConexionDB.java`
---

## Arquitectura del Proyecto

```text
src/main/
├── java/
│   ├── app/              # Punto de entrada (Launcher y App con inyección de dependencias)
│   ├── ConexionDB/       # Gestión centralizada de conexión JDBC a MySQL
│   ├── controller/       # Controladores JavaFX (MainController, OrdenFormController)
│   ├── dao/              # Interfaces DAO, implementaciones JDBC y PersistenciaException
│   ├── model/            # Entidades de dominio (Cliente, OrdenImpresion, Documento, Afiche, Resumible)
│   └── repository/       # Lógica de negocio y coordinación entre DAOs (EcoPrintRepository)
└── resources/
    ├── css/              # Hoja de estilos externa (ecoprint.css)
    └── view/             # Vistas de interfaz gráfica (main-view.fxml, orden-form-view.fxml)