//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int sum = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                sum += i;
            }
        }
//        System.out.printf("Suma brojeva djeljivih s 3: " + sum);

        System.out.printf(String.format("Suma brojeva djeljivih s 3: %d\n", sum));
    }
}