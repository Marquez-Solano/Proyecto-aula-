import java.util.Locale;
import java.util.Scanner;

public class VintShop {
    static Scanner sc = new Scanner(System.in);

    static final int MAX_PRODUCTOS = 100;

    static String[][] usuarios = new String[10][3];
    static int totalUsuarios = 0;

    static String[] categorias = {"Ropa", "Juguetes", "Accesorios", "Decoración y hogar", "Otros coleccionables"};

    static String[][] productos = new String[MAX_PRODUCTOS][4];
    static double[] precios = new double[MAX_PRODUCTOS];
    static int[] stocks = new int[MAX_PRODUCTOS];
    static int totalProductos = 0;

    static int usuarioActual = -1;

    public static void main(String[] args) {
        sc.useLocale(Locale.US);
        cargarDatosDemo();

        int opcion;
        do {
            System.out.println("\n========== VINTSHOP ==========");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Iniciar sesión");
            System.out.println("0. Salir");
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    registrarUsuario();
                    break;
                case 2:
                    if (iniciarSesion()) {
                        menuPrincipal();
                    }
                    break;
                case 0:
                    System.out.println("¡Gracias por visitar VintShop!");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    static void menuPrincipal() {
        int opcion;
        do {
            System.out.println("\n===== MENÚ PRINCIPAL - " + usuarios[usuarioActual][0] + " =====");
            System.out.println("1. Gestión de Usuarios (mi cuenta)");
            System.out.println("2. Catálogo y Categorización");
            System.out.println("3. Buscador Avanzado");
            System.out.println("4. Publicación de Productos");
            System.out.println("5. Panel del Vendedor");
            System.out.println("0. Cerrar sesión");
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    miCuenta();
                    break;
                case 2:
                    explorarCatalogo();
                    break;
                case 3:
                    buscadorAvanzado();
                    break;
                case 4:
                    publicarArticulo();
                    break;
                case 5:
                    panelVendedor();
                    break;
                case 0:
                    usuarioActual = -1;
                    System.out.println("Sesión cerrada.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    static void registrarUsuario() {
        System.out.println("\n--- MÓDULO 1: CREAR CUENTA ---");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        if (nombre.equals("")) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.print("Email: ");
        String email = sc.nextLine().trim().toLowerCase();
        if (!emailValido(email)) {
            System.out.println("Email inválido. Debe tener el símbolo @ (ej. nombre@correo.com).");
            return;
        }
        if (buscarUsuario(email) != -1) {
            System.out.println("Ya existe una cuenta con ese email.");
            return;
        }

        System.out.print("Contraseña (mínimo 4 caracteres): ");
        String clave = sc.nextLine();
        if (clave.length() < 4) {
            System.out.println("La contraseña es muy corta.");
            return;
        }

        if (totalUsuarios == usuarios.length) {
            agrandarUsuarios();
        }

        usuarios[totalUsuarios][0] = nombre;
        usuarios[totalUsuarios][1] = email;
        usuarios[totalUsuarios][2] = clave;
        totalUsuarios++;
        System.out.println("¡Cuenta creada! Ya puedes iniciar sesión.");
    }

    static void agrandarUsuarios() {
        String[][] nuevo = new String[usuarios.length * 2][3];
        for (int i = 0; i < totalUsuarios; i++) {
            for (int j = 0; j < 3; j++) {
                nuevo[i][j] = usuarios[i][j];
            }
        }
        usuarios = nuevo;
    }

    static boolean emailValido(String email) {
        int posArroba = email.indexOf('@');

        if (email.contains(" ")) {
            return false;
        }
        if (posArroba <= 0) {
            return false;
        }
        if (posArroba != email.lastIndexOf('@')) {
            return false;
        }
        if (posArroba == email.length() - 1) {
            return false;
        }
        return true;
    }

    static int buscarUsuario(String email) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (usuarios[i][1].equals(email)) {
                return i;
            }
        }
        return -1;
    }

    static boolean iniciarSesion() {
        System.out.println("\n--- MÓDULO 1: INICIAR SESIÓN ---");

        if (totalUsuarios == 0) {
            System.out.println("Todavía no hay cuentas. Crea una primero.");
            return false;
        }

        int intentos = 0;
        while (intentos < 3) {
            System.out.print("Email: ");
            String email = sc.nextLine().trim().toLowerCase();
            System.out.print("Contraseña: ");
            String clave = sc.nextLine();

            int pos = buscarUsuario(email);
            if (pos != -1 && usuarios[pos][2].equals(clave)) {
                usuarioActual = pos;
                System.out.println("¡Bienvenido/a, " + usuarios[pos][0] + "!");
                return true;
            }

            intentos++;
            System.out.println("Email o contraseña incorrectos. Intentos restantes: " + (3 - intentos));
        }
        System.out.println("Demasiados intentos fallidos.");
        return false;
    }

    static void miCuenta() {
        System.out.println("\n--- MÓDULO 1: MI CUENTA ---");
        System.out.println("Nombre: " + usuarios[usuarioActual][0]);
        System.out.println("Email:  " + usuarios[usuarioActual][1]);
        System.out.println("\n1. Cambiar contraseña");
        System.out.println("0. Volver");
        int opcion = leerEntero("Elige una opción: ");

        if (opcion == 1) {
            System.out.print("Contraseña actual: ");
            String actual = sc.nextLine();
            if (!actual.equals(usuarios[usuarioActual][2])) {
                System.out.println("Contraseña incorrecta.");
                return;
            }
            System.out.print("Nueva contraseña (mínimo 4 caracteres): ");
            String nueva = sc.nextLine();
            if (nueva.length() < 4) {
                System.out.println("La contraseña es muy corta.");
                return;
            }
            usuarios[usuarioActual][2] = nueva;
            System.out.println("Contraseña actualizada.");
        }
    }

    static void explorarCatalogo() {
        System.out.println("\n--- MÓDULO 2: EXPLORACIÓN DEL CATÁLOGO ---");

        if (totalProductos == 0) {
            System.out.println("El catálogo está vacío.");
            return;
        }

        for (int c = 0; c < categorias.length; c++) {
            System.out.println("\n[" + categorias[c].toUpperCase() + "]");
            boolean hay = false;
            for (int i = 0; i < totalProductos; i++) {
                if (productos[i][1].equals(categorias[c])) {
                    mostrarProducto(i);
                    hay = true;
                }
            }
            if (!hay) {
                System.out.println("  (sin artículos)");
            }
        }
    }

    static void mostrarProducto(int i) {
        String estado;
        if (stocks[i] > 0) {
            estado = "Stock: " + stocks[i];
        } else {
            estado = "AGOTADO";
        }
        System.out.printf("  #%d | %s | Talla %s | $%.2f | %s | Vendedor: %s%n",
                i + 1, productos[i][0], productos[i][2], precios[i], estado, productos[i][3]);
    }

    static int elegirCategoria() {
        for (int i = 0; i < categorias.length; i++) {
            System.out.println((i + 1) + ". " + categorias[i]);
        }
        int op = leerEntero("Elige la categoría: ");
        if (op < 1 || op > categorias.length) {
            System.out.println("Categoría inválida.");
            return -1;
        }
        return op - 1;
    }

    static void buscadorAvanzado() {
        int opcion;
        do {
            System.out.println("\n--- MÓDULO 3: BUSCADOR AVANZADO ---");
            System.out.println("1. Filtrar por categoría");
            System.out.println("2. Filtrar por rango de precio");
            System.out.println("3. Buscar por palabra clave");
            System.out.println("0. Volver");
            opcion = leerEntero("Elige una opción: ");

            int encontrados = 0;

            switch (opcion) {
                case 1:
                    int cat = elegirCategoria();
                    if (cat != -1) {
                        for (int i = 0; i < totalProductos; i++) {
                            if (productos[i][1].equals(categorias[cat])) {
                                mostrarProducto(i);
                                encontrados++;
                            }
                        }
                        resumenBusqueda(encontrados);
                    }
                    break;

                case 2:
                    double min = leerDecimal("Precio mínimo: $");
                    double max = leerDecimal("Precio máximo: $");
                    if (min > max) {
                        System.out.println("El mínimo no puede ser mayor que el máximo.");
                    } else {
                        for (int i = 0; i < totalProductos; i++) {
                            if (precios[i] >= min && precios[i] <= max) {
                                mostrarProducto(i);
                                encontrados++;
                            }
                        }
                        resumenBusqueda(encontrados);
                    }
                    break;

                case 3:
                    System.out.print("Palabra clave: ");
                    String palabra = sc.nextLine().trim().toLowerCase();
                    if (palabra.equals("")) {
                        System.out.println("Escribe algo para buscar.");
                    } else {
                        for (int i = 0; i < totalProductos; i++) {
                            if (productos[i][0].toLowerCase().contains(palabra)) {
                                mostrarProducto(i);
                                encontrados++;
                            }
                        }
                        resumenBusqueda(encontrados);
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    static void resumenBusqueda(int encontrados) {
        if (encontrados == 0) {
            System.out.println("No se encontraron artículos.");
        } else {
            System.out.println("Artículos encontrados: " + encontrados);
        }
    }

    static void publicarArticulo() {
        System.out.println("\n--- MÓDULO 4: PUBLICACIÓN DE UN ARTÍCULO ---");

        if (totalProductos == MAX_PRODUCTOS) {
            System.out.println("El catálogo está lleno.");
            return;
        }

        System.out.print("Nombre del artículo: ");
        String nombre = sc.nextLine().trim();
        if (nombre.equals("")) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.println("Categoría:");
        int cat = elegirCategoria();
        if (cat == -1) {
            return;
        }

        System.out.print("Talla (S, M, L, 38... o Enter si no aplica): ");
        String talla = sc.nextLine().trim();
        if (talla.equals("")) {
            talla = "Única";
        }

        double precio = leerDecimal("Precio: $");
        if (precio <= 0) {
            System.out.println("El precio debe ser mayor que 0.");
            return;
        }

        int cantidad = leerEntero("Cantidad disponible: ");
        if (cantidad < 1) {
            System.out.println("La cantidad debe ser al menos 1.");
            return;
        }

        agregarProducto(nombre, cat, talla, usuarios[usuarioActual][1], precio, cantidad);
        System.out.println("¡Artículo publicado! Su ID es #" + totalProductos);
    }

    static void agregarProducto(String nombre, int cat, String talla, String vendedor, double precio, int stock) {
        productos[totalProductos][0] = nombre;
        productos[totalProductos][1] = categorias[cat];
        productos[totalProductos][2] = talla;
        productos[totalProductos][3] = vendedor;
        precios[totalProductos] = precio;
        stocks[totalProductos] = stock;
        totalProductos++;
    }

    static void panelVendedor() {
        int opcion;
        int pos;
        do {
            System.out.println("\n--- MÓDULO 5: PANEL DEL VENDEDOR (GESTIÓN DE INVENTARIO) ---");
            System.out.println("1. Ver mis artículos");
            System.out.println("2. Agregar stock");
            System.out.println("3. Registrar una venta (descontar stock)");
            System.out.println("4. Cambiar precio");
            System.out.println("5. Eliminar artículo");
            System.out.println("0. Volver");
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    mostrarMisArticulos();
                    break;

                case 2:
                    pos = elegirMiArticulo();
                    if (pos != -1) {
                        int extra = leerEntero("Unidades a agregar: ");
                        if (extra > 0) {
                            stocks[pos] = stocks[pos] + extra;
                            System.out.println("Stock actualizado: " + stocks[pos]);
                        } else {
                            System.out.println("Cantidad inválida.");
                        }
                    }
                    break;

                case 3:
                    pos = elegirMiArticulo();
                    if (pos != -1) {
                        int vendidas = leerEntero("Unidades vendidas: ");
                        if (vendidas < 1) {
                            System.out.println("Cantidad inválida.");
                        } else if (vendidas > stocks[pos]) {
                            System.out.println("No tienes tantas unidades. Stock actual: " + stocks[pos]);
                        } else {
                            stocks[pos] = stocks[pos] - vendidas;
                            System.out.println("Venta registrada. Stock restante: " + stocks[pos]);
                        }
                    }
                    break;

                case 4:
                    pos = elegirMiArticulo();
                    if (pos != -1) {
                        double nuevoPrecio = leerDecimal("Nuevo precio: $");
                        if (nuevoPrecio > 0) {
                            precios[pos] = nuevoPrecio;
                            System.out.println("Precio actualizado.");
                        } else {
                            System.out.println("El precio debe ser mayor que 0.");
                        }
                    }
                    break;

                case 5:
                    pos = elegirMiArticulo();
                    if (pos != -1) {
                        System.out.print("¿Seguro que quieres eliminar \"" + productos[pos][0] + "\"? (s/n): ");
                        String respuesta = sc.nextLine().trim();
                        if (respuesta.equalsIgnoreCase("s")) {
                            eliminarProducto(pos);
                            System.out.println("Artículo eliminado.");
                        } else {
                            System.out.println("Eliminación cancelada.");
                        }
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    static int mostrarMisArticulos() {
        int cantidad = 0;
        for (int i = 0; i < totalProductos; i++) {
            if (productos[i][3].equals(usuarios[usuarioActual][1])) {
                mostrarProducto(i);
                cantidad++;
            }
        }
        if (cantidad == 0) {
            System.out.println("No tienes artículos publicados.");
        }
        return cantidad;
    }

    static int elegirMiArticulo() {
        if (mostrarMisArticulos() == 0) {
            return -1;
        }
        int id = leerEntero("ID del artículo: ");
        int pos = id - 1;
        if (pos < 0 || pos >= totalProductos || !productos[pos][3].equals(usuarios[usuarioActual][1])) {
            System.out.println("ID inválido o ese artículo no es tuyo.");
            return -1;
        }
        return pos;
    }

    static void eliminarProducto(int pos) {
        for (int i = pos; i < totalProductos - 1; i++) {
            for (int j = 0; j < 4; j++) {
                productos[i][j] = productos[i + 1][j];
            }
            precios[i] = precios[i + 1];
            stocks[i] = stocks[i + 1];
        }
        totalProductos--;
    }

    static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Valor inválido. " + mensaje);
        }
        int numero = sc.nextInt();
        sc.nextLine();
        return numero;
    }

    static double leerDecimal(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print("Valor inválido. " + mensaje);
        }
        double numero = sc.nextDouble();
        sc.nextLine();
        return numero;
    }

    static void cargarDatosDemo() {
        agregarProducto("Camisa de mezclilla 90s", 0, "M", "tienda@vintshop.com", 350.00, 3);
        agregarProducto("Jeans de tiro alto", 0, "28", "tienda@vintshop.com", 520.50, 2);
        agregarProducto("Figura de acción retro", 1, "Única", "tienda@vintshop.com", 280.00, 2);
        agregarProducto("Lentes de sol estilo 80s", 2, "Única", "tienda@vintshop.com", 150.00, 6);
        agregarProducto("Lámpara de lava vintage", 3, "Única", "tienda@vintshop.com", 650.00, 1);
        agregarProducto("Cartas coleccionables de los 90", 4, "Única", "tienda@vintshop.com", 400.00, 5);
    }
}
