// Customer.java
// Holds the details of one customer. Fields are private and accessed
// through getters, which is encapsulation.

public class Customer {

    private String consumerNo;
    private String name;
    private String connectionType;   // "Residential" or "Commercial"
    private int previousReading;
    private int currentReading;

    public Customer(String consumerNo, String name, String connectionType,
                    int previousReading, int currentReading) {
        this.consumerNo = consumerNo;
        this.name = name;
        this.connectionType = connectionType;
        this.previousReading = previousReading;
        this.currentReading = currentReading;
    }

    // units used = difference between the two meter readings
    public int getUnitsConsumed() {
        return currentReading - previousReading;
    }

    public String getConsumerNo()     { return consumerNo; }
    public String getName()           { return name; }
    public String getConnectionType() { return connectionType; }
    public int getPreviousReading()   { return previousReading; }
    public int getCurrentReading()    { return currentReading; }
}
