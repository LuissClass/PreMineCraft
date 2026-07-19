package mc.mundoPoliformico0001.entidades;

// Si es de dia se muere instantaneamente

import mc.mundoPoliformico0001.tiposDeObjetos.TipoEntidad;

public class Esqueleto extends Hostil {


    public Esqueleto(int id) {
        super(id, 50, 70, 50);
    }

    @Override
    public TipoEntidad getTipoEntidad() {
        return TipoEntidad.SKELETON;
    }

}
