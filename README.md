# Plataforma de Gestión Empresarial TechSolutions

TechSolutions S.A. es una empresa peruana que desarrolla soluciones tecnológicas para pymes. Esta plataforma integra ventas, inventario, pagos y reportes financieros, cumpliendo los objetivos y requerimientos funcionales del caso práctico.

---

## ✅ Funcionalidades implementadas y pruebas

### 1️⃣ Pagos — Adapter (RF1, RF2)
**Objetivo:** Integrar pasarelas de pago y permitir habilitar/deshabilitar.

| Prueba | Endpoint | Resultado esperado | Resultado actual |
|--------|----------|-----------------|----------------|
| Listar pasarelas | `GET /payments/list` | `["PAYPAL","YAPE","PLIN"]` | OK |
| Deshabilitar Yape | `POST /payments/disable/YAPE` | Pasarela deshabilitada | OK |
| Intentar pagar con Yape deshabilitado | `POST /payments/pay/YAPE?amount=10` | Devuelve `Pasarela deshabilitada` | OK |
| Habilitar Yape | `POST /payments/enable/YAPE` | Pasarela habilitada | OK |
| Pagar con Yape funcionando | `POST /payments/pay/YAPE?amount=10` | Devuelve `"OK"` | OK |

**Patrón usado:** Adapter

---

### 2️⃣ Reportes — Proxy (RF3, RF4)
**Objetivo:** Controlar acceso a reportes según roles.

| Prueba | Usuario | Endpoint | Resultado esperado | Resultado actual |
|--------|--------|----------|-----------------|----------------|
| Acceder a reporte financiero | gerente / pass | `GET /reports/financial` | `{ "ventas": 10000, "costos": 4000, "utilidad": 6000 }` | OK |
| Intentar acceder como usuario normal | user / pass | `GET /reports/financial` | `Acceso denegado. Solo Gerente o Contador` | OK |

**Patrón usado:** Proxy

---

### 3️⃣ Inventario — Observer (RF5, RF6)
**Objetivo:** Alertar cuando el stock es bajo.

| Prueba | Endpoint | Datos | Resultado esperado | Resultado actual |
|--------|----------|------|-----------------|----------------|
| Crear producto sin ID | `POST /products` | `{ "name": "Cuaderno", "stock": 3, "minStock": 5, "basePrice": 4.0 }` | Producto creado + alerta: `ALERTA: Stock bajo de Cuaderno` | OK |
| Actualizar producto (stock = 2) | `PUT /products/{id}` | `{ "stock": 2 }` | Alerta disparada nuevamente | OK |

**Patrón usado:** Observer

---

### 4️⃣ Pedidos — Command + Memento (RF7, RF8)
**Objetivo:** Registrar cambios de pedidos y poder revertirlos.

| Prueba | Endpoint | Datos | Resultado esperado | Resultado actual |
|--------|----------|------|-----------------|----------------|
| Crear pedido | `POST /pedidos?cliente=Joel&total=50` | - | Snapshot correcto: `{ "id": 1, "cliente": "Joel", "estado": "CREADO", "snapshot": "1:Joel:CREADO:50.0" }` | OK |
| Cambiar estado del pedido | `POST /pedidos/1/state?state=PROCESADO` | - | `"estado": "PROCESADO"` | OK |
| Restaurar último estado | `POST /pedidos/restore` | - | `"estado": "CREADO"` | OK |

**Patrones usados:** Command + Memento

---

### 5️⃣ Catálogo — Iterator (RF11, RF12)
**Objetivo:** Navegar productos con paginación.

| Prueba | Endpoint | Parámetros | Resultado esperado | Resultado actual |
|--------|----------|------------|-----------------|----------------|
| Listar productos paginados | `GET /products/paged` | `?page=0&size=5` | Lista de productos + metadata de paginación | OK |

**Patrón usado:** Iterator

---

## 🔧 Tecnologías utilizadas

- Java 17, Spring Boot
- Spring Security
- Lombok
- Spring Data JPA
- H2 / PostgreSQL
- Thymeleaf (panel de administración)
- Swagger (documentación y pruebas de API)

---

## 🚀 Cómo ejecutar

1. Clonar el repositorio:
```bash
git clone <URL_DEL_REPO>
cd <NOMBRE_REPO>
```

2.Acceder a Swagger para probar las rutas


```bash
http://localhost:8080/swagger-ui/index.html
```

