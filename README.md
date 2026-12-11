Indítás:

  -Indítsa el a Redist a localhost:6379 porton (például redis-server.exe vagy docker run -d -p 6379:6379 redis).
  
  -mvn spring-boot:run (vagy IntelliJben a SzakdogaParkoloFoglaloApplication futtatása).
  
  -Swagger: http://localhost:8080/swagger-ui/index.html
  
  Alapértelmezetten H2 memóriabeli adatbázis fut, újraindításkor az adatok törlődnek. MySQL-hez: --spring.profiles.active=mysql.

Tesztelés:

  -POST /api/reservations/auto-book, például: { "numberPlate": "ABC-123", "endTime": "2026-12-11T18:00:00" }
  
  -A válaszban megkapja a parkolókódot. Az endTime legyen a jövőben.
  
  -GET /api/reservations/getCode/{parkingCode} a kóddal. A foglalás a Redis cache-be kerül.
  
  -PUT /api/reservations/extend?code=...&newEndTime=2026-12-11T20:00:00 meghosszabbítja a foglalást (az új időpont későbbi legyen).

  -GET /api/reservations/getAll az összes foglalás.
  
  -DELETE /api/reservations/cancel?code=... lemondja a foglalást.
  
Eddig jutottam, a parkingLot-ot nem tudtam még implementálni, továbbá az enumot vagy a composite address-t se és a parkolókód se az igazi még.
