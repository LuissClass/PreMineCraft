package mc.mundoPoliformico0001.entidades;

import mc.mundoPoliformico0001.tiposDeObjetos.EstadoClima;
import mc.mundoPoliformico0001.tiposDeObjetos.TipoEntidad;

public class Hostil extends Mob{
    private int sunDamage;

    Hostil(int id, int vida, int damage, int sunDamage) {
        super(id, vida, damage);
        this.sunDamage = sunDamage;
    }

    @Override
    public void update() {
        if (keepAlive()) {
            if (getMundo().getCielo().getEstado().equals(EstadoClima.DIA)) {
                setVida(getVida() - sunDamage);
            }

            aumentarTicksDeVida();
            checkearCombate();
        } else {
            getMundo().addEntidadesToKill(this);
        }

    }

    @Override
    public boolean puedenCombatir(Entidad contrincante) {
        if (contrincanteActual == null) {
            if (contrincante.getTipoEntidad().equals(TipoEntidad.STEVE)) {
                contrincanteActual = contrincante;
                return true;
            }
        } else {
            return true;
        }
        return false;
    }

    @Override
    public void combate() {
        if (contrincanteActual != null) {
            contrincanteActual.setVida(contrincanteActual.getVida() - getDamage());
            System.out.println(getTipoEntidad() + " " + getId() + " ha hecho " + getDamage() + " de daño a " + contrincanteActual.getTipoEntidad() + " " + getId());
        } else {
            System.out.println("No se ha podido combatir con " + null);
        }
    }

}
