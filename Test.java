
public class Test {

    static {
        // load all student data from student.txt
    }

    static void doSomething() {
        System.out.println("1234");
    }

    static void add1ToArr(int[] arr) {
        for (int i = 0; i < arr.length; i++)
            arr[i]++;
    }

    static void add1(int x) {
        x++;
    }

    public static void main(String[] args) {

        int x = 5;

        add1(x);
        System.out.println(x);
        // for (int i : arr)
        // System.out.println(i);

    }
}

abstract class Test2 {
    void show() {

    }
}

interface Movable {
    void moveEast();

    void moveWest();

    void moveNorth();

    void moveSouth();
}

interface SpecialMovable extends Movable {
    void moveNorthEast();

    void moveNorthWest();

    void moveSouthWest();

    void moveSouthEast();
}

class User {
    String name;
    int id;

    static int userCounter = 0;

    void show() {
    }

    void show(int x) {
    }
}

class Student extends User {
    int show(int x, int y, int z) {
        return 1;
    }

    void show(int x, int y) {
    }
}
