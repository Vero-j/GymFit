package modelo;
import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Gimnasio {

    private ArrayList<Clase> clases = new ArrayList<>();
    private ArrayList<Socio> socios = new ArrayList<>();

    // RF1. Clases grupales - boton "Registrar clase"
    public String registrarClase(String codigo, String nombre, int cupo) {
        if (codigo==null || codigo.trim().isEmpty() || nombre==null || nombre.trim().isEmpty()){
            return "ERROR: código y nombre son obligatorios";
        }
        if(cupo<1 || cupo>30){
            return "ERROR: cupo entre 1 y 30";
        }
        if(buscarClase(codigo) != null){
            return "ERROR: " + codigo + " ya existe";
        }
        clases.add(new Clase(codigo, nombre, cupo));
        return "Registrada";
    }

    // RF1. Clases grupales - boton "Ver clases"
    public String verClases() {
        if (clases.isEmpty()) {
            return "No hay clases";
        }
        String texto = "";
        for (int i = 0; i < clases.size(); i++) {
            texto += clases.get(i).toString() + "\n";
        }
        return texto;
    }

    // RF2. Inscribir socio - boton "Inscribir"
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {
        Clase c =buscarClase(codigoClase);
        if(c ==null){
            return "ERROR: " + codigoClase + " no existe";
        }
        if(documento==null || documento.trim().isEmpty() || nombre == null || nombre.trim().isEmpty()){
            return "ERROR: documento y nombre son obligatorios";
        }

        Socio s=buscarSocio(documento);
        if(s==null){
            s = new Socio(documento,nombre,plan);
            socios.add(s);
        }else if (!s.getNombre().equals(nombre)){
            return "ERROR: el documento " + documento + " es de " + s.getNombre();
        }

        if(c.getInscritos().contains(s)){
            return "ERROR: ya está inscrita en " + codigoClase;
        }
        if(c.getEspera().contains(s)){
            return "ERROR: ya está en espera en " + codigoClase;
        }
        if(s.getPlan().equals("BASICO") && contarClases(s) >=2){
            return "ERROR: plan BASICO con 2 clases";
        }

        if(c.getInscritos().size() < c.getCupo()){
            c.getInscritos().add(s);
            return "Inscrito (" + c.getInscritos().size() + "/" + c.getCupo() + "). "
                    + s.getNombre() + " ya tiene " + contarClases(s) + " clases";
        }else{
            c.getEspera().add(s);
            return "Clase llena: espera, posición " + c.getEspera().size();
        }
    }

    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
    public String cancelar(String documento, String codigoClase) {
        Clase c=buscarClase(codigoClase);
        if(c==null) {
            return "ERROR: " + codigoClase + " no existe";
        }
        Socio s=buscarSocio(documento);
        if(s==null){
            return "ERROR: el socio no existe";
        }

        if(c.getEspera().contains(s)){
            c.getEspera().remove(s);
            return s.getNombre() + " sale de la lista de espera de " + codigoClase;
        }
        if(!c.getInscritos().contains(s)){
            return "ERROR: " + s.getNombre() + " no está en " + codigoClase;
        }

        c.getInscritos().remove(s);
        String mensaje = s.getNombre() + " sale.";
        String saltados ="";
        Socio promovido =null;

        for(int i=0; i<c.getEspera().size(); i++){
            Socio candidato = c.getEspera().get(i);
            if(candidato.getPlan().equals("BASICO") && contarClases(candidato) >= 2){
                saltados+=candidato.getNombre() + " se salta (2 clases). ";
            }else{
                c.getEspera().remove(i);
                c.getInscritos().add(candidato);
                promovido = candidato;
                break;
            }
        }

        mensaje+= " " + saltados;
        if(promovido!=null){
            mensaje+= promovido.getNombre() + " pasa a inscrita ("
                    + c.getInscritos().size() + "/" + c.getCupo() + ")";
        }else{
            mensaje+= "Nadie pudo ocupar el cupo";
        }
        return mensaje;
    }

    private Clase buscarClase(String codigo){
        for(int i =0; i<clases.size(); i++){
            if(clases.get(i).getCodigo().equals(codigo)){
                return clases.get(i);
            }
        }
        return null;
    }

    private Socio buscarSocio(String documento){
        for(int i=0; i<socios.size(); i++){
            if(socios.get(i).getDocumento().equals(documento)){
                return socios.get(i);
            }
        }
        return null;
    }

    private int contarClases(Socio socio){
        int cont=0;
        for(int i=0; i<clases.size(); i++){
            if(clases.get(i).getInscritos().contains(socio)){
                cont++;
            }
        }
        return cont;
  }
}
