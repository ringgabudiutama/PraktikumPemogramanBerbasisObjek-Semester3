public class EncapTest
{
   public static void main(String args[])
   {
      EncapDemo encap = new EncapDemo();
      encap.setName("James");

      encap.setAge(35);   // di atas batas maksimal -> dibulatkan jadi 30
      System.out.println("Name : " + encap.getName());
      System.out.println("Age (input 35) : " + encap.getAge());

      encap.setAge(10);   // di bawah batas minimal -> dibulatkan jadi 18
      System.out.println("Age (input 10) : " + encap.getAge());

      encap.setAge(25);   // dalam rentang normal -> tetap 25
      System.out.println("Age (input 25) : " + encap.getAge());
   }
}
