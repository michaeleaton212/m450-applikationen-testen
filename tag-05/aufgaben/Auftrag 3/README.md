# M450 Auftrag 3 – Lasttest der Schülerverwaltung

Für diesen Auftrag habe ich das vorhandene Spring-Boot-Backend aus Auftrag 1 verwendet. Springdoc zeigt in Swagger UI die beiden vorhandenen Operationen `GET /students` und `POST /students` an. Vor dem Lasttest habe ich `GET /students` in Swagger mit **Try it out** und **Execute** ausgeführt und HTTP 200 mit fünf Schülern erhalten. Danach hat k6 den GET-Endpunkt jeweils sechs Sekunden lang mit 1, 10 und 50 gleichzeitigen virtuellen Benutzern abgefragt. Jeder Benutzer wartete zwischen zwei Anfragen 100 Millisekunden, und k6 prüfte bei jeder Antwort den Status 200 und den JSON-Inhalt. [Springdoc OpenAPI](https://springdoc.org/v2/) · [k6-Metriken](https://grafana.com/docs/k6/latest/using-k6/metrics/reference/)

Insgesamt beantwortete das Backend 3’407 Anfragen ohne HTTP-Fehler. Bei 50 virtuellen Benutzern waren es 2’804 Anfragen mit durchschnittlich 3,53 ms Antwortzeit. In dieser Stufe lagen 95 Prozent der Antworten bei höchstens 9,51 ms. Nach dem Lasttest lieferte derselbe Abruf in Swagger erneut HTTP 200 und dieselben fünf Schüler. Die niedrigeren Zeiten in der letzten Stufe könnten daran liegen, dass Java und die Datenbank zu diesem Zeitpunkt bereits aufgewärmt waren. Der Test lief lokal mit fünf Datensätzen in H2 und prüfte nur das Lesen, daher lassen sich daraus keine Aussagen über grössere Datenmengen oder Dauerlast ableiten.

| Virtuelle Benutzer | Dauer | Requests | Durchschnitt | p95 | HTTP-Fehlerrate |
|---:|---:|---:|---:|---:|---:|
| 1 | 6 s | 54 | 10,58 ms | 21,33 ms | 0,00 % |
| 10 | 6 s | 549 | 7,17 ms | 21,01 ms | 0,00 % |
| 50 | 6 s | 2’804 | 3,53 ms | 9,51 ms | 0,00 % |

## Ausführen

Starte das Lehrer-Backend aus `tag-05/aufgaben/Auftrag 3` in PowerShell. Das Maven-Profil `auftrag3` bindet Springdoc 2.2.0 ein. Für Auftrag 1 und 2 bleibt der normale Start unverändert.

```powershell
$env:SERVER_ADDRESS = '127.0.0.1'
$env:SERVER_PORT = '8083'
& '..\Auftrag 1\Lehrerprojekt\spring-boot-angular-basic-lw2\mvnw.cmd' -f '..\Auftrag 1\Lehrerprojekt\spring-boot-angular-basic-lw2\pom.xml' -Pauftrag3 spring-boot:run
```

Öffne [Swagger UI](http://127.0.0.1:8083/swagger-ui/index.html), klappe **GET /students** auf und klicke auf **Try it out** und **Execute**. Starte in einem zweiten Terminal im Ordner `Auftrag 3` den Lasttest mit `.\run-load-test.ps1`. Dazu muss [k6 installiert](https://grafana.com/docs/k6/latest/set-up/install-k6/) sein. Der gezeigte Lauf erfolgte mit k6 2.4.0. Die [gemessene Terminalausgabe](results.txt) gehört zu den Werten in der Tabelle.

## Screenshots

1. **Swagger mit GET und POST**

   ![Swagger-Übersicht mit GET und POST für /students](screenshots/01-swagger-uebersicht.png)

2. **GET-Anfrage über Try it out**

   ![Aktive Try-it-out-Ansicht mit Execute-Button](screenshots/02-try-it-out.png)

3. **Antwort vor der Last**

   ![HTTP 200 mit der Schülerliste vor dem Lasttest](screenshots/03-response-vor-last.png)

4. **Antwort nach der Last**

   ![HTTP 200 mit der Schülerliste nach dem Lasttest](screenshots/04-response-nach-last.png)

5. **k6-Ausgabe im Terminal**

   ![Windows Terminal mit den gemessenen Ergebnissen der drei Laststufen](screenshots/05-k6-terminal.png)
