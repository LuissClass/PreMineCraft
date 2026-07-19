package mc.mundoPoliformico0001.entidades;

import mc.mundoPoliformico0001.Mundo;
import mc.mundoPoliformico0001.tiposDeObjetos.TipoEntidad;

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
        if (keepAlive()) {
            aumentarTicksDeVida();
        } else {
            getMundo().addEntidadesToKill(this);
        }
    }

    public void aumentarTicksDeVida() {
        this.ticksDeVida += 1;
    }

    public boolean keepAlive() {
        if (vida <= 0) {
            return false;
        } else {
            return true;
        }
    }



    public int getDamage() {
        return damage;
    }

    public void combate() {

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
