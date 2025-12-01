# API Endpoints para Huerto Hogar

Este documento describe todos los endpoints necesarios para migrar el almacenamiento de `localStorage` a una API REST.

---

## Base URL

```
https://api.huertohogar.com/v1
```

O en desarrollo local:

```
http://localhost:3000/api/v1
```

---

## Autenticación

Todas las rutas protegidas requieren un header `Authorization`:

```
Authorization: Bearer <token>
```

---

## 1. Usuarios / Autenticación

### 1.1 Registro de usuario

```http
POST /auth/register
```

**Body:**
```json
{
  "fullName": "string",
  "email": "string",
  "password": "string"
}
```

**Response 201:**
```json
{
  "id": "uuid",
  "fullName": "string",
  "email": "string",
  "isAdmin": false,
  "createdAt": "ISO8601",
  "token": "jwt_token"
}
```

**Errores:**
- `400` - Datos inválidos
- `409` - El correo ya está registrado

---

### 1.2 Inicio de sesión

```http
POST /auth/login
```

**Body:**
```json
{
  "email": "string",
  "password": "string"
}
```

**Response 200:**
```json
{
  "id": "uuid",
  "fullName": "string",
  "email": "string",
  "isAdmin": boolean,
  "createdAt": "ISO8601",
  "token": "jwt_token"
}
```

**Errores:**
- `401` - Credenciales inválidas

---

### 1.3 Obtener usuario actual (perfil)

```http
GET /auth/me
```

**Headers:** `Authorization: Bearer <token>`

**Response 200:**
```json
{
  "id": "uuid",
  "fullName": "string",
  "email": "string",
  "isAdmin": boolean,
  "createdAt": "ISO8601"
}
```

---

### 1.4 Cerrar sesión

```http
POST /auth/logout
```

**Headers:** `Authorization: Bearer <token>`

**Response 204:** No content

---

### 1.5 Listar todos los usuarios (Admin)

```http
GET /users
```

**Headers:** `Authorization: Bearer <token>` (solo admin)

**Response 200:**
```json
[
  {
    "id": "uuid",
    "fullName": "string",
    "email": "string",
    "isAdmin": boolean,
    "createdAt": "ISO8601"
  }
]
```

---

## 2. Productos

### 2.1 Listar productos

```http
GET /products
```

**Query params opcionales:**
- `category` - Filtrar por categoría
- `search` - Buscar por nombre

**Response 200:**
```json
[
  {
    "id": "string",
    "name": "string",
    "category": "Frutas Frescas" | "Verduras Orgánicas" | "Productos Orgánicos" | "Productos Lácteos",
    "stock": number,
    "stockLabel": "string | null",
    "price": number,
    "image": "string | null"
  }
]
```

---

### 2.2 Obtener producto por ID

```http
GET /products/:id
```

**Response 200:**
```json
{
  "id": "string",
  "name": "string",
  "category": "string",
  "stock": number,
  "stockLabel": "string | null",
  "price": number,
  "image": "string | null"
}
```

---

### 2.3 Crear producto (Admin)

```http
POST /products
```

**Headers:** `Authorization: Bearer <token>` (solo admin)

**Body:**
```json
{
  "id": "string",
  "name": "string",
  "category": "Frutas Frescas" | "Verduras Orgánicas" | "Productos Orgánicos" | "Productos Lácteos",
  "stock": number,
  "stockLabel": "string | null",
  "price": number,
  "image": "string | null"
}
```

**Response 201:**
```json
{
  "id": "string",
  "name": "string",
  "category": "string",
  "stock": number,
  "stockLabel": "string | null",
  "price": number,
  "image": "string | null"
}
```

---

### 2.4 Actualizar producto (Admin)

```http
PUT /products/:id
```

**Headers:** `Authorization: Bearer <token>` (solo admin)

**Body:**
```json
{
  "name": "string",
  "category": "string",
  "stock": number,
  "stockLabel": "string | null",
  "price": number,
  "image": "string | null"
}
```

**Response 200:**
```json
{
  "id": "string",
  "name": "string",
  "category": "string",
  "stock": number,
  "stockLabel": "string | null",
  "price": number,
  "image": "string | null"
}
```

