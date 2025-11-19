public class BmiService {
    public int calculate(double weightKG, double heightM) {
        // massa(kg) = масса в кг
        // height(M) = рост в метрах
        double index;
        index = weightKG / (heightM * heightM);
        return (int) index;
    }
}
