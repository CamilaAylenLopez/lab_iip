package pract7;

import pract5.DateTime;
/**
 * Clase Calendar: clase tipo de datos que representa el calendario 
 * de un lugar donde se celebran eventos.
 *
 * @author IIP - Práctica 7
 * @version Curso 2026/27
 */
public class Calendar {
    public static final int MAX_EVENTS = 30;
    private int numEvents;
    private Event[] program;
    private int[] numPerType;
    
    /** Crea un Calendar vacío (sin eventos de ningún tipo). */
    public Calendar() {      
        numEvents = 0;
        program = new Event[MAX_EVENTS];
        numPerType = new int[4];
    }
     
    /** Devuelve el número actual de eventos.
     *  @return int, el número de eventos.
     */
    public int getNumEvents() { return numEvents; }
    
    /** Devuelve el número de eventos de un tipo type dado, siendo 1 <= type <= 3.
     *  @param type int, el tipo. Precondición: 1 <= type <= 3.
     *  @return int, el número de eventos de tipo type.
     */
    public int getNumType(int type) {  return numPerType[type]; }
    
    /** Devuelve la representación como String de todos los eventos del calendario.
     *  @return String.
     */
    public String toString() {
        String res = "";
        for(int i = 0; i < numEvents; i++){
            res += program[i] + "\n";
        }
        return res;
    }
    
    /** Devuelve true si un Event e dado se solapa con cualquier otro Event 
     *  del calendario. En caso contrario, devuelve false.
     *  @param e Event, el evento.
     *  @return boolean, true si e se solapa y false en caso contrario.
     */
    private boolean overlaps(Event e) {
        boolean seSolapa = false;
        int i = 0;
        
        while(i < numEvents && !seSolapa){
            if(e.compareTo(program[i]) == 0){
                seSolapa = true;
            }
            i++;
        }
        
        return seSolapa;
    }
    
    /** Dado un Event e, si cabe y no se solapa con ningún otro del calendario, lo añade en orden cronológico, 
     *  y devuelve true. Si no cabe o hay solapamiento, no lo añade y devuelve false.
     *  @param e Event, evento a añadir.  
     *  @return boolean, true si se añade y false en caso contrario.
     */    
    public boolean add(Event e) { 
        boolean seAgrego = false;
        
        if(!overlaps(e) && numEvents < program.length){
            int i = numEvents - 1;
            while(i >= 0 && e.compareTo(program[i]) < 0){
                program[i + 1] = program[i];
                i--;
            }
            program[i + 1] = e;
            numEvents++;
            numPerType[e.getType()]++;
            seAgrego = true;
        }
        return seAgrego; 
    }
    
    /** Devuelve la posición que ocupa en el array program un evento de título dado 
     *  o -1 si no existe.
     *  @param title String, el título.
     *  @return int, la posición del evento en el array o -1 si no está. 
     */
    private int searchTitle(String title) {
        int res = -1;
        int i = 0;
        while(i < numEvents && res == -1){
            if(title.equals(this.program[i].getTitle())){
                res = i;
            }
            else{
                i++;
            }
        }
        
        return res;  
    }
           
    /** Elimina del calendario el evento de título dado, si existe, y devuelve true. 
     *  Si no existe, no elimina nada y devuelve false.
     *  @param title String, el título.
     *  @return boolean, true si se elimina y false en caso contrario.
     */
    public boolean delete(String title) {
        boolean eliminado = true;
        int pos = searchTitle(title);
        if(pos == -1){
            eliminado = false;
        }else{
            numPerType[this.program[pos].getType()]--;
            this.program[pos] = null;
            numEvents--;
            for(int i = pos; i < numEvents; i++){
                this.program[i] = null;
                this.program[i] = this.program[i + 1];
            }
            this.program[numEvents] = null;
        }
        return eliminado;
    }
    
    /** Devuelve el evento con mayor número de entradas a la venta del calendario. 
     *  Precondición: al menos un evento. 
     *  @return Event, el evento.
     */
    public Event getTopEvent() {
        Event evento = program[0];
        for(int i = 1; i < numEvents; i++){
            if(program[i].getTicketsOnSale() > evento.getTicketsOnSale()){
                evento = program[i];
            }
        }
        return evento;
    }
    
    /** Devuelve un array con todos los eventos de tipo type del calendario, siendo 1 <= type <= 3. 
     *  El tamaño del array devuelto ha de ser igual al número de eventos de tipo type, 
     *  siendo 0 si no hay ningún evento de dicho tipo.
     *  @param type int, el tipo. Precondición: 1 <= type <= 3.
     *  @return Event[], el array.
     */
    public Event[] filterByType(int type) {
        Event[] eventos = new Event[numPerType[type]];
        int pos = 0;
        if(type >= 1 && type <= 3){
            for(int i = 0; i < numEvents && pos < eventos.length; i++){
                if(program[i].getType() == type){
                    eventos[pos] = program[i];
                    pos++;
                }
            }
        }
        return eventos;
    }
    
}
