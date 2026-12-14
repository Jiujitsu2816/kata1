# Kata 1 – Familiarización con IntelliJ IDEA y flujo básico de Git

<!-- Antes de subir este README: sustituye todo lo marcado con TODO y borra estos comentarios. -->

**Rama final evaluable:** `master` · **Rama de trabajo:** `develop`

## Objetivo

Crear varias veces el mismo microproyecto Java en IntelliJ IDEA para automatizar el uso del entorno
(crear, ejecutar, navegar, depurar y refactorizar) y el flujo básico de Git/GitHub
(`develop` → commits → integración en `master` → push).

El microproyecto modela una persona y calcula su edad a partir de la fecha de nacimiento.

## Requisitos

| Herramienta | Versión |
|---|---|
| JDK | **25 o superior** (se usa `static void main` sin `public`, disponible desde JDK 25) |
| Maven | 3.9 o superior (o ejecutar directamente desde IntelliJ) |
| Dependencias | Ninguna en ejecución; JUnit 5 para las pruebas |

> Nota de entorno: <!-- TODO: si tuviste algún problema configurando el JDK en IntelliJ, cuéntalo aquí
> (por ejemplo, que el proyecto venía configurado con openjdk-27 y lo cambiaste a JDK 25 en
> File → Project Structure → Project SDK). -->

## Compilar y ejecutar

Desde IntelliJ: abrir la carpeta del repositorio (detecta el `pom.xml`), abrir `Main` y pulsar
**Run** (*Ctrl+Shift+F10* / *⌃⇧R*).

Desde la terminal:

```bash
mvn compile exec:java
```

Salida esperada (la edad depende del día en que se ejecute):

```text
Nombre: Carlos
Nacimiento: 2005-04-15
Edad: 21
```

## Estructura y clases principales

```text
src/main/java/software/ulpgc/katas/
├── Person.java   Clase de dominio (record): nombre y fecha de nacimiento; calcula la edad
└── Main.java     Punto de entrada: crea una persona y muestra sus datos por consola
```

- **`Person`**: `record Person(String name, LocalDate birthday)`. Sus atributos son privados y
  finales. El constructor valida que el nombre no esté vacío y que la fecha no sea nula ni futura.
  `ageAt(LocalDate fecha)` calcula los años cumplidos en una fecha (se puede probar con fechas fijas)
  y `age()` lo hace para hoy.
- **`Main`**: solo orquesta el ejemplo; no contiene lógica de cálculo.

Paquete base: `software.ulpgc.katas`.

## Flujo Git usado

1. Repositorio creado en IntelliJ y publicado en GitHub (`kata1`).
2. Trabajo en la rama `develop`.
3. En cada repetición, tres commits como mínimo: **creación**, **implementación** y **limpieza/documentación**.
4. Integración en `master` con `git merge --no-ff develop` y `git push`.

| Repetición | Rama / etiqueta | Commits | Variación |
|---|---|---|---|
| 1 | `trie1` | creation, implement | — |
| 2 | `trie2` | creation, implement | <!-- TODO --> |
| 3 | `develop` → `master` | Creacion, Implementacion | Formato del constructor en varias líneas |
| 4 | <!-- TODO: rama de la repetición nueva --> | <!-- TODO --> | <!-- TODO --> |

## Comprobación desde una copia limpia

```bash
git clone https://github.com/Jiujitsu2816/kata1.git /tmp/kata1-limpia
```

```bash
cd /tmp/kata1-limpia && mvn compile exec:java
```

<!-- TODO: pega aquí la salida obtenida o una captura. -->

## Shortcuts practicados

| Acción | Shortcut (Windows/Linux) | Para qué |
|---|---|---|
| Ejecutar | Ctrl+Shift+F10 | Ejecutar la clase actual |
| Depurar | Shift+F9 | Ejecutar con el depurador |
| Breakpoint | Ctrl+F8 | Poner o quitar un punto de ruptura |
| Renombrar | Shift+F6 | Refactorización segura de clases y métodos |
| Buscar en todo | Shift Shift | Encontrar clases, ficheros y acciones |
| Ir a la declaración | Ctrl+B | Navegar al código de un método |
| Reformatear | Ctrl+Alt+L | Dar formato al código |
| Autocompletar | Ctrl+Espacio | Completar código |

<!-- TODO: deja solo los que realmente usaste y añade los tuyos. -->

## Verificación

- Pruebas automatizadas (`mvn test`): `PersonTest` comprueba que `ageAt` da 19 el 14-04-2025 (día
  antes del cumpleaños) y 20 el 15-04-2025, y que el constructor rechaza un nombre vacío y una fecha futura.
- Depurador: breakpoint en el constructor de `Person` (se ven `name` y `birthday`) y en `ageAt`
  (se ve el `Period` calculado). <!-- TODO: captura -->
- Refactorización: <!-- TODO: qué renombraste con Shift+F6, p. ej. getAge → age -->
- GitHub: existen las ramas `master` y `develop`. <!-- TODO: captura -->

## Vídeo

<!-- TODO: enlace (YouTube no listado o Google Drive), duración máxima 7 minutos. -->
[Vídeo explicativo](TODO)

## Uso de IA

<!-- TODO: describe con honestidad cómo usaste la IA. Ejemplo: -->
Usé un asistente de IA (Claude) para revisar la entrega frente a la rúbrica y para redactar este
README. El código y el flujo Git los he hecho yo y puedo explicarlos.
