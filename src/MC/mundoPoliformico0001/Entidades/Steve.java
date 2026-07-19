package MC.mundoPoliformico0001.Entidades;

// Su tiempo de juego aumenta cada vez que inicia un nuevo dia

import MC.mundoPoliformico0001.TiposDeObjetos.TipoEntidad;

public class Steve extends Mob {
    private int diasJugados = 0;

    public Steve(int id) {
        super(id, 1000, 99);
    }


    @Override
    public TipoEntidad getTipoEntidad() {
        return TipoEntidad.STEVE;
    }


    @Override
    public boolean puedenCombatir(Entidad contrincante) {
        if (contrincante.getTipoEntidad().equals(TipoEntidad.ZOMBIE) || contrincante.getTipoEntidad().equals(TipoEntidad.SKELETON)) {
            return true;
        }
        return false;
    }

    @Override
    public void combate(Entidad contrincante) {
        if (contrincante != null) {
            contrincante.setVida(contrincante.getVida() - getDamage());
            System.out.println(getTipoEntidad() + " ha");
            // Muy necesario porque dependiendo del orden del HashMap hay enemigos que pueden quedar vivos en numeros negativos
            contrincante.keepAliveOrKill();
        } else {
            System.out.println("No se ha podido combatir con " + null);
        }
    }


    @Override
    public void update() {
        if (getMundo().getCielo().getRelojDeTicks() == 0) {
            diasJugados++;
        }
        checkearCombate();
        keepAliveOrKill();
    }

    @Override
    public String toString() {
        return "| Id: " + getId() + " | Tipo: " + getTipoEntidad() + " | Vida: " + getVida() + " | Dias jugados: " + diasJugados + " | Ticks de vida: " + getTicksDeVida() + " | ";
    }
}
