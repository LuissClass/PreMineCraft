package mc.mundoPoliformico0001.entidades;

import mc.mundoPoliformico0001.Mundo;
import mc.mundoPoliformico0001.tiposDeObjetos.TipoEntidad;

public interface IEntidad {
    void update();
    void aumentarTicksDeVida();
    boolean keepAlive() ;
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
