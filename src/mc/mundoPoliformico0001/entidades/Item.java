package mc.mundoPoliformico0001.entidades;

// Si lo tiene Steve nunca desaparece.
// Si esta en el suelo desaparece despues de 5 ticks

import mc.mundoPoliformico0001.tiposDeObjetos.TipoEntidad;

public class Item extends Entidad {
    private final int vida = 10;
    private final int timeDamage = vida / 5;

    public Item(int id) {
        super(id, 10, 0);
    }


    @Override
    public TipoEntidad getTipoEntidad() {
        return TipoEntidad.ITEM;
    }

    @Override
    public void update() {
        setVida(getVida() - damage);
        keepAlive();
    }
}
