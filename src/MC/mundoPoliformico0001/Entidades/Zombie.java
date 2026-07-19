package MC.mundoPoliformico0001.Entidades;

import MC.mundoPoliformico0001.TiposDeObjetos.EstadoClima;
import MC.mundoPoliformico0001.TiposDeObjetos.TipoEntidad;

public class Zombie extends Mob {
    private final int vida = 200;
    private final int sunDamage = vida / 2;

    public Zombie(int id) {
        super(id, 200, 45);
    }

    void atacar() {
    }

    @Override
    public TipoEntidad getTipoEntidad() {
        return TipoEntidad.ZOMBIE;
    }

    @Override
    public boolean puedenCombatir(Entidad contrincante) {
        if (contrincante.getTipoEntidad().equals(TipoEntidad.STEVE)) {
            return true;
        }
        return false;
    }

    @Override
    public void combate(Entidad contrincante) {
        if (contrincante != null) {
            contrincante.setVida(contrincante.getVida() - getDamage());
            contrincante.keepAliveOrKill();
        } else {
            System.out.println("No se ha podido combatir con " + null);
        }
    }

    @Override
    public void update() {
        if (getMundo().getCielo().getEstado().equals(EstadoClima.DIA)) {
            setVida(getVida() - sunDamage);
        }
        checkearCombate();
        keepAliveOrKill();
    }
}
