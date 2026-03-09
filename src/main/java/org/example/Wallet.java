package org.example;
import java.util.ArrayList;
import java.util.List;

public class Wallet {
    private Owner owner;
    private List<Card> cards;
    private List<Integer> cashList;

    public Wallet() {
        this.cards = new ArrayList<>();
        this.cashList = new ArrayList<>();
    }

    public static class Card {
        private String cardName;

        public Card(String cardName) {
            this.cardName = cardName;
        }

        public String getCardName() {
            return cardName;
        }
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }
    public Owner getOwner() {
        return owner;
    }

    public void addCard(Card card) {
        cards.add(card);
    }
    public void removeCard(Card card) {
        if (!cards.contains(card)) {
            throw new IllegalArgumentException("Card tidak ditemukan");
        }
        cards.remove(card);
    }
    public List<Card> getCards() {
        return cards;
    }

    public void addCash(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Nominal harus lebih dari 0");
        }
        cashList.add(amount);
    }

    public void withdrawCash(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Jumlah penarikan tidak valid");
        }
        if (getTotalCash() < amount) {
            throw new InsufficientFundsException("Saldo tidak mencukupi");
        }
        int remainingBalance = getTotalCash() - amount;
        cashList.clear();

        if (remainingBalance > 0) {
            cashList.add(remainingBalance);
        }
    }
    public int getTotalCash() {
        return cashList.stream().mapToInt(Integer::intValue).sum();
    }

    public List<Integer> getCashList() {
        return cashList;
    }
}
