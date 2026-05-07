
package com.mycompany.peluqueriacanina.Logica;

import com.mycompany.peluqueriacanina.Persistencia.ControladoraPersistencia;
import java.util.List;


public class Controladora {
    
    ControladoraPersistencia control = new ControladoraPersistencia();

    public void guardar(String nombreMasco, String raza, String color, String alergia, String obsv, String AtenEsp, String nomDue, String celDue) {
        
        Duenio duenio = new Duenio();
        duenio.setNombre(nomDue);
        duenio.setCelDuenio(celDue);
        
        Mascota masc = new Mascota();
        masc.setNombre(nombreMasco);
        masc.setRaza(raza);
        masc.setColor(color);
        masc.setAlergico(alergia);
        masc.setObservacion(obsv);
        masc.setAtencion(AtenEsp);
        masc.setDuenio(duenio);
        
        control.guardar(duenio, masc);
        
    }

    public List<Mascota> traerMascotas() {
        
        
        return control.traerMascotas();
    }

    public void borrarMasco(int num_cliente) {
        control.borrarMascota(num_cliente);
    }

    public Mascota traerMascota(int num_cliente) {
        
        return control.traerMascota(num_cliente);
    }
    

    public void modificarMascota(Mascota masco, String nombreMasco, String raza, String color, String obsv,
            String alergia, String atenEsp, String nomDue, String celDue) {
        
        masco.setNombre(nombreMasco);
        masco.setColor(color);
        masco.setRaza(raza);
        masco.setObservacion(obsv);
        masco.setAlergico(alergia);
        masco.setAtencion(atenEsp);
        
        //modificar mascota
        control.modificarMascota(masco);
        
        Duenio due = this.buscarDuenio(masco.getDuenio().getIdDuenio());
        
        due.setCelDuenio(celDue);
        due.setNombre(nomDue);
        
        this.modificarDuenio(due);
        
    }

    private Duenio buscarDuenio(int IdDuenio) {
        
        return control.traerDuenio(IdDuenio);
    }

    private void modificarDuenio(Duenio due) {
         control.modificarDuenio(due);
    }



  
    
    
    
    
}
