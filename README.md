# Proyecto Spring Boot - Sistema de Restaurante

## Integrantes
- Andrés Ríos
- Paola Arismendi

## Tema, Entidades y Relaciones

**Tema:** Sistema de gestión de restaurante con mesas, meseros y pedidos.

**Entidades:**
- **Mesa:** Representa una mesa del restaurante. Tiene número y capacidad.
- **Mesero:** Representa un mesero del restaurante. Tiene nombre y turno.
- **Pedido:** Representa un pedido realizado en el restaurante. Tiene descripción y total.

**Relaciones:**
- Una **Mesa** puede tener muchos **Pedidos** (1 → N)
- Un **Pedido** pertenece a un **Mesero** (1 → 1)

## Explicación del funcionamiento

El sistema modela un restaurante donde cada mesa puede acumular múltiples pedidos a lo largo del día. Cada pedido está atendido por un mesero específico. Las entidades están mapeadas con JPA y Spring Boot genera automáticamente las tablas en PostgreSQL al iniciar la aplicación.

## Diagrama de base de datos

![Diagrama BD](docs/diagrama.png)

