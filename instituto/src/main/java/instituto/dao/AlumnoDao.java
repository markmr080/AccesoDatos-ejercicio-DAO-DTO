package instituto.dao;

import java.util.List;

import instituto.entity.AlumnoEntity;

public interface AlumnoDao {
	
	public void crearAlumno(AlumnoEntity alumno);
	public AlumnoEntity obtenerAlumnoPorId(String id);
	public List<AlumnoEntity> obtenerTodosLosAlumnos();
	public void actualizarAlumno(AlumnoEntity alumno);
	public void eliminarAlumno(String id);
	

}
