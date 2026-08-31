import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Actividad {
    private int id;
    private String titulo;
    private int cupomax;
    private final int cupomin=10;
    public List<Estudiante> estudianteList;

    public Actividad(int id, String titulo, int cupomax) {
        this.id = id;
        this.titulo = titulo;
        this.cupomax = cupomax;
        this.estudianteList = new ArrayList<>();
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getCupomax() {
        return cupomax;
    }

    public void setCupomax(int cupomax) {
        this.cupomax = cupomax;
    }


    public Inscripcion inscribir(Estudiante estudiante){
        if((estudianteList.size())<cupomax){
            Inscripcion inscripcion = new Inscripcion(LocalDate.now(), "Inscripto", this , estudiante);
        estudianteList.add(estudiante);
            return inscripcion;
        }else{
            System.out.println("Esta actividad alcanzó su cupo máximo.");
            return null ;
        }

    };

    public void mostrarInscripciones() {
        for(Estudiante estudiante: estudianteList)
        System.out.println("Inscriptos:"+ estudiante.getNombre());
    };

    public abstract double calcularCostoMateriales();

    public final void mostrarIdentificacion(){;};

    public String getTipo(){
        return null;};

}

