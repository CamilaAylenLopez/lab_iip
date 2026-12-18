package pract7;

import pract5.DateTime;
/**
 * Clase Event: clase tipo de datos que representa un evento con un título, 
 * de un tipo determinado, con un número de entradas a la venta y con una 
 * fecha de inicio y una fecha de fin.
 *
 * @author IIP - Práctica 7
 * @version Curso 2026/27
 */
public class Event {
    public static final int CONGRESS = 1, SHOW = 2, EXHIBITION = 3;    
    private String title;
    private int type;
    private int ticketsOnSale;
    private DateTime startTime, endTime;
    
    /** Crea un Event dadas las fechas de inicio y de fin, el título, el número
     *  de entradas a la venta y el tipo.
     *  @param start DateTime, la fecha de inicio, anterior a la fecha de fin.
     *  @param end DateTime, la fecha de fin, posterior a la fecha de inicio.
     *  @param tit String, el título.
     *  @param num int, el número de entradas a la venta, <mo>1 &leq; num</mo>.
     *  @param type int, el tipo, <mo>1 &leq; type &leq; 3</mo>.
     */
    public Event(DateTime start, DateTime end, String tit, int num, int type) {
        startTime = start;
        endTime = end;
        title = tit;
        ticketsOnSale = num;
        this.type = type;
    }
    
    /** Devuelve la fecha de inicio.
     *  @return DateTime, la fecha de inicio.
     */
    public DateTime getStartTime() { return startTime; }
    
    /** Devuelve la fecha de fin.
     *  @return DateTime, la fecha de fin.
     */
    public DateTime getEndTime() { return endTime; }
    
    /** Devuelve el título.
     *  @return String, el título.
     */
    public String getTitle() { return title; }  
    
    /** Devuelve el número de entradas a la venta.
     *  @return int, el número de entradas a la venta.
     */
    public int getTicketsOnSale() { return ticketsOnSale; }
    
    /** Devuelve el tipo.
     *  @return int, el tipo.
     */
    public int getType() { return type; }  
    
    /** Cambia la fecha de inicio por otra fecha dada.
     *  @param d DateTime, la nueva fecha de inicio.
     */
    public void setStartTime(DateTime d) { startTime = d; }
    
    /** Cambia la fecha de fin por otra fecha dada.
     *  @param d DateTime, la nueva fecha de fin.
     */
    public void setEndTime(DateTime d) { endTime = d; }
    
    /** Cambia el título por otro título dado.
     *  @param t String, el nuevo título.
     */
    public void setTitle(String t) { title = t; }
    
    /** Cambia el número de entradas a la venta por otro número dado.
     *  @param n int, el nuevo número de entradas a la venta, siendo <mo>1 &leq; n</mo>.
     */
    public void setTicketsOnSale(int n) { ticketsOnSale = n; }
    
    /** Cambia el tipo por otro tipo dado.
     *  @param t int, el nuevo tipo, siendo <mo>1 &leq; t &leq; 3</mo>.
     */
    public void setType(int t) { type = t; }
        
    /** Devuelve la descripción del evento, con el siguiente formato: 
     *  en una línea, el título y, entre corchetes, el número de entradas a la venta;
     *  en la siguiente, la fecha de inicio separada por un guión de la fecha de fin y, 
     *  en la última línea y, entre paréntesis, una palabra que indica el tipo del evento  
     *  en plural y mayúsculas (CONGRESSES, SHOWS, EXHIBITIONS) acabado en salto de línea.
     *  @return String, la descripción.
     */
    public String toString() {
        String res = title + " [" + ticketsOnSale + "]\n" + startTime + " - " + endTime + "\n";
        switch (type) {
            case CONGRESS: 
                res += "(CONGRESSES)\n"; break;
            case SHOW: 
                res += "(SHOWS)\n"; break; 
            default:
                res += "(EXHIBITIONS)\n";
        }
        return res;
    }
    
    /**
     * Comprueba si el Event en curso es igual a otro dado.
     * @param o Object.
     * @return boolean, true si título, tipo y fechas de inicio y 
     * de fin del Event en curso coinciden con los del Event dado y 
     * false en caso contrario.
     */
    public boolean equals(Object o) {
        return o instanceof Event other
            && title.equals(other.title)
            && type == other.type
            && startTime.equals(other.startTime)
            && endTime.equals(other.endTime);
    }
    
    /** Compara las fechas de inicio y de fin de dos eventos (this, el Event en curso, y otro Event e dado). 
     *  Devuelve un valor negativo si this es anterior a e (this acaba antes de que empiece e, esto es, la fecha 
     *  de fin de this es anterior a la fecha de inicio de e). Devuelve un valor positivo si this es posterior a e 
     *  (this empieza después de que acabe e, esto es, la fecha de inicio de this es posterior a la fecha de fin 
     *  de e). Y devuelve 0 si hay algún solape entre this y e.
     *  @param e Event, evento a comparar con el Event en curso.
     *  @return int, 0 si this se solapa con e; un valor negativo si this es anterior a e 
     *  y un valor positivo si this es posterior a e.
     */
    public int compareTo(Event e) {
        int res = this.getEndTime().compareTo(e.getStartTime()); 
        if (res < 0) { return res; }
        else {
            res = this.getStartTime().compareTo(e.getEndTime());
            if (res > 0) { return res; }
            else { return 0; }
        }
    }
}
