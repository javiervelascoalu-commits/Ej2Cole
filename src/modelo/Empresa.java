package modelo;

import generador.Generador;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Empresa {

    private Map<String, Empleado> empleados = new HashMap<>();
    private Map<String, Cliente> clientes = new HashMap<>();
    private Map<String, Rutina> rutinas = new HashMap<>();

    //Empleados
    public void Empresa() {
        empleados.put("recep01", new Empleado("recep01", Generador.getMD5("1234"), 1));
        empleados.put("entren01", new Empleado("entren01", Generador.getMD5("abcd"), 2));
        empleados.put("admin", new Empleado("admin", Generador.getMD5("admin123"), 3));
    }

    public boolean loginValido(String login, String contra) {
        if (!empleados.containsKey(login)) {
            return false;
        }
        return empleados.get(login).getContraHash().equals(Generador.getMD5(contra));
    }

    public Empleado obtenerEmpleado(String login) {
        return empleados.get(login);
    }

    //Clientes
    public boolean registrarCliente(String dni, String nombre, String suscripcion) {
        if (clientes.containsKey(dni)) {
            return false;
        }
        clientes.put(dni, new Cliente(dni, nombre, suscripcion));
        return true;
    }

    public Cliente buscarCliente(String dni) {
        return clientes.get(dni);
    }

    public int contarClientesPresentes() {
        return (int) clientes.values().stream().filter(Cliente::isPresente).count();
    }

    //Rutinas
    public boolean agregarRutina(Rutina r) {
        if (rutinas.containsKey(r.getCodigo())) {
            return false;
        }
        rutinas.put(r.getCodigo(), r);
        return true;
    }

    public Rutina obtenerRutina(String codigo) {
        return rutinas.get(codigo);
    }

    public Collection<Rutina> getRutinas() {
        return rutinas.values();
    }

    //Actividad
    public boolean asignarActividad(String dni, String codRutina, double peso, int series, int reps) {
        Cliente c = clientes.get(dni);
        Rutina r = rutinas.get(codRutina);
        if (c != null && r != null) {
            c.anadirActividad(new Actividad(r, peso, series, reps));
            return true;
        }
        return false;
    }

    // Check-in 
    public boolean checkInCliente(String dni) {
        Cliente c = clientes.get(dni);
        if (c != null) {
            c.checkIn();
            return true;
        }
        return false;
    }
}
