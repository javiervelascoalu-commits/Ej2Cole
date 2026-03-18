package modelo;

import java.util.Objects;


public class Empleado {
    
    private String login;
    private String contra;
    private int tipo; // 0 Amin, 1 entrenador, 2 recepcionista

    public Empleado(String login, String contra) {
        this.login = login;
        this.contra = contra;
    }

    public Empleado(String login, String contra, int tipo) {
        this.login = login;
        this.contra = contra;
        this.tipo = tipo;
    }
    
    public Empleado(String login) {
        this.login = login;
    }

    public String getLogin() {
        return login;
    }

    public String getContra() {
        return contra;
    }

    public int getTipo() {
        return tipo;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + Objects.hashCode(this.login);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Empleado other = (Empleado) obj;
        return Objects.equals(this.login, other.login);
    }

}
