package Main;

public class Libreria {
	  private String nombre;
	    private InventarioGenerico inventario;

	    public Libreria(String nombre) {
	        this.nombre = nombre;
	        this.inventario = new InventarioGenerico();
	    }

	    public void agregarCategoria(Categoria categoria) {
	        inventario.agregarCategoria(categoria);
	    }

	    public void mostrarInventario() {
	        System.out.println("Inventario de la librería: " + nombre);
	        inventario.mostrarInventario();
	    }
}
