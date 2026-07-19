package mc.mundoPoliformico0001;

import mc.mundoPoliformico0001.entidades.*;

import java.util.*;

public class Mundo {
    private int ticksGlobales = 0;
    private final Cielo cielo = new Cielo();
    private final Set<Entidad> entidadesTotales = new HashSet<>();
    private final Set<Entidad> entidadesToKill = new HashSet<>();
    private static final Scanner INPUT = new Scanner(System.in);

    void commit() {
        killEntidades();
    }

    void update() {
        ticksGlobales++;
        cielo.update();

        for (Entidad entidad : entidadesTotales) {
            entidad.update();
        }
    }

    void render() {
        StringBuilder sb = new StringBuilder();
        sb.append("Hora en ticks: " + cielo.getRelojDeTicks() + "\n"
                + "Ticks globlaes: " + ticksGlobales + "\n"
                + "Entidades vivas: \n");
        for (Entidad entidad : entidadesTotales) {
            sb.append("\tEntidad -> " + entidad + "\n");
        }
        System.out.println(sb);
    }

    void addEntidad(Entidad entidad) {
        entidadesTotales.add(entidad);
        entidad.addMundo(this);
    }


    void killEntidades() {
        if (!entidadesToKill.isEmpty()) {
            entidadesTotales.removeAll(entidadesToKill);
            for (Entidad entidad : entidadesToKill) {
                entidad.removeMundo();
                System.out.println("Ha muerto " + entidad.getTipoEntidad() + " con id: " + entidad.getId());
            }
        }
        entidadesToKill.clear();
    }



    public void addEntidadesToKill(Entidad entidad) {
        entidadesToKill.add(entidad);
    }

    public Cielo getCielo() {
        return cielo;
    }

    public Set<Entidad> getEntidadesTotales() {
        return entidadesTotales;
    }

    public void cambiarHora(int tick) {
        cielo.setRelojDeTicks(tick);
    }

    void spawnearEntidadesIniciales() {
        int res;
        int id = 1;

        while (true) {
            System.out.println("¿Qué tipo de entidad deseas crear, Steve ('1'), Skeleton ('2'), Zombie ('3'), Item ('4'). Para finalizar: '-1'? ");
            res = INPUT.nextInt();

            if (res > 0 && res < 5) {
                switch (res) {
                    case 1:
                        addEntidad(new Steve(id));
                        break;
                    case 2:
                        addEntidad(new Esqueleto(id));
                        break;
                    case 3:
                        addEntidad(new Zombie(id));
                        break;
                    case 4:
                        addEntidad(new LanaOveja(id));
                        break;
                }
                id++;
            } else if (res == -1) {
                break;
            } else {
                System.out.println("ERROR: Ese no es un valor valido.");
            }
            render();
        }
    }
}
