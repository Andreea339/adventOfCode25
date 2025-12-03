import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class day1 {

    static long sumOf0 = 0;

    public static void main(String[] args) {

        try {
            File myPuzzle = new File("C:\\Users\\straw\\Documents\\adventOfCode25\\src\\src\\bigPuzzle");

            Scanner scanner = new Scanner(myPuzzle);

            int position = 50;

            System.out.println("The dial starts by pointing at " + position);


            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                char direction = line.charAt(0);
                int steps = Integer.parseInt(line.substring(1));

                if (direction == 'R') {
                    position = rotateRight(position, steps);
                    System.out.println("The dial is rotated R" + steps + " to point at " + position);
                } else {
                    position = rotateLeft(position, steps);
                    System.out.println("The dial is rotated L" + steps + " to point " + position);
                }

            }
            System.out.println("The password is: " + sumOf0);
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error! File not found!");
        }

    }


    public static int rotateRight(int start, int steps) {

        int currentPosition = start;
        for (int i = 0; i < steps; i++) {
            currentPosition = (currentPosition + 1) % 100;
            if (currentPosition == 0) sumOf0++;
        }

        return currentPosition;
    }


    public static int rotateLeft(int start, int steps) {

        int currentPosition = start;
        for (int i = 0; i < steps; i++) {
            currentPosition = (currentPosition - 1 +100) % 100;
            if (currentPosition == 0) sumOf0++;
        }
        return currentPosition;
    }


}
