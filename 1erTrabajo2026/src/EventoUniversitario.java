import java.util.ArrayList;
import java.util.List;

public class EventoUniversitario {
    private final int Id= (CantidadEventos+1) ;
    private String Titulo;
    private double CostoBase=0;
    public boolean Gratuito= false;
    public static int CantidadEventos = 0;
    public Sala sala;
    public List<Actividad> actividades;

    public EventoUniversitario(){
        CantidadEventos++;
        this.actividades= new ArrayList<>();
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        if(titulo != null && !titulo.isBlank()) {this.Titulo = titulo;};
    }

    public int getId() {
        return Id;
    }


    public double getCostoBase() {
        return CostoBase;
    }

    public void setCostoBase(double costoBase) {
        this.CostoBase = costoBase;
    }

    public boolean isGratuito() {
        return Gratuito;
    }

    public void setGratuito(boolean gratuito) {
        this.Gratuito = gratuito;
    }

    public int getCantidadEventos() {
        return CantidadEventos;
    }

    public EventoUniversitario(EventoUniversitario k){
        Titulo= k.Titulo;
        CostoBase = k.CostoBase;
        Gratuito = k.Gratuito;
        CantidadEventos ++;
    }

    public EventoUniversitario(String titulo, double costoBase, boolean gratuito) {
        this.Titulo = titulo;
        this.Gratuito = gratuito;
        this.CostoBase= gratuito ? 0 : costoBase;
        this.actividades= new ArrayList<>();
        CantidadEventos ++;
    }

    public void mostrarDatos(){
        System.out.println("Nombre: " + this.Titulo);
        System.out.println("Costo base: " + this.CostoBase);
        System.out.println("Id: " + this.Id);
        System.out.println("Sala: " + sala.getNombre());
        System.out.println("Hay " + actividades.size() +" actividades: ");
        for(Actividad actividades: actividades){
            System.out.println("- "+ actividades.getTitulo() + ", ID: " + actividades.getId()+".");
        }
        System.out.println("Costo estimado: " + calcularCostoEstimado());
    };

    public void asignarSala (Sala Sala){
        this.sala = Sala;
        };

   public void crearActividad(Actividad k){
           actividades.add(k);
   ;}

    public double calcularCostoEstimado(){
        if(isGratuito()){
            return 0;}
        else{
            double k= 0;
            for(Actividad actividad:actividades)
            {k= k + actividad.calcularCostoMateriales();
            }
            return (k+ getCostoBase())*1.21;}

    }
}
