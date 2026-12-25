public class CaptainIndonesia extends Hero {
public int level;

public CaptainIndonesia(String nama, int level) {
super(nama);
this.level = level;}

@Override
public void attack(KillAble ka) {
    ka.dead();
System.out.println(" Oleh " + nama);}
}
