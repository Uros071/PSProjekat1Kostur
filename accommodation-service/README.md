# Eco-Travel Accommodation Service

Ovaj mikroservis je deo šireg distribuiranog informacionog sistema za upravljanje ekološkim turizmom. Zadužen je za upravljanje smeštajnim kapacitetima, njihovim ekološkim sadržajima, kalendarom dostupnosti i dinamičkim izračunavanjem cena na osnovu sezonskih cenovnika.

## Tehničke specifikacije
* **Jezik:** Java 21
* **Framework:** Spring Boot 3.5.11
* **Baza podataka:** H2 (In-memory)
* **Arhitektura:** Slojevita arhitektura (Controller -> Service -> Repository) uz obaveznu upotrebu DTO obrasca.
* **Mrežni port:** `8080`

## Opis poslovne logike
Sistem omogućava vođenje evidencije o eco-friendly smeštajnim jedinicama (kolibe, šatori, bungalovi). Svaka jedinica poseduje svoju adresu i vezana je za specifične ekološke sadržaje (solarni paneli, organske bašte).
Ključna poslovna logika implementirana u servisnom sloju uključuje:
1. **Dinamičku kalkulaciju cene:** Izračunavanje ukupne cene boravka na osnovu osnovne cene noćenja, broja dana i sezonskih množioca (npr. letnja sezona množi cenu sa 1.3).
2. **Optimizovano filtriranje:** Pronalazak smeštaja na osnovu tipa jedinice i maksimalnog budžeta klijenta direktno kroz bazu podataka.

## Prikaz implementiranih endpointa

### Smeštajne jedinice (Units)
* `GET /api/units` - Prikaz svih smeštajnih jedinica.
* `GET /api/units/{id}` - Prikaz detalja specifične jedinice.
* `POST /api/units` - Dodavanje nove smeštajne jedinice (uz automatsko povezivanje adrese i postojećih sadržaja).
* `PUT /api/units/{id}` - Ažuriranje podataka o smeštajnoj jedinici.
* `DELETE /api/units/{id}` - Brisanje smeštajne jedinice iz sistema.
* `GET /api/units/filter` - Filtriranje smeštaja po tipu i maksimalnoj ceni.
* `GET /api/units/{id}/calculate-price` - Izračunavanje ukupne cene boravka za prosleđeni vremenski period uzimajući u obzir `PriceTier` sezone.

### Ekološki sadržaji (Facilities)
* `GET /api/facilities` - Prikaz svih dostupnih ekoloških sadržaja u sistemu.
* `POST /api/facilities` - Kreiranje novog sadržaja (npr. iznajmljivanje e-bicikala).
* `PUT /api/facilities/{id}` - Izmena postojećeg sadržaja.
* `DELETE /api/facilities/{id}` - Brisanje sadržaja.

## Instrukcije za lokalno pokretanje i testiranje

1. Osigurati da je na sistemu instalirana **Java 21**.
2. Preuzeti repozitorijum i otvoriti `accommodation-service` kao nezavisan Maven projekat u IDE (IntelliJ).
3. Pokrenuti `AccommodationServiceApplication.java` klasu. Aplikacija će se pokrenuti na portu `8080`.
4. Baza podataka će se automatski inicijalizovati testnim podacima zahvaljujući `import.sql` skripti.
5. Za testiranje funkcionalnosti i interakciju sa API-jem, otvoriti Swagger UI u internet pregledaču na adresi:
   **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**