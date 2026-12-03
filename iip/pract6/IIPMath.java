package pract6;

/**
 * Clase IIPMath: clase de utilidades que implementa algunas operaciones 
 * matemáticas: IIPMath.sin(double).
 * 
 * @author IIP 
 * @version Curso 2026/27
 */
public class IIPMath {
    private IIPMath() { }    
    
    /** Devuelve el seno del ángulo x, con un error máximo epsilon.
     *  Precondición: x en radianes, 0 < epsilon.
     */
    public static double sin(double x, double epsilon) {
        x = reducFirstCirc(x);
        
        int k = 0;           // índice del último término calculado
        double term = x;     // último término calculado     
        double sumTerm = x;  // suma de los términos calculados
        
        while(Math.abs(term) > epsilon){
            k++;
            term = - (Math.pow(x, 2) / (2 * k * (2 * k + 1)) * term);
            sumTerm += term;
        }
        
        return sumTerm;
    }
    
    /** Devuelve el seno del ángulo x, con un error máximo 1e-15.
     *  Precondición: x en radianes.
     */
    public static double sin(double x) {
        double sin = 0;
        sin = sin(x, 1e-15);
        return sin;
    }
    
    /** Devuelve la reducción del ángulo x a la primera circunferencia.
     *  Precondición: x en radianes.
     */
    private static double reducFirstCirc(double x) {
        /* CAMBIAR x por lo que corresponda */
        return (x % (2* Math.PI));
    }  
}
