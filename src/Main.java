public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        int index = service.calculate(64, 1.84);
        System.out.println("Индекс тела: " + index);
    }
}
