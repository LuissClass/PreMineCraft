package MC.mundoPoliformico0001.Entidades;

// Si lo tiene Steve nunca desaparece.
// Si esta en el suelo desaparece despues de 5 ticks

import MC.mundoPoliformico0001.TiposDeObjetos.TipoEntidad;

public class Item extends Entidad {
    private final int vida = 10;
    private final int damage = vida / 5;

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
        keepAliveOrKill();
    }
}
