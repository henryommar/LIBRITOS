package mvc;

import dao.*;
import modelo.ServicioAcceso;
import modelo.ServicioPrestamos;
import modelo.ServicioSocios;

// Reúne los DAO y servicios que usan los controladores (inyección de dependencias)
public class Contexto {

    public final UsuarioDAO usuarioDAO;
    public final LibroDAO libroDAO;
    public final SocioDAO socioDAO;
    public final PrestamoDAO prestamoDAO;
    public final ReporteDAO reporteDAO;

    public final ServicioAcceso acceso;
    public final ServicioPrestamos prestamos;
    public final ServicioSocios socios;

    public Contexto(UsuarioDAO u, LibroDAO l, SocioDAO s, PrestamoDAO p, ReporteDAO r) {
        this.usuarioDAO = u;
        this.libroDAO = l;
        this.socioDAO = s;
        this.prestamoDAO = p;
        this.reporteDAO = r;
        this.acceso = new ServicioAcceso(u);
        this.prestamos = new ServicioPrestamos(p);
        this.socios = new ServicioSocios(s);
    }

    // Versión real, conectada a MySQL
    public static Contexto mysql() {
        return new Contexto(new UsuarioDAOMySQL(), new LibroDAOMySQL(), new SocioDAOMySQL(),
                new PrestamoDAOMySQL(), new ReporteDAOMySQL());
    }
}
