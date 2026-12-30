package dev.bwt.coffeetycoon;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class BwtCoffeeSaveData {
    public int saveVersion = 1;
    public double money = 250.0;
    public double reputation = 0.0;
    public int cafeLevel = 1;
    public long totalSales = 0L;
    public Map<String, Integer> inventory = new HashMap<>();
    public Set<String> unlockedUpgrades = new HashSet<>();

    public void addMoney(double amount) {
        money = Math.max(0.0, money + amount);
    }

    public boolean spendMoney(double amount) {
        if (amount < 0.0 || money < amount) return false;
        money -= amount;
        return true;
    }

    public void addReputation(double amount) {
        reputation = Math.max(0.0, Math.min(5.0, reputation + amount));
    }

    public void recordSale(double amount) {
        if (amount <= 0.0) return;
        addMoney(amount);
        totalSales++;
    }
}
