package mc.mundoPoliformico0001;

// Pasa del dia a la noche y vice versa
// El dia dura 16 ticks y la noche 8 ticks

import mc.mundoPoliformico0001.tiposDeObjetos.EstadoClima;

public class Cielo {
    int relojDeTicks = 7;

    void update() {
        relojDeTicks = ++relojDeTicks % 24;
    }

    public EstadoClima getEstado() {
        if (relojDeTicks >= 7 && relojDeTicks <= 23) {
            return EstadoClima.DIA;
        } else return EstadoClima.NOCHE;
    }

    public int getRelojDeTicks() {
        return relojDeTicks;
    }

    public void setRelojDeTicks(int relojDeTicks) {
        this.relojDeTicks = relojDeTicks;
    }
}

