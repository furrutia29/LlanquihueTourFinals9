# Prototipo Llanquihue Tour

## Descripción del Proyecto
Este proyecto es un prototipo inicial de software desarrollado en Java para la agencia de turismo "Llanquihue Tour". Su objetivo es digitalizar la gestión de entidades mediante Programación Orientada a Objetos (POO), permitiendo administrar reservas, clientes, guías y tours de manera estructurada y escalable.

## Estructura del Sistema
El proyecto está dividido en paquetes funcionales:
* **app**: Contiene la clase `Main` para la ejecución del sistema.
* **model**: Contiene las clases del negocio (Persona, Cliente, Guia, Tour, Rut).
* **utils**: Incluye interfaces transversales (`Registrable`) y manejo de excepciones.
* **data**: Encargado de la persistencia y lectura de archivos `.txt`.

## Instrucciones de Ejecución
1. Clonar este repositorio en tu máquina local.
2. Abrir el proyecto utilizando IntelliJ IDEA.
3. Asegurarse de que el archivo `datos_tours.txt` se encuentre en el directorio raíz del proyecto.
4. Ejecutar la clase `Main.java` ubicada en el paquete `app`.