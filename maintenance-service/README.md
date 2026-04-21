# Eco-Travel Maintenance Service

Ovaj mikroservis je zadužen za upravljanje održavanjem ekoloških smeštajnih kapaciteta. Sistem katalogizuje specifične zadatke održavanja (npr. provera solarnih panela), prati radnike i upravlja radnim nalozima.

Arhitektura ovog modula strogo poštuje "Database-per-Service" obrazac. Mikroservis poseduje izolovanu bazu podataka, a sa drugim servisima (poput `accommodation-service`) komunicira isključivo sinhrono putem mreže.

## Tehničke specifikacije
* **Jezik:** Java 21
* **Framework:** Spring Boot 3.5.11 / Spring Cloud 2025.0.0
* **Komunikacija i Otpornost:** OpenFeign (deklarativni HTTP klijent), Resilience4j (Circuit Breaker & Retry), Spring Boot Actuator
* **Baza podataka:** H2 (In-memory) - `maintenancedb`
* **Arhitektura:** Slojevita arhitektura uz striktnu primenu DTO obrasca (uključujući `@JsonIgnoreProperties` za eksterne DTO-ove).
* **Mrežni port:** `8082`

## Opis poslovne logike
Glavna poslovna logika implementirana je u `WorkOrderService` klasi i obuhvata:
1. **Automatsko arhiviranje (Audit Trail):** Kada se status radnog naloga promeni u `COMPLETED`, sistem automatski kreira trajni zapis u tabeli `MaintenanceLog`, čime se garantuje integritet istorijskih podataka.
2. **Složena validacija i Mrežna komunikacija (Zadatak 2):** Prilikom kreiranja ili izmene naloga, servis vrši sinhroni poziv ka `accommodation-service`-u preko Feign klijenta kako bi proverio postojanje smeštaja, isplativost održavanja i usklađenost vremena popravke sa tipom smeštaja.
3. **Otpornost na greške (Circuit Breaker):** Svi mrežni pozivi su zaštićeni Resilience4j osiguračem. U slučaju pada drugog servisa, sistem vrši 3 automatska pokušaja (Retry), nakon čega aktivira *Fallback* metodu i vraća adekvatan `503 Service Unavailable` odgovor, sprečavajući kaskadni pad celog sistema.

## Prikaz implementiranih endpointa

### Radni nalozi (Work Orders) i Istorija (Logs)
* `GET /api/maintenance/orders` - Prikaz svih radnih naloga.
* `POST /api/maintenance/orders` - Kreiranje novog radnog naloga (uz mrežnu proveru postojanja smeštaja i isplativosti).
* `PUT /api/maintenance/orders/{id}` - Potpuna izmena postojećeg radnog naloga.
* `DELETE /api/maintenance/orders/{id}` - Brisanje radnog naloga.
* `PATCH /api/maintenance/orders/{id}/status` - Ažuriranje statusa naloga.
* `GET /api/maintenance/logs/filter` - Filtriranje istorije popravki za konkretan smeštaj (`unitId`).

### Složeni upiti nad bazom (Custom JPQL)
* `GET /api/maintenance/orders/search/worker-status` - Filtrira naloge po radniku i statusu uz JOIN i automatsko sortiranje.
* `GET /api/maintenance/orders/search/total-hours/{workerId}` - Računa ukupno opterećenje radnika (Agregacija SUM + JOIN).
* `GET /api/maintenance/orders/search/complex` - Pronalazi naloge na osnovu minimalnog trajanja zadatka i datuma (Složeni filter + JOIN).

### Radnici i Zadaci (CRUD)
* `GET / POST / PUT / DELETE /api/maintenance/workers` - Upravljanje radnicima.
* `GET / POST / PUT / DELETE /api/maintenance/tasks` - Upravljanje katalogom zadataka.

## Instrukcije za lokalno pokretanje i testiranje
1. Preuzeti repozitorijum i otvoriti `maintenance-service` kao nezavisan Maven projekat.
2. Pokrenuti `MaintenanceServiceApplication.java` klasu (Aplikacija startuje na portu `8082`).
3. Baza podataka se automatski inicijalizuje kroz `schema.sql` i `import.sql`.
4. Swagger UI interfejs za testiranje API-ja: **[http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html)**
5. Actuator Health (praćenje stanja Circuit Breaker-a): **[http://localhost:8082/actuator/health](http://localhost:8082/actuator/health)**