package instituto.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import instituto.entity.AlumnoEntity;

public class AlumnoDAOImplementacion  implements AlumnoDao{
	
	
	private static AlumnoDAOImplementacion instance;
	private DataSource dataSource;
	
	
	private AlumnoDAOImplementacion(DataSource dataSource) {
		super();
		this.dataSource = dataSource;
	}
	
	public static AlumnoDAOImplementacion getInstance(DataSource dataSource) {
		
		if (instance == null) {
			instance = new AlumnoDAOImplementacion(dataSource);
		}
		
		return instance;
				
	}
	
	@Override
	public void crearAlumno(AlumnoEntity alumno) {
		// Se prepara la sentencia sql, los campos que se pongan coinciden con los campos de la entidad y la tabla en sql
		String sql = "INSERT INTO alumno (cod_alumno, nombre_alumno, apellidos_alumno, fecha_nacimiento, grupo) VALUES (?,?,?,?,?)";
		
		//Se añaden las condiciones al try, primero se intenta hacer la conexion hacia la base de datos. Luego se prepara la sentencia sql
		try(Connection connection = dataSource.getConnection(); 
			PreparedStatement statement = connection.prepareStatement(sql))
		{       
			    //Le añadimos a la sentencia sql el valor asignado. En este caso el 1 corresponde a la primera ? o cod_alumno.
			    //Obtenemos el codigo del alumno de la entidad con un get y el setString lo añade a la sentencia. 
				statement.setString(1, alumno.getCodAlumno());
				statement.setString(2, alumno.getNombreAlumno());
				statement.setString(3, alumno.getApellidosAlumno());
				//Creamos un nuevo objeto Date con la fecha de nacimiento del alumno.
				statement.setDate(4, new java.sql.Date(alumno.getFechaNacimiento().getTime()));
				//Al ser de tipo char la variable grupo, obtenemos su valor String primero y luego lo añadimos al statement
				statement.setString(5,String.valueOf(alumno.getGrupo()));
				
				//Con esto ejecutamos la query, de esta forma 
				statement.executeUpdate();
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public AlumnoEntity obtenerAlumnoPorId(String id) {
		// Query sql para obtener un alumno por su id
		String sql = "SELECT cod_alumno, nombre_alumno, apellidos_alumno, fecha_nacimiento, grupo FROM alumno where cod_alumno= ?";
		
		try(Connection connection = dataSource.getConnection(); 
				PreparedStatement statement = connection.prepareStatement(sql))
			{ 
				statement.setString(1, id);
				
				//Hacemos que el resultSet reciba los datos de la query sql. 
				try (ResultSet rs = statement.executeQuery()) {
					//Si hay un resultado lo mapea hacia un objeto de tipo AlumnoEntity, si no devuelve null. 
					if(rs.next()) {
						return mapearResultSetAAlumno(rs);
					}
					
				}
				
			
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		return null;
	}

	@Override
	public List<AlumnoEntity> obtenerTodosLosAlumnos() {
		//Se crea la lista que va a almacenar el resultado de la query sql que obtendra todos los alumnos.
		List<AlumnoEntity> alumnos = new ArrayList<>();
		
		String sql = "SELECT cod_alumno, nombre_alumno, apellidos_alumno, fecha_nacimiento, grupo FROM alumno";
		
		try(Connection connection = dataSource.getConnection(); 
			PreparedStatement statement = connection.prepareStatement(sql);
		    ResultSet rs = statement.executeQuery())
			{
				while(rs.next()) {
					AlumnoEntity alumno = mapearResultSetAAlumno(rs);
					alumnos.add(alumno);
				}
				
			
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
		return alumnos;
	}

	@Override
	public void actualizarAlumno(AlumnoEntity alumno) {
		// TODO Auto-generated method stub
		String sql = "UPDATE alumno SET nombre_alumno = ?, apellidos_alumno = ?, fecha_nacimiento = ?, grupo = ? WHERE cod_alumno = ?";
		
		try(Connection connection = dataSource.getConnection(); 
				PreparedStatement statement = connection.prepareStatement(sql))
			{         
					statement.setString(1, alumno.getNombreAlumno());
					statement.setString(2, alumno.getApellidosAlumno());
					statement.setDate(3, new java.sql.Date(alumno.getFechaNacimiento().getTime()));
					statement.setString(4,String.valueOf(alumno.getGrupo()));
					statement.setString(5, alumno.getCodAlumno());
				
					statement.executeUpdate();
			
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
	}

	@Override
	public void eliminarAlumno(String id) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM alumno WHERE cod_alumno = ?";
		
		try(Connection connection = dataSource.getConnection(); 
				PreparedStatement statement = connection.prepareStatement(sql))
			{
				statement.setString(1, id);
				
				statement.executeUpdate();
			
			
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
	}
	
	// Método privado para mapear un ResultSet a un objeto Alumno 
    private AlumnoEntity mapearResultSetAAlumno(ResultSet resultSet) throws SQLException { 
        AlumnoEntity alumno = new AlumnoEntity(); 
        alumno.setCodAlumno(resultSet.getString("cod_alumno")); 
        alumno.setNombreAlumno(resultSet.getString("nombre_alumno")); 
        alumno.setApellidosAlumno(resultSet.getString("apellidos_alumno")); 
        alumno.setFechaNacimiento(resultSet.getDate("fecha_nacimiento")); 
        alumno.setGrupo(resultSet.getString("grupo").charAt(0)); 
        return alumno; 
    } 

}
