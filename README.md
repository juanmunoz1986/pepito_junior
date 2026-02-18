# Pepito Junior (Versión Sockets)

Este es un sub-proyecto independiente que implementa el cálculo de salarios usando Sockets TCP en lugar de RMI.
Permite la conexión desde un cliente Python.

## Estructura
- `src/Logica`: Contiene la lógica de negocio pura (Java).
- `src/Server`: Contiene el servidor de Sockets (Java).
- `Client`: Contiene el cliente (Python).

## Instrucciones de Ejecución

### 1. Compilar y Ejecutar el Servidor Java
Abre una terminal en esta carpeta (`pepito_junior`) y ejecuta:

**En Windows:**
```cmd
mkdir bin
javac -d bin src/Logica/*.java src/Server/*.java
java -cp bin Server.SocketServer
```

### 2. Ejecutar el Cliente Python
Abre **otra** terminal en esta carpeta y ejecuta:

```cmd
python Client/cliente.py
```
