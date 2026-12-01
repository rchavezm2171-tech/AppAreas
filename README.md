# AppAreas — Cálculo de Áreas de Figuras Geométricas (UNC)

**Universidad Nacional de Cajamarca (UNC)**  
**Facultad de Ingeniería de Sistemas**  
**Curso:** Programación Aplicada III — Semana 3  

## Integrantes
- **Roymer Herlin Chavez Mejia** (`feature/modelo-poo-mvp`)
- **Oner Abner Silva Coronel** (`feature/ui-validaciones-pruebas`)

## Arquitectura
- **Lenguaje:** Java (Android SDK API 34, minSdk 24)
- **Paradigma:** Programación Orientada a Objetos (POO) — Jerarquía `FiguraG` (`Cuadrado`, `Rectangulo`, `Triangulo`, `Circulo`) sobrescribiendo `CalcularArea()`.
- **Patrón de diseño:** MVP (`model`, `presenter`, `view`).
- **Configuración:** Única actividad `LAUNCHER` (`MainActivity`), `android:installLocation="auto"`, depuración/Logcat habilitada en `debug` y deshabilitada en `release`.

## Reglas de Negocio
| Figura | Condición | Fórmula | Ejemplo |
|---|---|---|---|
| Triángulo | `ancho > 0 && alto > 0` | `(ancho * alto) / 2.0` | `10.0 x 5.0 -> 25.0` |
| Cuadrado | `ancho == alto` (> 0) | `ancho * alto` | `10.0 x 10.0 -> 100.0` (si `!=`: `Área no existe`) |
| Rectángulo | `ancho > 0 && alto > 0` | `ancho * alto` | `10.0 x 5.0 -> 50.0` |
| Círculo | `ancho == alto` (> 0) | `π * (ancho / 2)^2` | `10.0 x 10.0 -> 78.54` (si `!=`: `Área no existe`) |