---

### 2.5 Eliminar producto (Admin)

```http
DELETE /products/:id
```

**Headers:** `Authorization: Bearer <token>` (solo admin)

**Response 204:** No content

---

### 2.6 Historial de productos eliminados (Admin)

```http
GET /products/history
```

**Headers:** `Authorization: Bearer <token>` (solo admin)

**Response 200:**
```json
[
  {
    "id": "string",
    "name": "string",
    "category": "string",
    "deletedAt": "ISO8601"
  }
]
```

---

## 3. Carrito

### 3.1 Obtener carrito del usuario

```http
GET /cart
```

**Headers:** `Authorization: Bearer <token>`

**Response 200:**
```json
{
  "items": [
    {
      "productId": "string",
      "nombre": "string",
      "precio": "string",
      "precioUnitario": number,
      "imagen": "string",
      "cantidad": number
    }
  ],
  "itemCount": number,
  "total": number
}
```

---

### 3.2 Agregar item al carrito

```http
POST /cart/items
```

**Headers:** `Authorization: Bearer <token>`

**Body:**
```json
{
  "productId": "string",
  "nombre": "string",
  "precio": "string",
  "precioUnitario": number,
  "imagen": "string",
  "cantidad": number,
  "stockMax": number
}
```

**Response 200:**
```json
{
  "status": "added" | "partial" | "out-of-stock" | "invalid",
  "addedQuantity": number,
  "remainingStock": number | null,
  "cart": { ... }
}
```

---

### 3.3 Actualizar cantidad de item

```http
PATCH /cart/items/:productId
```

**Headers:** `Authorization: Bearer <token>`

**Body:**
```json
{
  "cantidad": number
}
```

**Response 200:**
```json
{
  "cart": { ... }
}
```

---

### 3.4 Eliminar item del carrito

```http
DELETE /cart/items/:productId
```

**Headers:** `Authorization: Bearer <token>`

**Response 200:**
```json
{
  "cart": { ... }
}
```

---

### 3.5 Vaciar carrito

```http
DELETE /cart
```

**Headers:** `Authorization: Bearer <token>`

**Response 204:** No content

---

## 4. Pedidos / Ventas

### 4.1 Crear pedido (checkout)

```http
POST /orders
```

**Headers:** `Authorization: Bearer <token>` (opcional, permite anónimo)

**Body:**
```json
{
  "items": [
    {
      "productId": "string | null",
      "nombre": "string",
      "cantidad": number,
      "precioUnitario": number
    }
  ],
  "total": number
}
```

**Response 201:**
```json
{
  "id": "uuid",
  "userId": "uuid | null",
  "userEmail": "string | null",
  "userName": "string | null",
  "items": [ ... ],
  "total": number,
  "status": "pending" | "completed" | "cancelled",
  "createdAt": "ISO8601"
}
```

---

### 4.2 Listar pedidos (Admin)

```http
GET /orders
```

**Headers:** `Authorization: Bearer <token>` (solo admin)

**Query params opcionales:**
- `status` - Filtrar por estado
- `userId` - Filtrar por usuario
- `from` - Fecha inicio (ISO8601)
- `to` - Fecha fin (ISO8601)

**Response 200:**
```json
[
  {
    "id": "uuid",
    "userId": "uuid | null",
    "userEmail": "string | null",
    "userName": "string | null",
    "items": [ ... ],
    "total": number,
    "status": "pending" | "completed" | "cancelled",
    "createdAt": "ISO8601"
  }
]
```

---

### 4.3 Obtener pedido por ID

```http
GET /orders/:id
```

**Headers:** `Authorization: Bearer <token>`

**Response 200:**
```json
{
  "id": "uuid",
  "userId": "uuid | null",
  "userEmail": "string | null",
  "userName": "string | null",
  "items": [ ... ],
  "total": number,
  "status": "pending" | "completed" | "cancelled",
  "createdAt": "ISO8601"
}
```

---

### 4.4 Actualizar estado de pedido (Admin)

```http
PATCH /orders/:id
```

**Headers:** `Authorization: Bearer <token>` (solo admin)

**Body:**
```json
{
  "status": "pending" | "completed" | "cancelled"
}
```

