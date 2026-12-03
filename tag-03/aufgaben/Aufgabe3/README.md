# Aufgabe3 – Onlineshop

Schreibe mit JUnit 5 eigene Tests für `OnlineShop`. Starte sie mit `mvn test`.

## `calculatePrice(double price, int quantity, double discount)`

- Multipliziere den Stückpreis mit der Menge und ziehe den Rabatt in Prozent ab.
- Gültig sind Preise ab CHF 0, Mengen ab 1 und Rabatte von 0 bis 100 Prozent.

## `calculateShipping(double orderValue, boolean express)`

- Normalversand (`false`) kostet CHF 5 und ist ab CHF 100 gratis.
- Expressversand (`true`) kostet bei jedem gültigen Bestellwert CHF 15.
- Bestellwerte ab CHF 0 sind gültig.

Beide Methoden runden das Ergebnis auf zwei Nachkommastellen. Bei ungültigen Eingaben werfen sie eine `IllegalArgumentException`.
