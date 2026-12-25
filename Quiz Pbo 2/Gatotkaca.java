public class Gatotkaca extends Hero {
public int speed;

public Gatotkaca(String nama, int speed) {
super(nama);
this.speed = speed;
    }

@Override
public void attack(KillAble ka) {
    ka.dead();
System.out.println(" Oleh " + nama);}
}
