import socket
import json
import sys

# Configuración
HOST = '127.0.0.1'
PORT = 5000

def main():
    print("--- Cliente Python para Pepito Junior ---")
    try:
        emps = input("Ingrese número de empleados: ")
        meses = input("Ingrese número de meses: ")
        
        # Validar entrada básica
        if not emps.isdigit() or not meses.isdigit():
            print("Error: Por favor ingrese números enteros.")
            return

        # 1. Crear Socket
        with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as s:
            s.connect((HOST, PORT))
            
            # 2. Enviar datos (formato "X,Y")
            mensaje = f"{emps},{meses}\n"
            s.sendall(mensaje.encode('utf-8'))
            print(f"\n[Enviado] {mensaje.strip()}")

            # 3. Recibir respuesta
            data = s.recv(4096) # Buffer grande por si la matriz es grande
            respuesta_texto = data.decode('utf-8')
            
            # 4. Procesar (Parsear) respuesta
            # El servidor envía un string con formato JSON, aunque Arrays.toString de Java usa llaves {} y corchetes [] 
            # pero el formato de Arrays.toString ([1.0, 2.0]) es compatible con JSON arrays.
            
            try:
                # Reemplazamos posibles comas decimales si el servidor estuviera en locale ES
                # (aunque en el server forzamos punto con replace, Arrays.toString usa locale default a veces)
                # Para seguridad, parseamos como JSON directo
                datos = json.loads(respuesta_texto)
                
                if datos.get("status") == "ok":
                    print("\n--- Resultados del Servidor Java ---")
                    print(f"Total Global Pagado: {datos['total_global']}")
                    
                    print("\nDetalle por Empleado:")
                    lista_emps = datos['por_empleado'] # Viene como lista
                    for i, total in enumerate(lista_emps):
                        print(f"  Empleado {i+1}: {total:.2f}")

                    print("\nPromedio por Mes:")
                    lista_meses = datos['promedio_mes']
                    for j, prom in enumerate(lista_meses):
                        print(f"  Mes {j+1}: {prom:.2f}")
                else:
                    print("Error del servidor:", datos.get("mensaje"))

            except json.JSONDecodeError as e:
                print("Error al interpretar respuesta del servidor:", e)
                print("Respuesta cruda:", respuesta_texto)

    except ConnectionRefusedError:
        print(f"ERROR: No se pudo conectar a {HOST}:{PORT}.")
        print("Asegúrate de estar ejecutando 'Server.SocketServer' en Java.")
    except Exception as e:
        print(f"Error inesperado: {e}")

if __name__ == "__main__":
    main()
