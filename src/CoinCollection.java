public class CoinCollection {

    private String ownerName;
    private int numberOfCoins;
    private double collectionValue;

    public CoinCollection(String ownerName, int numberOfCoins, double collectionValue) {
        this.ownerName = ownerName;
        this.numberOfCoins = numberOfCoins;
        this.collectionValue = collectionValue;
    }

    public void showCollectionInfo() {
        System.out.println("Власник: " + ownerName);
        System.out.println("Кількість монет: " + numberOfCoins);
        System.out.println("Вартість колекції: " + collectionValue);
    }
}
