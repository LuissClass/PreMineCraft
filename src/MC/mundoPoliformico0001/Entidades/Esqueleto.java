package MC.mundoPoliformico0001.Entidades;

// Si es de dia se muere instantaneamente

import MC.mundoPoliformico0001.TiposDeObjetos.EstadoClima;
import MC.mundoPoliformico0001.TiposDeObjetos.TipoEntidad;

public class Esqueleto extends Mob {


    public Esqueleto(int id) {
        super(id, 50, 70);
    }

    @Override
    public TipoEntidad getTipoEntidad() {
        return TipoEntidad.SKELETON;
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
    public boolean puedenCombatir(Entidad contrincante) {
        if (contrincante.getTipoEntidad().equals(TipoEntidad.STEVE)) {
            return true;
        }
        return false;
    }


    @Override
    public void update() {
        if (getMundo().getCielo().getEstado().equals(EstadoClima.DIA)) {
            setVida(0);
        }
        checkearCombate();
        keepAliveOrKill();
    }


}