**Response 200:**
```json
{
  "id": "uuid",
  "status": "string",
  ...
}
```

---

### 4.5 Historial de pedidos del usuario

```http
GET /orders/my
```

**Headers:** `Authorization: Bearer <token>`

**Response 200:**
```json
[
  {
    "id": "uuid",
    "items": [ ... ],
    "total": number,
    "status": "string",
    "createdAt": "ISO8601"
  }
]
```

---

## 5. Reseñas

### 5.1 Obtener reseñas de un producto

```http
GET /products/:productId/reviews
```

**Response 200:**
```json
[
  {
    "id": "uuid",
    "productId": "string",
    "userId": "uuid",
    "authorName": "string",
    "rating": 1-5,
    "comment": "string",
    "createdAt": "ISO8601"
  }
]
```

---

### 5.2 Crear reseña

```http
POST /products/:productId/reviews
```

**Headers:** `Authorization: Bearer <token>`

**Body:**
```json
{
  "rating": 1-5,
  "comment": "string"
}
```

**Response 201:**
```json
{
  "id": "uuid",
  "productId": "string",
  "userId": "uuid",
  "authorName": "string",
  "rating": number,
  "comment": "string",
  "createdAt": "ISO8601"
}
```

---

### 5.3 Eliminar reseña (Admin o autor)

```http
DELETE /products/:productId/reviews/:reviewId
```

**Headers:** `Authorization: Bearer <token>`

**Response 204:** No content

---

## 6. Tema / Preferencias

### 6.1 Obtener preferencias del usuario

```http
GET /preferences
```

**Headers:** `Authorization: Bearer <token>`

**Response 200:**
```json
{
  "theme": "light" | "dark"
}
```

---

### 6.2 Actualizar preferencias

```http
PUT /preferences
```

**Headers:** `Authorization: Bearer <token>`

**Body:**
```json
{
  "theme": "light" | "dark"
}
```

**Response 200:**
```json
{
  "theme": "light" | "dark"
}
```

---

## 7. Categorías

### 7.1 Listar categorías

```http
GET /categories
```

**Response 200:**
```json
[
  {
    "slug": "string",
    "name": "string",
    "description": "string",
    "image": "string"
  }
]
```

---

### 7.2 Obtener categoría por slug

```http
GET /categories/:slug
```

**Response 200:**
```json
{
  "slug": "string",
  "name": "string",
  "description": "string",
  "image": "string",
  "products": [ ... ]
}
```

---

## Resumen de Claves localStorage a Migrar

| Clave localStorage       | Endpoint(s) equivalente(s)                     |
|--------------------------|------------------------------------------------|
| `app_users`              | `GET/POST /users`, `POST /auth/register`       |
| `current_user`           | `GET /auth/me`, `POST /auth/login`             |
| `productos`              | `GET/POST/PUT/DELETE /products`                |
| `historialEliminados`    | `GET /products/history`                        |
| `carrito`                | `GET/POST/PATCH/DELETE /cart`                  |
| `app_orders`             | `GET/POST/PATCH /orders`                       |
| `app_reviews`            | `GET/POST/DELETE /products/:id/reviews`        |
| `app_theme`              | `GET/PUT /preferences`                         |

---

## Consideraciones de Implementación

### Backend recomendado
- **Node.js + Express** o **NestJS** con TypeScript
- Base de datos: **PostgreSQL** o **MongoDB**
- Autenticación: **JWT** con refresh tokens
- Validación: **Zod** o **Joi**

### Seguridad
- Usar HTTPS en producción
- Hash de contraseñas con **bcrypt**
- Rate limiting en endpoints de autenticación
- Validar y sanitizar todos los inputs
- CORS configurado correctamente

### Frontend (React)
- Crear un módulo `src/services/api.ts` con funciones para cada endpoint
- Usar **React Query** o **SWR** para manejo de cache y estado del servidor
- Almacenar el token JWT en memoria o `httpOnly` cookie (no localStorage por seguridad)
- Interceptor de Axios para añadir el header `Authorization`

---

## Ejemplo de Cliente API (TypeScript)

