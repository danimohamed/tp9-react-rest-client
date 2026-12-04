# TP 9 — Client React pour API REST

Application **React** (`compte-client`) consommant l'API bancaire **Spring Boot** via **axios** :
liste des comptes, solde total, ajout et suppression, avec **Bootstrap**.

## Application React

![React App](screenshots/01-react-app.png)

## Ajout d'un compte via le formulaire

![Ajout de compte](screenshots/02-add-compte.png)

## Structure

```
tp9-react-rest-client
├── backend-api/   API REST Spring Boot (ma.emsi.banque) — http://localhost:8082/api/comptes
└── frontend/      compte-client (React 18 + Bootstrap 5 + axios) — http://localhost:3000
```

## Exécution

```bash
# 1. API
cd backend-api && mvn clean package && java -jar target/ms-banque-api.jar

# 2. Client React
cd frontend && npm install && npm start
```

`frontend/src/config.js` centralise l'URL de l'API :

```js
const API_BASE_URL = "http://localhost:8082/api";
```

Le backend expose un `CorsConfig` autorisant l'origine `http://localhost:3000`.
