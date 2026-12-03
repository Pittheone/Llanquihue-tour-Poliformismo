
# Llanquihue Tour – Servicios Turísticos

**Autor:** Pedro Ascui

## Descripción
Sistema en Java para la agencia de turismo Llanquihue Tour que modela sus
servicios turísticos usando **herencia**. Una clase base
(`ServicioTuristico`) define los datos comunes (nombre y duración del
viaje) y tres clases hijas la extienden, agregando cada una su propio
atributo. El programa crea varios servicios y los muestra por consola.

## Paquetes utilizados y clases implementadas
| Paquete | Clase | Rol |
|---|---|---|
| `ui` | `Main` | Clase principal: crea el gestor y muestra los servicios |
| `data` | `GestorServicios` | Crea los objetos de prueba y los imprime por consola |
| `model` | `ServicioTuristico` | Clase base: nombre y duración del viaje (en horas) |
| `model` | `RutaGastronomica` | Hereda de `ServicioTuristico`; agrega el número de paradas |
| `model` | `PaseoChoris` | Hereda de `ServicioTuristico`; agrega el tipo de lancha |
| `model` | `ExcursionCultural` | Hereda de `ServicioTuristico`; agrega el lugar histórico |

## Herencia
```
ServicioTuristico (nombre, duracionViaje)
├── RutaGastronomica  (numeroParadas)
├── PaseoChoris       (tipoLancha)
└── ExcursionCultural (lugarHistorico)
```
Las clases hijas usan `super(...)` en su constructor para reutilizar los
atributos de la clase base, y sobrescriben `toString()` para mostrar
todos sus datos.

## Estructura del proyecto
```
src/
├── ui/
│   └── Main.java
├── data/
│   └── GestorServicios.java
└── model/
    ├── ServicioTuristico.java
    ├── RutaGastronomica.java
    ├── PaseoChoris.java
    └── ExcursionCultural.java
```

## Cómo ejecutar el programa
1. Clonar o descargar el repositorio.
2. Abrir el proyecto en NetBeans (File → Open Project).
3. Ejecutar la clase `Main` del paquete `ui`
   (clic derecho → Run File).
4. En consola se muestran las rutas gastronómicas, los paseos Choris y
   las excursiones culturales, con su nombre, duración y datos propios.

