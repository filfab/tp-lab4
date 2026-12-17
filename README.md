# Warcaby – iteracja 1 (Java 17)

## Zakres
- serwer TCP i dwóch klientów konsolowych,
- początkowe ustawienie 12 białych i 12 czarnych pionów,
- naprzemienne tury,
- ruch zwykłym pionem o jedno pole do przodu,
- pojedyncze bicie do przodu lub do tyłu,
- walidacja ruchów wyłącznie po stronie serwera.

## Wymagania
- JDK 17+
- Maven 3.8+

## Kompilacja i testy
```bash
mvn clean test
```

## Uruchomienie
Serwer:
```bash
mvn compile exec:java -P server
```

Klient:
```bash
mvn compile exec:java -P client
```

## Ruch
Wpisz np.:
```text
A3-B4
```
Klient wysyła propozycję do serwera. Serwer weryfikuje ją, aktualizuje stan i rozsyła rezultat.
Aby zakończyć klienta, wpisz `/quit`.

