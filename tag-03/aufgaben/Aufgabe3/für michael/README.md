# Nachbearbeitung des Temperaturrechners

Die ersten zehn JUnit-Testfälle prüfen beide Umrechnungsrichtungen, unter anderem am Gefrierpunkt, am Siedepunkt und bei −40 Grad. Alle zehn waren mit dem ursprünglichen Code grün.

Zwei weitere Tests mit sehr grossen Zahlen schlugen zuerst fehl. Zum Beispiel ergaben `9e307` Grad Celsius bei der Umrechnung `Infinity`, obwohl das Ergebnis `1.62e308` Grad Fahrenheit als `double` darstellbar ist. Die Multiplikation mit 9 lief über, bevor Java durch 5 teilte.

Beide Methoden berechnen jetzt zuerst den Umrechnungsfaktor. Nach der Änderung bestanden alle zwölf Testfälle. Mit `mvn test` lassen sie sich in diesem Ordner erneut ausführen.
