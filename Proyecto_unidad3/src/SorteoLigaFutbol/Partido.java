package SorteoLigaFutbol;

public class Partido {
	private String equipoLocal;
    private String equipoVisitante;
    
    public Partido(String equipoLocal, String equipoVisitante) {
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
    }
    
    public String getEquipoLocal() { 
        return equipoLocal; 
    }
    
    public String getEquipoVisitante() { 
        return equipoVisitante; 
    }
    
    @Override
    public String toString() {
        return equipoLocal + " vs " + equipoVisitante;
    }
}
