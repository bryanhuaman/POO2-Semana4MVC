package Semana04Builder;

public class PersonajeBuilder {
    private String nombre;
    private String arma;
    private String armadura;
    private String habilidadEspecial;

    public PersonajeBuilder setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public PersonajeBuilder setArma(String arma) {
        this.arma = arma;
        return this;
    }

    public PersonajeBuilder setArmadura(String armadura) {
        this.armadura = armadura;
        return this;
    }

    public PersonajeBuilder setHabilidadEspecial(String habilidadEspecial) {
        this.habilidadEspecial = habilidadEspecial;
        return this;
    }

    public String getNombre() {
        return nombre;
    }

    public String getArma() {
        return arma;
    }

    public String getArmadura() {
        return armadura;
    }

    public String getHabilidadEspecial() {
        return habilidadEspecial;
    }

    public Personaje build() {
        return Personaje.crearDesdeBuilder(this);
    }
}
