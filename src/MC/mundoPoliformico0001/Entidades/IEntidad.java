package MC.mundoPoliformico0001.Entidades;

import MC.mundoPoliformico0001.Mundo;
import MC.mundoPoliformico0001.TiposDeObjetos.TipoEntidad;

public interface IEntidad {
    void update();
    void aumentarTicksDeVida();
    void keepAliveOrKill() ;
    void checkearCombate();
    boolean puedenCombatir(Entidad contrincante);
    void combate(Entidad contrincante);
    public int getDamage();
    void addMundo(Mundo mundo);
    public void setVida(int vida);
    public int getVida();
    void removeMundo();
    public Mundo getMundo();
    public TipoEntidad getTipoEntidad();
    public int getId();
    public int getTicksDeVida();

}
