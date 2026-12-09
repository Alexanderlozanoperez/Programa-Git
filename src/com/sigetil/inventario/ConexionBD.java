package com.sigetil.inventario;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL_BD = "jdbc:mysql://localhost:3306/sigetil_db?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO_BD = "root";
    private static final String CLAVE_BD = "TU_CONTRASEÑA_MYSQL";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL_BD, USUARIO_BD, CLAVE_BD);
    }
}
