package bot;

public class LogicaBot {

    private final ClienteApi api = new ClienteApi();

    String[] nombres = new String[30];
    double[] precios = new double[30];
    int[] existencias = new int[30];

    int totalProductos = 0;
    int paso = 0;

    String nombreNuevo = "";
    double precioNuevo = 0;
    int posicionVenta = 0;

    public String responder(String mensaje) {

        if (mensaje.equalsIgnoreCase("hola") || mensaje.equalsIgnoreCase("menu")) {
            paso = 1;
            return mostrarMenu();
        }

        if (mensaje.equalsIgnoreCase("cancelar")) {
            if (paso == 0) {
                return "Escribe 'hola' para empezar.";
            }
            paso = 1;
            return "Cancelado.\n\n" + mostrarMenu();
        }

        if (paso == 0) {
            return "Escribe 'hola' o 'menu' para iniciar.";
        }

        if (paso == 1) {
            int opc = Integer.parseInt(mensaje);

            switch (opc) {
                case 1:
                    if (totalProductos >= 30) {
                        return "Inventario lleno, ya no caben más.\n\n" + mostrarMenu();
                    }
                    paso = 2;
                    return "Escribe el nombre del producto:";

                case 2:
                    return verInventario() + "\n\n" + mostrarMenu();

                case 3:
                    paso = 5;
                    return "Escribe el nombre del producto que buscas:";

                case 4:
                    paso = 6;
                    return "Escribe el nombre del producto a vender:";

                case 5:
                    return verReporte() + "\n\n" + mostrarMenu();

                case 6:
                    paso = 0;
                    return "Adióssssss,escribe 'hola' si me vuelves a necesitar.";

                default:
                    return "Opción incorrecta,elige del 1 al 6.\n\n" + mostrarMenu();
            }
        }

        if (paso == 2) {
            nombreNuevo = mensaje;
            paso = 3;
            return "Escribe el precio de " + nombreNuevo + ":";
        }

        if (paso == 3) {
            double precioIngresado = Double.parseDouble(mensaje);
            if (precioIngresado <= 0) {
                return "El precio debe ser mayor a 0,escríbelo de nuevo:";
            }
            precioNuevo = precioIngresado;
            paso = 4;
            return "Escribe cuántas piezas hay en existencia:";
        }

        if (paso == 4) {
            int existenciaIngresada = Integer.parseInt(mensaje);
            if (existenciaIngresada < 0) {
                return "La existencia no puede ser negativa,ingresa una positiva:";
            }
            nombres[totalProductos] = nombreNuevo;
            precios[totalProductos] = precioNuevo;
            existencias[totalProductos] = existenciaIngresada;
            totalProductos = totalProductos + 1;

            paso = 1;
            return "Producto guardado\n\n" + mostrarMenu();
        }

        if (paso == 5) {
            paso = 1;
            return buscar(mensaje) + "\n\n" + mostrarMenu();
        }

        if (paso == 6) {
            for (int i = 0; i < totalProductos; i++) {
                if (nombres[i].equalsIgnoreCase(mensaje)) {
                    posicionVenta = i;
                    paso = 7;
                    return "Hay " + existencias[i] + " piezas. ¿Cuántas vas a vender?";
                }
            }
            paso = 1;
            return "Ese producto no está registrado.\n\n" + mostrarMenu();
        }

        if (paso == 7) {
            int cantidadVender = Integer.parseInt(mensaje);
            if (cantidadVender > existencias[posicionVenta]) {
                paso = 1;
                return "No alcanza,solo quedan " + existencias[posicionVenta] + " piezas.\n\n" + mostrarMenu();
            } else {
                existencias[posicionVenta] = existencias[posicionVenta] - cantidadVender;
                paso = 1;
                return "Venta hecha quedan " + existencias[posicionVenta] + " piezas.\n\n" + mostrarMenu();
            }
        }

        return "";
    }

    public String mostrarMenu() {
        return "MENÚ:\n" +
                "1. Agregar producto\n" +
                "2. Mostrar inventario\n" +
                "3. Buscar producto\n" +
                "4. Vender\n" +
                "5. Reporte\n" +
                "6. Salir";
    }

    public String verInventario() {
        if (totalProductos == 0) {
            return "El inventario está vacío.";
        }
        String texto = "INVENTARIO:\n";
        for (int i = 0; i < totalProductos; i++) {
            texto = texto + (i + 1) + ". " + nombres[i] + " - $" + precios[i] + " - Existencia: " + existencias[i] + "\n";
        }
        return texto;
    }

    public String buscar(String nombreBuscado) {
        for (int i = 0; i < totalProductos; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
                return "Encontrado: " + nombres[i] + " Precio: $" + precios[i] + "Existencia: " + existencias[i];
            }
        }
        return "Ese producto no está registrado.";
    }

    public String verReporte() {
        if (totalProductos == 0) {
            return "Inventario vacío total: $0";
        }
        double total = 0;
        double mayor = precios[0];
        String masCaro = nombres[0];

        for (int i = 0; i < totalProductos; i++) {
            total = total + (precios[i] * existencias[i]);
            if (precios[i] > mayor) {
                mayor = precios[i];
                masCaro = nombres[i];
            }
        }
        return "Valor total del inventario: $" + total + "\n" +
                "Producto más caro: " + masCaro + " ($" + mayor + ")";
    }
}