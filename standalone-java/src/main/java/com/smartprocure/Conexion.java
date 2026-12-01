package com.smartprocure;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión JDBC hacia la base de datos MySQL de XAMPP.
 */
public final class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/smartprocure?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";

    private Conexion() {
        // Evita instanciar la clase utilitaria
    }

    /**
     * Abre y retorna una nueva conexión activa con MySQL.
     *
     * @return conexión JDBC hacia la base smartprocure
     * @throws SQLException si falla la conexión con el servidor
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}
