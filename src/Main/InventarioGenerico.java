package Main;

import java.util.ArrayList;
import java.util.List;

public class InventarioGenerico {
	private List<Categoria> categorias;

    public InventarioGenerico() {
        this.categorias = new ArrayList<>();
    }

    public void agregarCategoria(Categoria categoria) {
        categorias.add(categoria);
    }

    public void mostrarInventario() {
        System.out.println("=== Inventario ===");
        for (Categoria categoria : categorias) {
            categoria.mostrarProductos();
        }
    }
}
