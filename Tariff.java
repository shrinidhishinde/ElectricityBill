// Tariff.java
// Abstract base class for a tariff. Each connection type has its own
// slab rates, so the subclasses override getSlabRates() and getFixedCharge().
// This shows abstraction, inheritance and polymorphism.

public abstract class Tariff {

    public static final double DUTY_PERCENT = 16.0;   // electricity duty on energy charge

    // each row: {upper limit of slab, rate per unit}
    public abstract double[][] getSlabRates();

    public abstract double getFixedCharge();

    // goes slab by slab and adds the cost of units falling in each slab
    public double calculateEnergyCharge(int units) {
        double total = 0;
        int lowerLimit = 0;

        for (double[] slab : getSlabRates()) {
            int upperLimit = (int) slab[0];
            double rate = slab[1];

            if (units > lowerLimit) {
                int unitsInSlab = Math.min(units, upperLimit) - lowerLimit;
                total += unitsInSlab * rate;
            }
            lowerLimit = upperLimit;
        }
        return total;
    }

    public double calculateDuty(double energyCharge) {
        return energyCharge * DUTY_PERCENT / 100;
    }

    // factory method: returns the right tariff object for the selected type
    public static Tariff forType(String connectionType) {
        if (connectionType.equals("Commercial")) {
            return new CommercialTariff();
        }
        return new ResidentialTariff();
    }
}

class ResidentialTariff extends Tariff {

    @Override
    public double[][] getSlabRates() {
        return new double[][] {
            {100, 3.50},
            {300, 7.00},
            {500, 10.00},
            {Integer.MAX_VALUE, 12.00}
        };
    }

    @Override
    public double getFixedCharge() {
        return 120;
    }
}

class CommercialTariff extends Tariff {

    @Override
    public double[][] getSlabRates() {
        return new double[][] {
            {200, 8.00},
            {500, 11.00},
            {Integer.MAX_VALUE, 14.00}
        };
    }

    @Override
    public double getFixedCharge() {
        return 400;
    }
}
