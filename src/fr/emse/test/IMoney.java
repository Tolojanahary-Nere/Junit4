package fr.emse.test;

public interface IMoney {
    IMoney add(IMoney aMoney);

    // double-dispatch
    IMoney addMoney(Money m);
    IMoney addMoneyBag(MoneyBag s);

    // simplification commune
    IMoney simplify();
}