```typescript
// src/services/api.ts
const API_BASE = import.meta.env.VITE_API_URL || 'http://localhost:3000/api/v1'

let token: string | null = null

export const setToken = (t: string | null) => { token = t }

const request = async <T>(endpoint: string, options: RequestInit = {}): Promise<T> => {
  const headers: HeadersInit = {
    'Content-Type': 'application/json',
    ...(token ? { Authorization: `Bearer ${token}` } : {}),
    ...options.headers
  }

  const res = await fetch(`${API_BASE}${endpoint}`, { ...options, headers })

  if (!res.ok) {
    const error = await res.json().catch(() => ({ message: 'Error desconocido' }))
    throw new Error(error.message || `HTTP ${res.status}`)
  }

  if (res.status === 204) return undefined as T
  return res.json()
}

// Auth
export const authApi = {
  register: (data: { fullName: string; email: string; password: string }) =>
    request('/auth/register', { method: 'POST', body: JSON.stringify(data) }),
  login: (data: { email: string; password: string }) =>
    request('/auth/login', { method: 'POST', body: JSON.stringify(data) }),
  me: () => request('/auth/me'),
  logout: () => request('/auth/logout', { method: 'POST' })
}

// Products
export const productsApi = {
  list: (params?: { category?: string; search?: string }) =>
    request(`/products${params ? `?${new URLSearchParams(params)}` : ''}`),
  get: (id: string) => request(`/products/${id}`),
  create: (data: object) => request('/products', { method: 'POST', body: JSON.stringify(data) }),
  update: (id: string, data: object) => request(`/products/${id}`, { method: 'PUT', body: JSON.stringify(data) }),
  delete: (id: string) => request(`/products/${id}`, { method: 'DELETE' }),
  history: () => request('/products/history')
}

// Cart
export const cartApi = {
  get: () => request('/cart'),
  addItem: (data: object) => request('/cart/items', { method: 'POST', body: JSON.stringify(data) }),
  updateItem: (productId: string, cantidad: number) =>
    request(`/cart/items/${productId}`, { method: 'PATCH', body: JSON.stringify({ cantidad }) }),
  removeItem: (productId: string) => request(`/cart/items/${productId}`, { method: 'DELETE' }),
  clear: () => request('/cart', { method: 'DELETE' })
}

// Orders
export const ordersApi = {
  create: (data: object) => request('/orders', { method: 'POST', body: JSON.stringify(data) }),
  list: (params?: object) => request(`/orders${params ? `?${new URLSearchParams(params as any)}` : ''}`),
  get: (id: string) => request(`/orders/${id}`),
  updateStatus: (id: string, status: string) =>
    request(`/orders/${id}`, { method: 'PATCH', body: JSON.stringify({ status }) }),
  my: () => request('/orders/my')
}

// Reviews
export const reviewsApi = {
  list: (productId: string) => request(`/products/${productId}/reviews`),
  create: (productId: string, data: { rating: number; comment: string }) =>
    request(`/products/${productId}/reviews`, { method: 'POST', body: JSON.stringify(data) }),
  delete: (productId: string, reviewId: string) =>
    request(`/products/${productId}/reviews/${reviewId}`, { method: 'DELETE' })
}

// Preferences
export const preferencesApi = {
  get: () => request('/preferences'),
  update: (data: { theme: 'light' | 'dark' }) =>
    request('/preferences', { method: 'PUT', body: JSON.stringify(data) })
}

// Users (Admin)
export const usersApi = {
  list: () => request('/users')
}

// Categories
export const categoriesApi = {
  list: () => request('/categories'),
  get: (slug: string) => request(`/categories/${slug}`)
}
```

---

## Próximos Pasos

1. **Crear el backend** con los endpoints listados arriba
2. **Configurar base de datos** (PostgreSQL/MongoDB)
3. **Implementar autenticación JWT**
4. **Crear el módulo `src/services/api.ts`** en el frontend
5. **Migrar los contexts** (`AuthContext`, `CartContext`, `ProductContext`, `ThemeContext`) para usar la API en lugar de localStorage
6. **Agregar manejo de errores y loading states** en la UI
7. **Configurar variables de entorno** (`VITE_API_URL`)

---

*Documento generado el 30 de noviembre de 2025*
