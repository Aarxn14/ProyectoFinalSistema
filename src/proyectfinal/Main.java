package proyectfinal;
import Conexion.Create_Conection;//Clase Generica
import java.sql.SQLException;//Manjeo De Errores
// librerias para manipular datos
import java.sql.Connection;//Para Manejo De Conexiones
import java.sql.Statement;//Para Manejo De Sentencias
import java.sql.PreparedStatement;//Sentencias Preparadas

public class Main {
    public static void main(String[] args) throws SQLException { 
        Create_Conection ConexionPostgres = new Create_Conection ();
        Connection con= ConexionPostgres.getConection();
        
        try{
          Statement smt = con.createStatement();
          String qry = "insert into public.empleado(nombre,apellido,salario)"
                  + " values ('Marina','Catalan',7550.25)";
          int filasInsertadas = smt.executeUpdate(qry);
          System.out.println("Total de Registros insertados"+filasInsertadas);
          smt.close();
          
      } catch (SQLException e){
          e.getMessage();
      }
        }
}
