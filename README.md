# Practica: Mezcla Directa (Straight Merge)

## Descripcion
Proyecto Java que intercala dos archivos de texto (`f1.txt` y `f2.txt`) que contienen corridas ordenadas de hasta `L` numeros. El resultado se escribe en `f3.txt`.

## Estructura del proyecto
```text
Actividad1_MezclaDirecta/
├── src/
│   └── mezcla/
│       └── MezclaDirectaPractica.java
├── f1.txt
├── f2.txt
├── f3.txt        (se genera al ejecutar)
└── README.md
```

## Requisitos
- JDK instalado (Java 8 o superior).
- Un IDE como IntelliJ IDEA, Eclipse o NetBeans, o una terminal con `javac` y `java`.

## Como clonar el repositorio
1. Copia la URL del repositorio de GitHub.
2. Abre una terminal en la carpeta donde guardaras el proyecto.
3. Ejecuta:
   `git clone URL_DEL_REPOSITORIO`
4. Entra a la carpeta:
   `cd Actividad1_MezclaDirecta`

## Como configurar y ejecutar en IntelliJ IDEA
1. Abre IntelliJ IDEA.
2. Selecciona **File > Open** y abre la carpeta del proyecto.
3. Verifica que el JDK este configurado en **File > Project Structure > Project SDK**.
4. Comprueba que `MezclaDirectaPractica.java` se encuentre dentro de `src/mezcla`.
5. Verifica que `f1.txt` y `f2.txt` esten en la carpeta raiz del proyecto.
6. Abre `MezclaDirectaPractica.java` y ejecuta el metodo `main` con **Run**.
7. El programa generara `f3.txt` en la carpeta raiz.

## Datos de prueba
`f1.txt`:
```text
12
45
7
30
55
80
```

`f2.txt`:
```text
18
50
9
35
60
90
```

El programa utiliza `L = 2`, por lo que intercala bloques ordenados de dos elementos.

## Salida exacta en consola
```text
Bloque intercalado con exito!
Archivo generado: f3.txt
```

## Contenido generado en f3.txt
```text
12
18
45
50
7
9
30
35
55
60
80
90
```

## Nota sobre el algoritmo
Cada archivo de entrada contiene corridas ordenadas de longitud `L`. En cada pasada, el programa compara los elementos disponibles de ambas corridas, escribe el menor y avanza el archivo correspondiente. Cuando una corrida se termina, copia los elementos restantes de la otra corrida hasta completar el bloque. Los contadores se reinician para procesar el siguiente par de corridas.
