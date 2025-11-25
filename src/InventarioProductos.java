import java.util.ArrayList;
import java.util.List;

public class InventarioProductos {
    //Unicamente se debe usar ArrayList
    //Autores
    //Autor1: Granja Eduardo
    //Autor2: Altamirano Brandon

    private List<Producto> productos;

    public InventarioProductos() {
        productos = new ArrayList<Producto>();
        predefinir();
    }

    private void predefinir() {
        productos.add(new Producto(2, "Monitor ASUS", "MONITOR", 2));
        productos.add(new Producto(5, "GeForce RTX 4060", "GRAFICA", 1));
        productos.add(new Producto(3, "Intel Core", "PROCESADOR", 8));
        productos.add(new Producto(1, "Teclado mecánico", "TECLADO", 3));
        productos.add(new Producto(6, "Teclado gamer", "TECLADO", 5));
        productos.add(new Producto(4, "Monitor DELL", "MONITOR", 1));
    }

    public void agregarProducto(Producto p){
        productos.add(p);
    }

    public void ordenarPorID(){ // Ordenamiento por incersión (baraja)
        Producto aux;
        int j;
        for(int i=1; i<productos.size(); i++){
            aux = productos.get(i);
            j = i-1;
            while(j>=0 && aux.getId()<productos.get(j).getId()){
                productos.set(j+1, productos.get(j));
                j--;
            }
            productos.set(j+1, aux);
        }
    }

    public boolean buscarEditar(int id, Producto producto){
        int i=0;
        int s=productos.size();
        int c;
        while (i<=s){
            c=(i+s)/2;
            if(id==productos.get(c).getId()) {
                productos.set(c, producto);
                return true;
            } else if(id<productos.get(c).getId()){
                s=c-1;
            }else{
                i=c+1;
            }
        }
        return false;
    }

    public void ordenarPorCantidadCat(){ // De mayor a menor por metodo de baraja
        Producto aux;
        int j;
        for(int i=1; i<productos.size(); i++){
            aux = productos.get(i);
            j = i-1;
            while(j>=0 && aux.getCantidad()>productos.get(j).getCantidad()){
                productos.set(j+1, productos.get(j));
                j--;
            }
            productos.set(j+1, aux);
        }
    }

    public List<Producto> getProductos(){
        return productos;
    }
}
