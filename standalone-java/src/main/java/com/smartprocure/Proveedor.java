package com.smartprocure;

/**
 * Representa un proveedor registrado en la tabla proveedor.
 */
public class Proveedor {

    private int id;
    private String razonSocial;
    private String nit;
    private String estado;

    /**
     * Constructor vacío requerido para construir instancias paso a paso.
     */
    public Proveedor() {
    }

    /**
     * Constructor para registrar un nuevo proveedor sin ID asignado.
     *
     * @param razonSocial nombre o razón social del proveedor
     * @param nit número de identificación tributaria único
     * @param estado estado operativo (por ejemplo, ACTIVO o INACTIVO)
     */
    public Proveedor(String razonSocial, String nit, String estado) {
        this.razonSocial = razonSocial;
        this.nit = nit;
        this.estado = estado;
    }

    /**
     * Constructor completo con identificador de base de datos.
     *
     * @param id identificador autogenerado en MySQL
     * @param razonSocial nombre o razón social del proveedor
     * @param nit número de identificación tributaria único
     * @param estado estado operativo del proveedor
     */
    public Proveedor(int id, String razonSocial, String nit, String estado) {
        this.id = id;
        this.razonSocial = razonSocial;
        this.nit = nit;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return String.format(
                "Proveedor{id=%d, razonSocial='%s', nit='%s', estado='%s'}",
                id, razonSocial, nit, estado
        );
    }
}
