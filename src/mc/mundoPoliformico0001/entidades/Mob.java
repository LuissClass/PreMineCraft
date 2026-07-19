package mc.mundoPoliformico0001.entidades;

public class Mob extends Entidad{
    IEntidad contrincanteActual = null;

    Mob(int id, int vida, int damage) {
        super(id, vida, damage);
    }

    public void checkearCombate() {
        for (Entidad entidad: mundo.getEntidadesTotales()) {
            // Si todavia no hay un contrincante asignado se ejecuta puedenCombatir para ver si se asigna uno nuevo
            // Tras concretar un ataque se rompe el bucle
            if (contrincanteActual != null || (entidad.keepAlive() && puedenCombatir(entidad))) {
                System.out.println(getTipoEntidad() + " " + getId() + " va a atacar a " + contrincanteActual.getTipoEntidad() + " " + contrincanteActual.getId());
                combate();
                break;
            }
        }
    }

    public boolean puedenCombatir(Entidad contrincante) {
        return false;
    }
}
