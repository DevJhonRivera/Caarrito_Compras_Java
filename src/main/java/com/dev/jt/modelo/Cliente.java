
package com.dev.jt.modelo;

public class Cliente {
   private int idCli;
   private String nombres;
   private String apellidos;
   private String telefono;
   private String correo;
   private String password;
   
   public String nombresCompletos(){
       return (nombres + " " + apellidos).toUpperCase();
   }

    public int getIdCliente() {
        return idCli;
    }

    public void setIdCliente(int idCli) {
        this.idCli= idCli;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
   
   
}
