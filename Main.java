import java.util.Scanner;
class Main {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    int cont = 0;
    String x = "urmom";
    int tempNumb = 0;
    String[] z = new String[2048];
    
    while (cont == 0){
      System.out.println("\nEnter a item: ");
      z[tempNumb] = in.nextLine();

      tempNumb += 1;

      System.out.println("\nDo you want to enter another item? (y/n)");
      x = in.nextLine();
      if (x.equals("n")){
        cont = 1;
      }
    }
    int randomNum = (int)(Math.random() * tempNumb);
    System.out.println("\nWhat item you should have: " + z[randomNum]);
  }
}