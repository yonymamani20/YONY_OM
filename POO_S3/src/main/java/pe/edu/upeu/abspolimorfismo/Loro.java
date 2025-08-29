package pe.edu.upeu.abspolimorfismo;

public class Loro extends Animal{
    private String loro="aver";
    @Override
    public void emitirSonido(){
        System.out.println("Hey no te duermas");
    }

    @Override
    public void dormir() {
        super.dormir();
        System.out.println(super.tipo);
        System.out.println(this.tipo);
        System.out.println("No molestar zzz.zzz...");
    }
}
