package mx.desarrollo.sauap.entity;

public class UnidadesDeAprendizaje {
  private int id;
  private String unidadAprendizaje;
  private int horasAsignatura;

  public UnidadesDeAprendizaje(int id, String unidadAprendizaje, int horasAsignatura) {
    this.id = id;
    this.unidadAprendizaje = unidadAprendizaje;
    this.horasAsignatura = horasAsignatura;
  }

  public void setID(int id){
    this.id = id;
  }

  public int getID() {
    return id;
  }
  
  public void setUnidadAprendizaje(String unidadAprendizaje){
    this.unidadAprendizaje = unidadAprendizaje;
  }

  public String getUnidadAprendizaje() {
    return unidadAprendizaje;
  }
  
  public void setHorasAsignatura(int horasAsignatura){
    this.horasAsignatura = horasAsignatura;
  }

  public int getHorasAsignatura() {
     return horasAsignatura;
  }

  @Override
  public String toString() {
      return "UnidadesDeAprendizaje{" +
             "id=" + id +
             ", unidadAprendizaje='" + unidadAprendizaje + '\'' +
             ", horasAsignatura=" + horasAsignatura +
             '}';
    }
}
