package mc.mundoPoliformico0001.entidades;

import mc.mundoPoliformico0001.tiposDeObjetos.TipoEntidad;

public class Zombie extends Hostil {

    public Zombie(int id) {
        super(id, 200, 45, 100);
    }

    @Override
    public TipoEntidad getTipoEntidad() {
        return TipoEntidad.ZOMBIE;
    }


}
