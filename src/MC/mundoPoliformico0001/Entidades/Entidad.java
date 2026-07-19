package MC.mundoPoliformico0001.Entidades;

import MC.mundoPoliformico0001.Mundo;
import MC.mundoPoliformico0001.TiposDeObjetos.TipoEntidad;

public class Entidad implements IEntidad{
    private int ticksDeVida = 0;
    private int vida;
    Mundo mundo;
    TipoEntidad tipoEntidad;
    private final int id;
    int damage;


    Entidad(int id, int vida, int damage) {
        this.vida = vida;
        this.id = id;
        this.damage = damage;
    }

    public void update() {
        aumentarTicksDeVida();
        keepAliveOrKill();
    }

    public void aumentarTicksDeVida() {
        this.ticksDeVida += 1;
    }

    public void keepAliveOrKill() {
        if (vida <= 0) {
            getMundo().addEntidadesToKill(this);
        } else {
            aumentarTicksDeVida();
        }
    }

    public void checkearCombate() {
        //Verificar si this.Entidad combate o no combate con cualquier otra Entidad en Mundo.
        for (Entidad entidad: mundo.getEntidadesTotales()) {
            if (puedenCombatir(entidad)) {
                combate(entidad);
            }
        }
    }

    public boolean puedenCombatir(Entidad contrincante) {
        return false;
    }

    public int getDamage() {
        return damage;
    }

    public void combate(Entidad contrincante) {

    }

    public void addMundo(Mundo mundo) {
        this.mundo = mundo;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getVida() {
        return vida;
    }

    public void removeMundo() {
        mundo = null;
    }

    public Mundo getMundo() {
        return mundo;
    }

    public TipoEntidad getTipoEntidad() {
        return tipoEntidad;
    }

    public int getId() {
        return id;
    }

    public int getTicksDeVida() {
        return ticksDeVida;
    }

    @Override
    public String toString() {
        return "| Id: " + id + " | Tipo: " + this.getTipoEntidad() + " | Vida:" + vida + " | Ticks de vida: " + ticksDeVida + " | ";
    }
}
