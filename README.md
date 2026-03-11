# Servlet Java + Tomcat + MySQL

> Servlet Java per l'interrogazione di un database MySQL tramite query string HTTP, con risposta in formato JSON.

---

## Descrizione

L'applicazione espone una **Servlet Java** deployata su **Apache Tomcat** che:

1. Riceve una richiesta HTTP con parametri di ricerca nella query string
2. Interroga il database **MySQL**
3. Restituisce i risultati come **file JSON**

---

## Setup del Database

Esegui i seguenti comandi SQL per creare e popolare il database:

```sql
CREATE DATABASE scuola;

USE scuola;

CREATE TABLE studenti (
    id      INT PRIMARY KEY AUTO_INCREMENT,
    nome    VARCHAR(50),
    cognome VARCHAR(50),
    eta     INT
);

INSERT INTO studenti (nome, cognome, eta)
VALUES
    ('Mario', 'Rossi',   20),
    ('Luigi', 'Verdi',   22),
    ('Anna',  'Bianchi', 19);
```

---

## Utilizzo

### Endpoint

```
GET http://localhost:8080/ServletMySQL/cercaStudente
```

### Parametri

| Parametro | Tipo     | Descrizione              |
|-----------|----------|--------------------------|
| `nome`    | `String` | Nome dello studente      |

### Esempio di richiesta

```
http://localhost:8080/ServletMySQL/cercaStudente?nome=Mario
```

### Esempio di risposta (JSON)

```json
[
  {
    "id": 1,
    "nome": "Mario",
    "cognome": "Rossi",
    "eta": 20
  }
]
```

---

## Tecnologie utilizzate

| Tecnologia    | Versione  |
|---------------|-----------|
| Java          | 21        |
| Apache Tomcat | 10.1.x    |
| MySQL         | 8.x       |
| JDBC Driver   | 8.3.0     |

