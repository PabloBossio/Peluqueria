
package com.mycompany.peluqueriacanina.Persistencia;
import com.mycompany.peluqueriacanina.Persistencia.exceptions.NonexistentEntityException;
import com.mycompany.peluqueriacanina.Logica.Duenio;
import com.mycompany.peluqueriacanina.Logica.Mascota;
import java.util.List;


public class ControladoraPersistencia {
    
    DuenioJpaController duenioJpa = new DuenioJpaController();
    MascotaJpaController mascotaJpa = new MascotaJpaController();

    public void guardar(Duenio duenio, Mascota masc) {
        
        duenioJpa.create(duenio);
        
        mascotaJpa.create(masc);
        
    }

    public List<Mascota> traerMascotas() {
        
        return mascotaJpa.findMascotaEntities();
    }
    
    
    public void borrarMascota(int num_cliente) {
    try {
        mascotaJpa.destroy(num_cliente);
    } catch (Exception ex) {
        System.out.println("Error al eliminar: " + ex.getMessage());
    }
}

    public Mascota traerMascota(int num_cliente) {
        return mascotaJpa.findMascota(num_cliente);
    }

    public void modificarMascota(Mascota masco) {
        try {
            mascotaJpa.edit(masco);
        } catch (Exception ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public Duenio traerDuenio(int IdDuenio) {
        return duenioJpa.findDuenio(IdDuenio);
    }

    public void modificarDuenio(Duenio due) {
        try {
            duenioJpa.edit(due);
        } catch (Exception ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    } 
}


    
    
    
    
