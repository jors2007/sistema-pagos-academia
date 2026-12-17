# AGENTS.md — administrador-pagos-academia

## Contexto del Proyecto
Sistema de gestión de pagos, inscripciones y clases particulares para academia (ICEPOL).
El proyecto está desarrollado en Java con Spring Boot y Maven, enfocado en mantener un código limpio, tipado estricto y lógica de negocio clara antes de persistir datos.

## Stack Tecnológico
- **Lenguaje:** Java (según la versión configurada en `pom.xml`)
- **Framework:** Spring Boot + Spring Data JPA
- **Gestor de dependencias:** Maven (`pom.xml`)
- **Base de datos:** Relacional (MySQL / según `application.properties`)

## Arquitectura y Convenciones de Código
1. **Modelado de dominio:**
   - Mantener las entidades de negocio separadas y con responsabilidades claras (ej. `Curso`, `Duracion`, `Inscripcion`, `ClaseParticular`).
   - No fusionar clases si tienen comportamiento o métodos propios (respetar `Duracion` separado de `Curso`).
   - Las relaciones en Java y las tablas intermedias en BD deben ser consistentes con el diagrama UML del proyecto.
2. **Precisión numérica / dinero:**
   - Usar siempre `BigDecimal` para montos, precios, deudas y cálculos financieros. **Nunca** usar `double` ni `float` para dinero.
   - Recordar que `BigDecimal` es inmutable: siempre reasignar el resultado (`total = total.add(subtotal)`).
   - Evitar `new BigDecimal(double)`; usar `BigDecimal.valueOf(...)` o `new BigDecimal("...")`.
3. **Lógica de negocio:**
   - Métodos de cálculo como `recalcularDeuda()` deben iterar sobre las colecciones correspondientes (`clasesParticulares` e `inscripciones`) asegurando que los valores estén actualizados antes de sumar.
   - Inicializar las listas (`new ArrayList<>()`) para evitar `NullPointerException`.
4. **JPA y anotaciones:**
   - Agregar las anotaciones (`@Entity`, `@Id`, `@GeneratedValue`, `@ManyToOne`, `@OneToMany`, etc.) sin romper la lógica de negocio ya escrita en los modelos.
   - Evitar referencias circulares infinitas en `toString()` o serialización JSON.
5. **Estilo y idioma:**
   - Nombres de clases, atributos, métodos y mensajes de commit en **español** (siguiendo el dominio del proyecto).
   - Código simple, legible y sin sobreingeniería innecesaria.

## Reglas para el Agente (OpenCode)
- **Antes de editar:** Lee siempre el `pom.xml` y los archivos involucrados para respetar los nombres exactos de paquetes, clases y métodos existentes.
- **Cambios pequeños y explicados:** No reescribas archivos enteros si solo hay que ajustar un método o agregar anotaciones. Explica brevemente *qué* cambiaste y *por qué* (el objetivo es entender y aprender el código).
- **No inventar dependencias:** Usa únicamente las dependencias ya declaradas en `pom.xml`. Si hace falta alguna nueva, pregúntame primero antes de modificar el `pom.xml`.
- **No romper compilación:** Después de realizar cambios relevantes, sugiere o ejecuta el comando de compilación de Maven (`mvn compile` o `./mvnw compile`) para verificar que no haya errores de sintaxis ni imports faltantes.
- **Seguridad:** No subas ni expongas contraseñas reales en `application.properties` ni en el historial de Git.