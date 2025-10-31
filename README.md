# Servicio de facturación (Spring Boot)

Proyecto pequeño para gestionar clientes, productos y facturas. Conexión pensada para MySQL (MySQL Workbench).

Requisitos
- Java 17+ (o la versión usada en el proyecto)
- Maven
- MySQL (o MariaDB)

Configuración rápida
1. Crear la base de datos ejecutando `src/main/resources/schema-mysql.sql` en MySQL Workbench.
2. Actualizar `src/main/resources/application.properties` si el usuario/contraseña de MySQL difieren (por defecto usuario: `root`, password: `admin`).
3. Ejecutar con Maven:

```bash
mvnw.cmd spring-boot:run
```

Endpoints principales

Clientes (base path: `/api/cliente`)
- GET /api/cliente → listar todos los clientes
- GET /api/cliente/{id} → obtener cliente por id
- POST /api/cliente → crear cliente (cuerpo JSON)
- PUT /api/cliente/{id} → actualizar cliente (no implementado en detalle en controlador original)
- DELETE /api/cliente/{id} → eliminar cliente

Productos (base path: `/api/productos`)
- GET /api/productos → listar productos
- GET /api/productos/{id} → obtener producto
- POST /api/productos → crear producto
- PUT /api/productos/{id} → actualizar producto
- DELETE /api/productos/{id} → eliminar producto

Facturas (base path: `/api/facturas`)
- GET /api/facturas → listar facturas
- GET /api/facturas/{id} → obtener factura
- POST /api/facturas → crear factura
  - Cuerpo ejemplo:
  ```json
  {
    "clienteId": 1,
    "descuento": 0.0,
    "items": [
      { "productoId": 1, "cantidad": 2 },
      { "productoId": 2, "cantidad": 1 }
    ]
  }
  ```

Notas de implementación
- Al crear una factura se valida stock de cada producto y se reduce el stock.
- Se calculan subtotales y se aplica 15% de IVA a productos con tasa >= 15.
- Manejo de errores simple mediante excepciones (se pueden mejorar usando @ControllerAdvice).

Pruebas
- Usar Postman/Insomnia para probar los endpoints. Se recomienda crear algunos clientes y productos antes de crear facturas.

Archivos añadidos
- `src/main/resources/schema-mysql.sql` → script de creación de DB/tables
- Nuevas clases: `DetalleFactura`, `FacturaServicio`, DTOs para crear facturas, controladores para productos y facturas.
