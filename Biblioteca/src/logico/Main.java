package logico;

import java.time.LocalDate;

public class Main {
    
    public static void main(String[] args) {
        
        // Obtener instancia única de Biblioteca (Patrón Singleton)
        Biblioteca biblioteca = Biblioteca.getInstance();
        
        System.out.println("=== SISTEMA DE GESTIÓN DE BIBLIOTECA ===\n");
        
        // ===== 1. CREAR Y AGREGAR PUBLICACIONES =====
        System.out.println("--- 1. Agregando Publicaciones ---");
        
        // Crear libros
        Libro libro1 = new Libro("Java Programming", "Tecnología", "Editorial Tech", "Juan Pérez", 450, 3);
        Libro libro2 = new Libro("Cien Años de Soledad", "Literatura", "Editorial Sudamericana", "Gabriel García Márquez", 350, 2);
        
        // Crear revistas
        Revista revista1 = new Revista("National Geographic", "Ciencia", 150, 1978, 5, 8.0f);
        Revista revista2 = new Revista("Scientific American", "Ciencia", 201, 2007, 3, 10.0f);
        
        // Crear artículos
        Articulo articulo1 = new Articulo("Inteligencia Artificial en 2024", "Tecnología", "IEEE", "Ana López", 25, 5.0f);
        Articulo articulo2 = new Articulo("Cambio Climático Global", "Ciencia", "Nature", "Carlos Mendez", 30, 6.0f);
        
        // Insertar publicaciones en la biblioteca
        biblioteca.insertarPublicacion(libro1);
        biblioteca.insertarPublicacion(libro2);
        biblioteca.insertarPublicacion(revista1);
        biblioteca.insertarPublicacion(revista2);
        biblioteca.insertarPublicacion(articulo1);
        biblioteca.insertarPublicacion(articulo2);
        
        System.out.println("✓ Se agregaron " + biblioteca.getMisPublicaciones().size() + " publicaciones");
        System.out.println();
        
        // ===== 2. CREAR CLIENTES =====
        System.out.println("--- 2. Registrando Clientes ---");
        
        Cliente cliente1 = new Cliente("001-1234567-8", "María González", "Calle Principal #123");
        Cliente cliente2 = new Cliente("001-8765432-1", "Pedro Martínez", "Avenida Central #456");
        Cliente cliente3 = new Cliente("001-1111111-1", "Laura Sánchez", "Calle Secundaria #789");
        
        biblioteca.getMisClientes().add(cliente1);
        biblioteca.getMisClientes().add(cliente2);
        biblioteca.getMisClientes().add(cliente3);
        
        System.out.println("✓ Se registraron " + biblioteca.getMisClientes().size() + " clientes");
        System.out.println();
        
        // ===== 3. BUSCAR TÍTULO POR ID =====
        System.out.println("--- 3. Buscando Título por ID ---");
        int idBuscar = libro1.getId();
        String titulo = biblioteca.buscarTituloPublicacionById(idBuscar);
        System.out.println("Título con ID " + idBuscar + ": " + titulo);
        System.out.println();
        
        // ===== 4. CONTAR PUBLICACIONES POR MATERIA =====
        System.out.println("--- 4. Contando Publicaciones por Materia ---");
        int cantTecnologia = biblioteca.contarPublicacionesByMateria("Tecnología");
        int cantCiencia = biblioteca.contarPublicacionesByMateria("Ciencia");
        System.out.println("Publicaciones de Tecnología: " + cantTecnologia);
        System.out.println("Publicaciones de Ciencia: " + cantCiencia);
        System.out.println();
        
        // ===== 5. CONTAR REVISTAS POR MATERIA =====
        System.out.println("--- 5. Contando Revistas por Materia ---");
        int cantRevistasCiencia = biblioteca.contarRevistasByMateria("Ciencia");
        System.out.println("Revistas de Ciencia: " + cantRevistasCiencia);
        System.out.println();
        
        // ===== 6. REALIZAR PRÉSTAMOS =====
        System.out.println("--- 6. Realizando Préstamos ---");
        
        float costo1 = biblioteca.realizarPrestamo(1, libro1.getId(), 7);
        System.out.println("Préstamo 1 - Cliente: María González | Libro: " + libro1.getTitulo());
        System.out.println("Costo por 7 días: $" + String.format("%.2f", costo1));
        
        float costo2 = biblioteca.realizarPrestamo(1, revista1.getId(), 5);
        System.out.println("\nPréstamo 2 - Cliente: María González | Revista: " + revista1.getTitulo());
        System.out.println("Costo por 5 días: $" + String.format("%.2f", costo2));
        
        float costo3 = biblioteca.realizarPrestamo(2, articulo1.getId(), 10);
        System.out.println("\nPréstamo 3 - Cliente: Pedro Martínez | Artículo: " + articulo1.getTitulo());
        System.out.println("Costo por 10 días: $" + String.format("%.2f", costo3));
        
        float costo4 = biblioteca.realizarPrestamo(2, libro2.getId(), 14);
        System.out.println("\nPréstamo 4 - Cliente: Pedro Martínez | Libro: " + libro2.getTitulo());
        System.out.println("Costo por 14 días: $" + String.format("%.2f", costo4));
        
        System.out.println("\n✓ Total de préstamos activos: " + biblioteca.getMisPrestamos().size());
        System.out.println();
        
        // ===== 7. VERIFICAR EJEMPLARES DISPONIBLES =====
        System.out.println("--- 7. Verificando Ejemplares Disponibles ---");
        int ejemplaresLibro1 = biblioteca.contarEjemplaresByLibroOArticulo(libro1);
        System.out.println("Ejemplares disponibles de '" + libro1.getTitulo() + "': " + ejemplaresLibro1);
        System.out.println();
        
        // ===== 8. MOSTRAR PRÉSTAMOS DE UN CLIENTE =====
        System.out.println("--- 8. Préstamos Activos de María González ---");
        cliente1.mostrarTitulosPrestamosByCliente(cliente1);
        System.out.println("Cantidad de préstamos activos: " + cliente1.getCantPrestamosActivos());
        System.out.println();
        
        // ===== 9. PRORROGAR UN PRÉSTAMO =====
        System.out.println("--- 9. Prorrogando Préstamo ---");
        if (cliente1.getMisPrestamos().size() > 0) {
            int idPrestamo = cliente1.getMisPrestamos().get(0).getIdPrestamo();
            boolean prorrogado = cliente1.prorrogarPrestamoByIdYDias(idPrestamo, 3);
            if (prorrogado) {
                System.out.println("✓ Préstamo ID " + idPrestamo + " prorrogado por 3 días");
                System.out.println("Nueva fecha de devolución: " + 
                                   cliente1.getMisPrestamos().get(0).getFechaDevolucion());
            }
        }
        System.out.println();
        
        // ===== 10. DEVOLVER UNA PUBLICACIÓN =====
        System.out.println("--- 10. Devolviendo Publicación ---");
        boolean devuelto = cliente1.devolverPublicacionByIdYDias(libro1.getId(), 7);
        if (devuelto) {
            System.out.println("✓ Libro '" + libro1.getTitulo() + "' devuelto exitosamente");
            System.out.println("Préstamos activos de María: " + cliente1.getCantPrestamosActivos());
            System.out.println("Ejemplares disponibles ahora: " + 
                               biblioteca.contarEjemplaresByLibroOArticulo(libro1));
        }
        System.out.println();
        
        // ===== 11. DEVOLVER CON RETRASO =====
        System.out.println("--- 11. Simulando Devolución con Retraso ---");
        boolean devueltoTarde = cliente2.devolverPublicacionByIdYDias(libro2.getId(), 20);
        if (devueltoTarde) {
            System.out.println("✓ Libro devuelto con 6 días de retraso");
            System.out.println("(Se aplicó recargo del 50% por día de retraso)");
        }
        System.out.println();
        
        // ===== 12. CONTAR TIPOS DE PUBLICACIONES PRESTADAS =====
        System.out.println("--- 12. Tipos de Publicaciones Prestadas por Cliente ---");
        biblioteca.cantTipoPublicacionPrestCliente(cliente1);
        System.out.println();
        
        // ===== 13. INTENTAR PRÉSTAMO EXCEDIENDO LÍMITE =====
        System.out.println("--- 13. Probando Límite de Préstamos ---");
        // Realizar 4 préstamos más para el cliente 3
        biblioteca.realizarPrestamo(3, revista2.getId(), 5);
        biblioteca.realizarPrestamo(3, articulo2.getId(), 5);
        System.out.println("Cliente Laura tiene " + cliente3.getCantPrestamosActivos() + " préstamos activos");
        
        // Intentar un sexto préstamo (debería fallar)
        float costoFallido = biblioteca.realizarPrestamo(3, libro1.getId(), 5);
        if (costoFallido == 0) {
            System.out.println("✗ No se pudo realizar el préstamo (límite de 5 préstamos alcanzado o sin ejemplares)");
        }
        System.out.println();
        
        // ===== RESUMEN FINAL =====
        System.out.println("=== RESUMEN FINAL ===");
        System.out.println("Total de publicaciones: " + biblioteca.getMisPublicaciones().size());
        System.out.println("Total de clientes: " + biblioteca.getMisClientes().size());
        System.out.println("Total de préstamos realizados: " + Biblioteca.genPrestamoId);
        System.out.println("Préstamos activos: " + biblioteca.getMisPrestamos().size());
        System.out.println("Tipo de publicación más prorrogada: " + biblioteca.publiMasProrrogada());
        System.out.println("Tipo de publicación más morosa: " + biblioteca.publiMasMorosa());
        System.out.println("\n¡Sistema de biblioteca funcionando correctamente!");
    }
}