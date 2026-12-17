# Modul 450 – Applikationen Testen

| | |
| --- | --- |
| Name | Michael Eaton |
| Schule | Technische Berufsschule Zürich (TBZ) |
| Klasse | AP24c |
| Modul | 450 – Applikationen Testen |

Ich bin Schüler an der Technischen Berufsschule Zürich (TBZ) und absolviere das Modul 450 – Applikationen Testen. In diesem Repository dokumentiere ich meine Arbeiten, Übungen, Lösungen und Hausaufgaben während des Moduls.

## Inhaltsverzeichnis

| Tag | Datum | Ordner |
| --- | --- | --- |
| 01 | 12.11.2026 | [tag-01](./tag-01/) |
| 02 | 26.11.2026 | [tag-02](./tag-02/) |
| 03 | 03.12.2026 | [tag-03](./tag-03/) |
| 04 | 10.12.2026 | [tag-04](./tag-04/) |
| 05 | 17.12.2026 | [tag-05](./tag-05/) |
| 06 | 07.01.2027 | [tag-06](./tag-06/) |
| 07 | 14.01.2027 | [tag-07](./tag-07/) |
| 08 | 21.01.2027 | [tag-08](./tag-08/) |
| 09 | 28.01.2027 | [tag-09](./tag-09/) |

Der 19.11.2026 ist unterrichtsfrei. Für diesen Tag gibt es Hausaufgaben.

## Ordnerstruktur

- `aufgaben` enthält die Aufgabenstellungen und Übungen aus dem Unterricht.
- `hausaufgaben` enthält die Aufgaben für zu Hause und meine Bearbeitungen.

## Tag 2

### Aufgaben

- [Übung 1 – Rabattlogik und Softwaretests](./tag-02/aufgaben/%C3%9Cbung%201/): Rabattstufen in C# implementieren und mit Äquivalenzklassenanalyse, Grenzwertanalyse und xUnit testen.
- [Übung 2 – Blackbox, Whitebox und Graybox](./tag-02/aufgaben/%C3%9Cbung%202/README.md): Zehn Testsituationen zuordnen und die Entscheidungen sowie Annahmen begründen.
- [Übung 3 – Banksoftware in Java testen](./tag-02/aufgaben/%C3%9Cbung3/README.md): Java-Maven-Projekt starten, Blackbox- und Whitebox-Testfälle ableiten, mit JUnit prüfen und Verbesserungen dokumentieren.

## Tag 4

### Aufgaben

- [Auftrag 1 – Mockito-Mocks](./tag-04/aufgaben/Auftrag%201/) prüft mit zwei Tests, ob ein Kurs noch Platz hat oder voll ist.
- [Aufgabe 2 – Mock, Fake und Spy](./tag-04/aufgaben/Aufgabe%202/) enthält zwei Mock-Tests, einen Test mit einer selbst geschriebenen `FakeListe` und einen Spy-Test mit `verify()`. Die Kursmethode bleibt zum selbst Implementieren offen.
- [Auftrag 3 – Adressbuch testen](./tag-04/aufgaben/Auftrag%203/addressbook-backend-v1-1/addressbook-backend-v1-1/) enthält das Spring-Boot-Projekt mit Java 21 und neun Tests. Der Service-Test verwendet ein gemocktes Repository, der Repository-Test nutzt H2. Die Adressen können nach Nachname, Vorname oder ID verglichen werden. Ein Spy prüft den Aufruf von `getLastname()`.

## Tag 5

### Aufgaben

- [Auftrag 1 – Backend-Tests mit REST Assured](./tag-05/aufgaben/Auftrag%201/) prüft mit JUnit die beiden Operationen `GET /students` und `POST /students` am Lehrer-Backend. [Java-Tests ansehen](./tag-05/aufgaben/Auftrag%201/Lehrerprojekt/spring-boot-angular-basic-lw2/src/test/java/ch/tbz/m450/testing/tools/StudentApiTest.java)
- [Auftrag 2 – Frontend-Tests mit Playwright](./tag-05/aufgaben/Auftrag%202/frontend/) prüft im Chromium-Browser die Eingabefelder, das Speichern, die Validierung und die Schülerliste. [Playwright-Tests ansehen](./tag-05/aufgaben/Auftrag%202/frontend/e2e/user-management.spec.ts)
- [Auftrag 3 – Lasttest mit Swagger UI und k6](./tag-05/aufgaben/Auftrag%203/README.md) dokumentiert den Lasttest mit 1, 10 und 50 virtuellen Benutzern. [Messwerte](./tag-05/aufgaben/Auftrag%203/results.txt) und [Terminal-Screenshot](./tag-05/aufgaben/Auftrag%203/screenshots/05-k6-terminal.png) zeigen die Ergebnisse.
