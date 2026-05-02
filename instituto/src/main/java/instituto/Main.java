package instituto;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

import javax.sql.DataSource;


import com.mysql.cj.jdbc.MysqlDataSource;

import instituto.dto.AlumnoDTO;
import instituto.service.AlumnoService;

public class Main {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DataSource ds = configurarDataSource();
		
		AlumnoService service = AlumnoService.getInstance(ds);
		
		AlumnoDTO dto = new AlumnoDTO();
		dto.setIdAlumno("37");
		dto.setNombreAlumno("Pedro Jose");
		dto.setApellidosAlumno("Martinez");
		dto.setEdad(14);
		dto.setGrupo('B');
		
		AlumnoDTO alumnoGuardado = service.crearAlumno(dto);
        System.out.println("Alumno creado: " + alumnoGuardado.toString());

        // Obtener un alumno por su ID
        AlumnoDTO alumnoObtenido = service.obtenerAlumnoPorId("37"); // Suponiendo que AlumnoDTO tenga ID
        System.out.println("Alumno obtenido por ID: " + alumnoObtenido.toString());

        // Obtener todos los alumnos
        List<AlumnoDTO> listaAlumnos = service.obtenerTodosLosAlumnos();
        System.out.println("Lista de todos los alumnos:");
        for (AlumnoDTO alumno : listaAlumnos) {
            System.out.println(alumno);
        }

        // Actualizar un alumno existente
        if (alumnoObtenido != null) {
            alumnoObtenido.setEdad(21);  // Comber la edad del alumno
            AlumnoDTO alumnoActualizado = service.actualizarAlumno("37", alumnoObtenido);
            System.out.println("Alumno actualizado: " + alumnoActualizado);
        }

        // Eliminar un alumno
        boolean eliminado = service.eliminarAlumno("37");
        if (eliminado) {
            System.out.println("Alumno eliminado con éxito.");
        } else {
            System.out.println("No se pudo eliminar el alumno.");
        }
		
		

	}
	
	private static DataSource configurarDataSource() {
		
		MysqlDataSource ds = new MysqlDataSource();
	    
	    Properties props = new Properties();
		
		FileInputStream file;
		try {
			file = new FileInputStream("src\\main\\resources\\connection.properties");
			props.load(file);
			ds = new MysqlDataSource();
			ds.setUrl(props.getProperty("url"));
			ds.setUser(props.getProperty("usuario"));
			ds.setPassword(props.getProperty("password"));
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return ds;
	}

}
