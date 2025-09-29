package Semana04Builder;

public class Semana04Builder {
    public static void main(String[] args) {
        //Creamos un objeto Mago
        Personaje mago = new PersonajeBuilder()
                .setNombre("Merlin")
                .setHabilidadEspecial("Hechizos mágicos")
                .build();
        mago.mostrarInfo();
    }
}
