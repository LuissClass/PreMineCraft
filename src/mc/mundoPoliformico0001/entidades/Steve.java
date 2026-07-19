package mc.mundoPoliformico0001.entidades;

// Su tiempo de juego aumenta cada vez que inicia un nuevo dia

import mc.mundoPoliformico0001.tiposDeObjetos.TipoEntidad;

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
        if (contrincanteActual == null) {
            if (contrincante.getTipoEntidad().equals(TipoEntidad.ZOMBIE) || contrincante.getTipoEntidad().equals(TipoEntidad.SKELETON)) {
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

            // Muy necesario porque dependiendo del orden del HashMap hay enemigos que pueden quedar vivos en numeros negativos

            if (!contrincanteActual.keepAlive()) {
                contrincanteActual = null;
            }

        } else {
            System.out.println("No se ha podido combatir con " + null);
        }
    }


    @Override
    public void update() {
        if (keepAlive()) {
            if (getMundo().getCielo().getRelojDeTicks() == 0) {
                diasJugados++;
            }

            aumentarTicksDeVida();
            checkearCombate();
        } else {
            getMundo().addEntidadesToKill(this);
        }
    }

    @Override
    public String toString() {
        return "| Id: " + getId() + " | Tipo: " + getTipoEntidad() + " | Vida: " + getVida() + " | Dias jugados: " + diasJugados + " | Ticks de vida: " + getTicksDeVida() + " | ";
    }
}
