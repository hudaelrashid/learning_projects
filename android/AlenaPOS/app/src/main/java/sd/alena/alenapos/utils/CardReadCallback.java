package sd.alena.alenapos.utils;

public interface CardReadCallback {
    void onCardRead(CardData data);
    void onError(int errorCode);
}
