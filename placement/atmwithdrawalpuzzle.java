public class atmwithdrawalpuzzle {
public static void main(String[] args) {
    int amount=1200;
    int fivehundred=amount/500;
    // int hundred=(amount%500)/100;
    int twohundred=(amount%500)/200;
    int hundred=((amount%500)%200)/100;
    int fifty=((amount%100)%100)/50;
    // int ten=((amount%100)%50)/10;

    System.out.println("number of five hundred notes: "+fivehundred);
    System.out.println("number of two hundred notes: "+twohundred);
    System.out.println("number of hundred notes: "+hundred);
    System.out.println("number of fifty notes: "+fifty);
    // System.out.println("number of ten notes: "+ten);
  }
    
}
