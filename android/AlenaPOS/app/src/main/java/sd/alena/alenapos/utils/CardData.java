package sd.alena.alenapos.utils;

public class CardData {
    public final String cardNumber;
    public final String expiryDate;
    public final String track2;

    public CardData(String cardNumber, String expiryDate, String track2) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.track2 = track2;
    }
}
