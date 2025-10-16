import java.util.Scanner;

class Creat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Box cube = new Box(sc.nextDouble());
        System.out.println("cube"+cube.getBoxDimension());
        Box defInitedBox = new Box();
        System.out.println("def inited Box "+ defInitedBox.getBoxDimension());
        sc.close();
    }

}