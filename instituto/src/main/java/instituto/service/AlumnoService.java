package instituto.service;

import java.util.Date;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import instituto.dao.AlumnoDAOImplementacion;
import instituto.dto.AlumnoDTO;
import instituto.entity.AlumnoEntity;

public class AlumnoService {
	
	private static AlumnoService instance;
	private AlumnoDAOImplementacion alumnoDAOImplementacion;
	
	
	//Patron singleton.
	private AlumnoService(DataSource ds) {
		super();
		this.alumnoDAOImplementacion = AlumnoDAOImplementacion.getInstance(ds);
	
	}
	
	
	public static AlumnoService getInstance(DataSource ds) {	
		if (instance == null) {
			instance = new AlumnoService(ds);
		}
		
		return instance;
	}
	
	
	//Metodo para crear un alumno llamando al AlumnoDaoImplementacion
	public AlumnoDTO crearAlumno(AlumnoDTO alumnoDTO) {
		//usamos la variable alumnoDaoImplementacion para llamar a los metodos para actualizar en la base de datos.
		//Como los metodos requieren una entidad, usamos el metodo mapearDTOAEntidad pasandole el dto que nos den desde el main
		alumnoDAOImplementacion.crearAlumno(mapearDTOAEntidad(alumnoDTO));
		
		
		//Devolvemos el mismo alumno que nos han dado. 
		return alumnoDTO;
	}
	
	public AlumnoDTO obtenerAlumnoPorId(String id) {
		//Creamos una nueva entidad de alumno, para almacenar el alumno recibido por el DAO. 
		AlumnoEntity alumno = alumnoDAOImplementacion.obtenerAlumnoPorId(id);
			
		//Comprobamos que el alumno no sea null (que no hayamos obtenido ningun valor) y en caso de no serlo devolvemos la entidad Mapeada a DTO
		if (alumno != null) {			
			return mapearEntidadDto(alumno);			
		}
		
		return null;
		
	}
	
	public List<AlumnoDTO> obtenerTodosLosAlumnos(){
		
		//Creamos una lista de alumnos DTO vacia
		List<AlumnoDTO> listaAlumnos = new ArrayList<>();
		//Creamos una lista de AlumnosEntity para recibir los datos DAO
		List<AlumnoEntity> alumnosObtenidos = alumnoDAOImplementacion.obtenerTodosLosAlumnos();
		
		//Con un for recorremos la lista de alumnos que obtuvimos del dao
		for (AlumnoEntity a : alumnosObtenidos) {
			//luego, añadimos cada entidad a la lista de DTO mapeandola primero
			listaAlumnos.add(mapearEntidadDto(a));
		}
		
		//Devolvemos la lista de alumnos 
		return listaAlumnos;
		
	}
	
	public AlumnoDTO actualizarAlumno(String id, AlumnoDTO alumnoDTO) {
		//Le asignamos el id al alumnoDTO
		alumnoDTO.setIdAlumno(id);

		//Le mandamos al DAO el alumno mapeado a entidad para que haga la actualizacion 
		alumnoDAOImplementacion.actualizarAlumno(mapearDTOAEntidad(alumnoDTO));
				
		//Devolvemos el mismo alumnoDTO
		return alumnoDTO;
		
	}
	

	public boolean eliminarAlumno(String id) {
		//le pasamos al DAO el id del alumno a eliminar
		alumnoDAOImplementacion.eliminarAlumno(id);
		
		return true;
	}
	
	//Clase para mapear los objetos de tipo DTO a objetos de tipo Entidad
	private AlumnoEntity mapearDTOAEntidad(AlumnoDTO alumnoDTO) {
		
		AlumnoEntity alumno = new AlumnoEntity();
		
		alumno.setCodAlumno(alumnoDTO.getIdAlumno());
		alumno.setNombreAlumno(alumnoDTO.getNombreAlumno());
		alumno.setApellidosAlumno(alumnoDTO.getApellidosAlumno());
		alumno.setFechaNacimiento(convertirEdadAFecha(alumnoDTO.getEdad()));
		alumno.setGrupo(alumnoDTO.getGrupo());
		
		return alumno;
		
		
	}
	
	//Clase para mapear los objetos de tipo ENTITY a objetos de tipo DTO
	private AlumnoDTO mapearEntidadDto(AlumnoEntity alumno) {
		AlumnoDTO dto = new AlumnoDTO();
		
		dto.setIdAlumno(alumno.getCodAlumno());
		dto.setNombreAlumno(alumno.getNombreAlumno());
		dto.setApellidosAlumno(alumno.getApellidosAlumno());
		dto.setEdad(calcularEdad(alumno.getFechaNacimiento()));
		dto.setGrupo(alumno.getGrupo());
		
		return dto;
		
	}
	
	 // Método para calcular la edad a partir de la fecha de nacimiento
    private int calcularEdad(Date fechaNacimiento) {
        LocalDate nacimiento = new java.util.Date(fechaNacimiento.getTime()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        return Period.between(nacimiento, LocalDate.now()).getYears();
    }

    // Método para convertir la edad en una fecha de nacimiento aproximada
    private java.util.Date convertirEdadAFecha(int edad) {
        LocalDate fechaNacimiento = LocalDate.now().minusYears(edad);
        return Date.from(fechaNacimiento.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
	

}
