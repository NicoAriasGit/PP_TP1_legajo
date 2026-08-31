class Main{
    public static void main(String[] args) {
 Estudiante Roberto_A = new Estudiante("Roberto_A","32445");
 Estudiante Luciana_H = new Estudiante("Luciana_H","63441");
 Estudiante Francisco_G = new Estudiante("Francisco_G ", "92558");
 Sala Salón_12 = new Sala(23, "Salón_12");
 Actividad Presentacion_historia = new Charla(123,"Presentación Histórica",40, "Manuel Benavídez");
 Actividad Perspectiva_artistica = new Taller(762, "Perspectiva Artística", 25, true);
 EventoUniversitario evento_12 = new EventoUniversitario("Efecto del contexto histórico general en la expresión artística",1250,false);
 Presentacion_historia.inscribir(Luciana_H);
 Presentacion_historia.inscribir(Roberto_A);
 Perspectiva_artistica.inscribir(Luciana_H);
 Perspectiva_artistica.inscribir(Francisco_G);
 evento_12.crearActividad(Presentacion_historia);
 evento_12.crearActividad(Perspectiva_artistica);
 evento_12.asignarSala(Salón_12);
 evento_12.mostrarDatos();
        System.out.println(EventoUniversitario.CantidadEventos);
    };}
