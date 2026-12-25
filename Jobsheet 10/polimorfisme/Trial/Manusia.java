public class Manusia
{
    public void MakanBuah(Buah x)
    {
        // Object casting (downcasting) sesuai tipe objek sebenarnya
        if (x instanceof Pisang)
        {
            System.out.println("Pisang dikupas terlebih dahulu");
            Pisang p = (Pisang) x;
            p.TampilkanKulit();
        }
        else if (x instanceof Apel)
        {
            System.out.println("Apel dicuci terlebih dahulu");
            Apel a = (Apel) x;
            a.TampilkanBiji();
        }
        else if (x instanceof Durian)
        {
            System.out.println("Durian dibelah terlebih dahulu");
            Durian d = (Durian) x;
            d.TampilkanDuri();
        }

        System.out.println("Rasanya " + x.Rasa);
        System.out.println("Kadar air " + x.KadarAir);
    }
}
