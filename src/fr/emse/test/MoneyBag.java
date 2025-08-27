package fr.emse.test;

import java.util.Vector;
import java.util.Comparator;

public class MoneyBag implements IMoney {
    private Vector<Money> fMonies = new Vector<>();

    // Constructeurs
    public MoneyBag(Money m1, Money m2) {
        appendMoney(m1);
        appendMoney(m2);
    }

    public MoneyBag(Money[] bag) {
        for (Money m : bag) {
            appendMoney(m);
        }
    }

    // Ajouter un Money au bag (ignorer les montants nuls)
    private void appendMoney(Money m) {
        if (m.amount() == 0) return; // ignorer les montants nuls

        for (int i = 0; i < fMonies.size(); i++) {
            Money current = fMonies.get(i);
            if (current.currency().equals(m.currency())) {
                fMonies.set(i, new Money(current.amount() + m.amount(), m.currency()));
                return;
            }
        }
        fMonies.add(m);
    }

    // Fusionner deux MoneyBag
    private void merge(MoneyBag other) {
        for (Money m : other.fMonies) {
            appendMoney(m);
        }
    }

    // --- Implémentation de IMoney ---

    @Override
    public IMoney add(IMoney m) {
        return m.addMoneyBag(this).simplify();
    }

    @Override
    public IMoney addMoney(Money m) {
        MoneyBag result = new MoneyBag(new Money[]{m});
        result.merge(this);
        return result.simplify();
    }

    @Override
    public IMoney addMoneyBag(MoneyBag s) {
        MoneyBag result = new MoneyBag(new Money[]{});
        result.merge(this);
        result.merge(s);
        return result.simplify();
    }

    @Override
    public IMoney simplify() {
        // Supprimer les Money à montant 0
        fMonies.removeIf(m -> m.amount() == 0);

        // Trier pour un affichage cohérent
        fMonies.sort(Comparator.comparing(Money::currency));

        // Si un seul élément reste, retourner ce Money
        if (fMonies.size() == 1) {
            return fMonies.get(0);
        }
        return this;
    }

    // --- equals et toString ---

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof MoneyBag)) return false;
        MoneyBag other = (MoneyBag) obj;

        if (fMonies.size() != other.fMonies.size()) return false;

        // Vérifier que tous les Money sont présents, peu importe l’ordre
        for (Money m : fMonies) {
            if (!other.fMonies.contains(m)) return false;
        }

        return true;
    }

    @Override
    public String toString() {
        return fMonies.toString();
    }
}
