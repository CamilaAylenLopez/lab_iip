package pract6;

import graph2D.Graph2D; // Importa la clase Graph2D (en el paquete graph2D)
import java.awt.Color;  // Si se desea cambiar el color de los elementos a dibujar
import java.util.Locale;
/**
 * Clase TestIIPMath: clase que permite comparar el valor devuelto por IIPMath.sin(x) 
 * con el proporcionado por Math.sin(x) de Java. También permite representar gráficamente 
 * IIPMath.sin(x), usando la libreria Graph2D.
 * 
 * @author IIP 
 * @version Curso 2026/27
 */
public class TestIIPMath {
    
    private TestIIPMath() { }


    /** Escribe en la salida estándar, línea a línea, los valores de
     *  Math.sin(x) e IIPMath.sin(x), para x desde 0 a 20 radianes.
     *  Muestra la diferencia en valor absoluto entre estos valores.
     */
    public static void table() {
        System.out.println("-----------------------------------------------------------------------------");
        System.out.println("  x           Math.sin(x)             IIPMath.sin(x)             |dif|");
        System.out.println("-----------------------------------------------------------------------------");
        for(double i = 0; i <= 20; i++){
            double yMath = Math.sin(i);
            double y = IIPMath.sin(i);
            double dif = Math.abs(yMath - y);
            System.out.printf(Locale.US,"%4.1f %23.15f %23.15f %23.15f\n", i, yMath, y, dif);
        }
    }
    
    /** Obtiene el gráfico de la función IIPMath.sin(x) en el intervalo [-20, 20]. */
    public static void graph() {
        // Definir intervalo de valores para x e y
        double xMin = -20.0, xMax = 20.0;
        double yMin = -2.0, yMax = 2.0;
        // Crear el espacio de dibujo con las dimensiones deseadas
        Graph2D gd = new Graph2D(xMin, xMax, yMin, yMax, 800, 250);
        gd.setTitle("IIPMath");        
        // Calcular el incremento en cada paso de x (delta)
        double delta = (xMax - xMin) / Graph2D.INI_WIDTH; 
        
        // Recorrer cada punto en x, calcular f(x) y dibujar (x, f(x))
        for (double x = xMin; x <= xMax; x = x + delta) {
            double y = IIPMath.sin(x); gd.drawPoint(x, y, Color.BLUE, 2);
        }
    }
}
