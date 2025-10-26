import java.util.Random;
public class Task8 {
    public static void main(String[] args) {
        Random rand = new Random();

        System.out.print("Rolls: " + "Die1 Die2 Die3 Die4 Sum\n");
        System.out.print("-----------------------------\n");
        for (int row = 1; row <= 2; row++) {
            int sum = 0;
            System.out.print(row + ":      ");
            for (int col = 1; col <= 5; col++) {
                if(col < 5)
                {

                    int randomNum = rand.nextInt(1, 7);
                    sum += randomNum;
                    System.out.print(randomNum);
                    System.out.print("    ");

                }
                else
                {
                    System.out.print(sum);
                }

            }
            System.out.println("");


        }
    }
}