package tests.java.invalid;
public class UndeclaredVariableTest {

    public void display() {
        int count = 10;

        System.out.println(count);
        System.out.println(unknownVariable);
    }
}