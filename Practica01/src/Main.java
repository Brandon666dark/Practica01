import model.Border;
import model.Dimension;
import model.Posicion;

public class Main {

    public static void main(String[] args) {

        Border borde = new Border(2, "Negro");
        Dimension dimension = new Dimension(200, 100);
        Posicion posicion = new Posicion(10.5f, 20.3f);

        System.out.println("Borde: " + borde.getColor());
        System.out.println("Dimension: " + dimension.getAncho() + "x" + dimension.getAlto());
        System.out.println("Posicion: (" + posicion.getX() + ", " + posicion.getY() + ")");
    }
}
