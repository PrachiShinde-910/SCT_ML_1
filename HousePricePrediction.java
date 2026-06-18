import java.util.Scanner;

public class HousePricePrediction {

    public static void main(String[] args) {

        // Training data
        double[][] X = {
                {1200, 2, 1},
                {1500, 3, 2},
                {1800, 3, 2},
                {2400, 4, 3},
                {3000, 4, 3},
                {3500, 5, 4}
        };

        double[] y = { 200000,
                250000,
                300000,
                400000,
                500000,
                650000
        };

        int m = X.length;

        // Parameters
        double b0 = 0;
        double b1 = 0;
        double b2 = 0;
        double b3 = 0;

        double learningRate = 0.00000001;
        int epochs = 100000;

        // Gradient Descent
        for (int epoch = 0; epoch < epochs; epoch++) {

            double db0 = 0;
            double db1 = 0;
            double db2 = 0;
            double db3 = 0;

            for (int i = 0; i < m; i++) {

                double prediction =
                        b0
                        + b1 * X[i][0]
                        + b2 * X[i][1]
                        + b3 * X[i][2];

                double error = prediction - y[i];

                db0 += error;
                db1 += error * X[i][0];
                db2 += error * X[i][1];
                db3 += error * X[i][2];
            }

            b0 -= learningRate * (db0 / m);
            b1 -= learningRate * (db1 / m);
            b2 -= learningRate * (db2 / m);
            b3 -= learningRate * (db3 / m);
        }

        // User input
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter square footage: ");
        double sqft = sc.nextDouble();

        System.out.print("Enter number of bedrooms: ");
        int bedrooms = sc.nextInt();

        System.out.print("Enter number of bathrooms: ");
        int bathrooms = sc.nextInt();

        // Prediction
        double predictedPrice =
                b0
                + b1 * sqft
                + b2 * bedrooms
                + b3 * bathrooms;

        System.out.println("\nPredicted House Price = ₹"
                + String.format("%.2f", predictedPrice));

        sc.close();
    }
}