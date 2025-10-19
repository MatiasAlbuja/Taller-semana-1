public class Cliente  {
    private String cedula;
    private int total;
    private String pelicula;
    private int entradas;

    public Cliente(String cedula, int total, String pelicula, int entradas) {
        this.cedula = cedula;
        this.total = total;
        this.pelicula = pelicula;
        this.entradas = entradas;
    }

    public String getCedula() {
        return cedula;
    }

    public int getTotal() {
        return total;
    }

    public String getPelicula() {
        return pelicula;
    }

    public int getEntradas() {
        return entradas;
    }

    @Override
    public String toString() {
        return
                "cedula :" + cedula + '\'' +
                ", total : " + total +
                ", pelicula : " + pelicula + '\'' +
                ", entradas : " + entradas + '\n'
                ;
    }



}
