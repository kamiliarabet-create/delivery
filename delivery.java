public class Delivery {
    private String destination;
    private Double weight;

    public Delivery(String destination, Double weight) {
        this.destination = destination;
        this.weight = weight;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double calculatePrice() {
        return 0.0;
    }

    public static class NormalDelivery extends Delivery {
        private int packageCount;

        public NormalDelivery(String destination, Double weight, int packageCount) {
            super(destination, weight);
            this.packageCount = packageCount;
        }

        public int getPackageCount() {
            return packageCount;
        }

        public void setPackageCount(int packageCount) {
            this.packageCount = packageCount;
        }

        @Override
        public Double calculatePrice() {
            return getWeight() * 100 + getPackageCount() * 50;
        }
    }

    public static class ExpressDelivery extends Delivery {
        private Double distance;

        public ExpressDelivery(String destination, Double weight, Double distance) {
            super(destination, weight);
            this.distance = distance;
        }

        public Double getDistance() {
            return distance;
        }

        public void setDistance(Double distance) {
            this.distance = distance;
        }

        @Override
        public Double calculatePrice() {
            return getWeight() * 200 + getDistance() * 10;
        }
    }
}

class DeliveryTest {
    public static void main(String[] args) {
      Delivery normal = new Delivery.NormalDelivery("Algiers", 5.0, 2);

      Delivery express = new Delivery.ExpressDelivery("Oran", 5.0, 20.0);

     System.out.println(normal.calculatePrice());
     System.out.println(express.calculatePrice());
       
    }
}
