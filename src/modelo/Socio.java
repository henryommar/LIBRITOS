
package modelo;

import com.google.common.base.Preconditions;

public class Socio {

    public int id;
    public String dni, nombre, telefono, direccion;
    public String estado; // Activo / Moroso

    public Socio(int id, String dni, String nombre, String telefono,
                 String direccion, String estado) {

        Preconditions.checkArgument(id >= 0,
                "El ID no puede ser negativo.");

        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        this.estado = estado;
    }
}
