/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Gerencia a conexão com o banco de dados. Possui as instruções para conectar
 * ao banco
 *
 * @author sesi2dib
 */
  

    public class MySQLConnection {

        //Define strings de conexão com o banco
        private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
        private static final String URL = "jdbc:mysql://172.16.0.30:3306/kaio_dukemarket";

        private static final String USER = "kaio";
        private static final String PASS = "2diSenai";

        /**
         * Cria conexão com o banco de dados MySQL.
         *
         * @return
         */
        public static Connection getConnection() {
            try {
                Class.forName(DRIVER);
                return DriverManager.getConnection(URL, USER, PASS);
            } catch (SQLException ex) {
                throw new RuntimeException("Erro na Conexao com o BD. Verifique!", ex);
            } catch (ClassNotFoundException ex) {
                throw new RuntimeException("Falha na carga do Driver", ex);
            }
        }

        /**
         * Fecha a conexão com o DB.
         *
         * @param conn Connection a ser fechada.
         */
        public static void closeConnection(Connection conn) {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(
                        MySQLConnection.class.getName()).log(Level.SEVERE, null, ex);
            }

        }

        /**
         * Fecha a conexão com o DB
         *
         * @param conn Conexão
         * @param atmt Statement
         */
        public static void closeConnection(Connection conn, PreparedStatement stmt) {
            closeConnection(conn);

            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(MySQLConnection.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        public static void closeConnection(Connection conn,
                PreparedStatement stmt,
                ResultSet rs) {
            closeConnection(conn, stmt);

            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(MySQLConnection.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }