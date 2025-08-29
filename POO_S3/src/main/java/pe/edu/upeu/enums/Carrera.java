package pe.edu.upeu.enums;
enum FACULTAD{
    FIA,
    FCE,
    FACIHED,
    FSC
}
public enum Carrera {
    Sistemas(FACULTAD.FIA),
    Civil(FACULTAD.FIA),
    Ambiental(FACULTAD.FIA),
    Arquitectura(FACULTAD.FIA),
    Administracion(FACULTAD.FCE),
    Contabilidad(FACULTAD.FSC)
    ;
    FACULTAD facultad;
    Carrera(FACULTAD facultad){
        this.facultad=facultad;
    }
}
