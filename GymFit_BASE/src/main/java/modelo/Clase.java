/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.util.ArrayList;
/**
 *
 * @author USUARIO
 */
public class Clase {
    private String codigo;
    private String nombre;
    private int cupo;
    private ArrayList<Socio> inscritos;
    private ArrayList<Socio> espera;
    
    public Clase(String codigo,String nombre,int cupo){
        this.codigo=codigo;
        this.nombre=nombre;
        this.cupo=cupo;
        this.inscritos= new ArrayList<>();
        this.espera= new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public ArrayList<Socio> getInscritos() {
        return inscritos;
    }

    public void setInscritos(ArrayList<Socio> inscritos) {
        this.inscritos = inscritos;
    }

    public ArrayList<Socio> getEspera() {
        return espera;
    }

    public void setEspera(ArrayList<Socio> espera) {
        this.espera = espera;
    }
    
    @Override
    public String toString(){
        String texto= codigo + " (" + nombre + "): inscritos (" + inscritos.size() + "/" + cupo + "): ";
        for(int i=0; i<inscritos.size(); i++){
            texto+=inscritos.get(i).getNombre() + " ";
        }
        texto+= "| espera: ";
    if(espera.isEmpty()){
        texto+="sin espera";
    }
    for(int i=0; i<espera.size(); i++){
        texto+=espera.get(i).getNombre() + " ";
    }
    return texto;
    }
    
    
}
