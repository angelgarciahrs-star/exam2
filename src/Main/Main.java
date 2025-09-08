package Main;

public class Main {
	public static void main(String[] args) {
        
        Producto libro1 = new ProductoLibro("EL PSICOANALISTA", 150.0, "LIB01", "John Katzenbach");
        Producto libro2 = new ProductoLibro("FLORES EN EL ATICO", 250.0, "LIB02", "V.C. Andrews.");
        Producto revista1 = new ProductoRevista("CORRE NIKI CORRE", 80.0, "LIB03", "Martín Blasco");

       
        Categoria categoriaLibros = new Categoria("Libros");
        Categoria categoriaRevistas = new Categoria("Revistas");

        
        categoriaLibros.agregarProducto(libro1);
        categoriaLibros.agregarProducto(libro2);
        categoriaRevistas.agregarProducto(revista1);

       
        Libreria libreria = new Libreria("Librería Central");

       
        libreria.agregarCategoria(categoriaLibros);
        libreria.agregarCategoria(categoriaRevistas);

      
        libreria.mostrarInventario();
    }
}
