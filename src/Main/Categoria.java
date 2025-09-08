package Main;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
	private String nombre;
    private List<Producto> productos;

    public Categoria(String nombre) {
        this.nombre = nombre;
        this.productos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void mostrarProductos() {
        System.out.println("Categoría: " + nombre);
        for (Producto p : productos) {
            p.mostrarProducto();
            System.out.println("--------------------");
        }
    }
}
