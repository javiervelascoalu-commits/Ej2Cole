package modelo;

import generador.Generador;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Empresa {

    List<Empleado> usuarios;
    List<Rutina> rutinas;
    List<String> presencia;
    HashMap<String> Cliente;

    public Empresa() {
        usuarios = new ArrayList<>();
    }

    public int buscarUsuario(String login, String contra) {
        int pos;

        pos = usuarios.indexOf(new Empleado(login, Generador.getSHA(contra), ""));
        if (pos != -1) {
            if (!(login.equals(usuarios.get(pos).getLogin()))) {
                pos = -1;
            }
        }
        if (pos != -1) {
            if (!(Generador.getSHA(contra).equals(usuarios.get(pos).getContra()))) {
                pos = -2;
            }
        }

        return pos;
    }

    public boolean anadir(String login, String contra, int tipo) {
        boolean resultado = true;
        Empleado u = new Empleado(login, Generador.getSHA(contra), tipo);
        resultado = usuarios.contains(u);
        if (!resultado) {
            resultado = usuarios.add(u);
        } else {
            resultado = false;
        }
        return resultado;
    }

    public Empleado buscar(String login) {
        int pos = usuarios.indexOf(new Empleado(login));
        return usuarios.get(pos);
    }

    public List<Empleado> getUsuarios() {
        return usuarios;
    }

    public List<Empleado> filtrado(int tipo) {
        List<Empleado> filtro = usuarios.stream().filter(n -> n.getTipo() == tipo).sorted(Comparator.comparing(Empleado::getLogin)).collect(Collectors.toList());

        return filtro;
    }

    public boolean eliminarUsuario(String login) {
        boolean resultado = false;
        int pos = usuarios.indexOf(new Empleado(login));

        if (pos != -1) {
            usuarios.remove(pos);
            resultado = true;
        }
        return resultado;

    }

    public List<Empleado> listarSegunPerfil(int perfil) {
        if (perfil == -1) {
            return getUsuarios();
        }
        return filtrado(perfil);
    }
}
