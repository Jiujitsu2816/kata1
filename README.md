# Kata 1 – Familiarización con IntelliJ IDEA y flujo básico de Git

**Rama final evaluable:** `master` · **Rama de trabajo:** `develop`

## Objetivo

Crear varias veces el mismo microproyecto Java en IntelliJ IDEA para automatizar el uso del entorno
(crear, ejecutar, navegar, depurar y refactorizar) y el flujo básico de Git/GitHub
(`develop` → commits → integración en `master` → push).

El microproyecto modela una persona y calcula su edad a partir de la fecha de nacimiento.

## Requisitos

| Herramienta | Versión |
|---|---|
| JDK | **25 o superior** (`maven.compiler.release` = 25) |
| Maven | 3.9 o superior (o el Maven integrado de IntelliJ) |
| Dependencias | Ninguna en ejecución; JUnit 5 para las pruebas |

> Nota de entorno: el proyecto venía configurado con openjdk-27; lo cambié a JDK 25 en
> File → Project Structure → Project SDK y lo fijé en el `pom.xml`.

## Compilar y ejecutar

Desde IntelliJ: abrir la carpeta del repositorio (detecta el `pom.xml`), abrir `Main` y pulsar
**Run** (*Ctrl+Shift+F10*).

Desde la terminal:

```bash
mvn compile exec:java
```

Salida (la edad depende del día en que se ejecute):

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

src/test/java/software/ulpgc/katas/
└── PersonTest.java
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
3. En cada repetición, commits de **creación**, **implementación** y **limpieza/documentación**.
4. Integración en `master` con `git merge --no-ff develop` y `git push`; el commit de merge deja
   visible la integración.

| Repetición | Rama / etiqueta | Commits | Variación |
|---|---|---|---|
| 1 | `trie1`, etiqueta `rep1` | creation, implement | Versión inicial: `getAge()` con `LocalDate.now()` |
| 2 | `trie2`, etiqueta `rep2` | creation, implement, corrección de sintaxis | Igual que la 1; tenía `public class Main { ]` y no compilaba, corregido en un commit posterior |
| 3 | `develop` → `master`, etiqueta `rep3` | Creacion, Implementacion, estructura Maven, validación, tests, README | Estructura Maven, validación en el constructor, `ageAt`/`age` y tests |

## Comprobación desde una copia limpia

```bash
git clone https://github.com/Jiujitsu2816/kata1.git kata1-limpia
```

```bash
cd kata1-limpia && mvn test && mvn compile exec:java
```

```text
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0 -- in software.ulpgc.katas.PersonTest
[INFO] BUILD SUCCESS
Nombre: Carlos
Nacimiento: 2005-04-15
Edad: 21
```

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
| Run Anything | Ctrl Ctrl | Lanzar `mvn test` sin tener Maven en el PATH |

## Verificación

- Pruebas automatizadas (`mvn test`, `PersonTest`): `ageAt` da 19 el 14-04-2025 (día antes del
  cumpleaños) y 20 el 15-04-2025; el constructor rechaza un nombre vacío, una fecha nula y una fecha futura.
- Depurador: breakpoint en el constructor de `Person` (se ven `name` y `birthday`) y en `ageAt`
  (se ve el `Period` calculado).



- Refactorización: `getAge()` renombrado a `age()` con Shift+F6; IntelliJ actualizó también la
  llamada en `Main`.
- GitHub: existen las ramas `master`, `develop`, `trie1` y `trie2`, y las etiquetas `rep1`–`rep3`.



## Vídeo

[Vídeo explicativo](https://youtu.be/xyB_rYhmj) (máximo 7 minutos)

## Uso de IA

Usé Claude para revisar la kata frente a la rúbrica. Me señaló que `trie2` no compilaba, que
`getAge()` no se podía probar con un resultado fijo, que faltaba validar los datos y que no había
tests, y me propuso el código y este README. 