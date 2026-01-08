# Frontend SDIIGShop

Instructions rapides pour servir et tester le frontend localement.

Prerequis
- Node / Python (pour serveur statique) ou VSCode Live Server
- Backend: lancer les microservices (gateway/product-service/user-service)

Options pour démarrer le backend

1) Avec Docker Compose (recommandé si vous avez Docker)
```bash
cd <repo-root>
docker-compose up --build
```

2) Lancer un microservice Java (exemple pour `product-service` sous Windows)
```powershell
cd product-service
./mvnw.cmd spring-boot:run
# ou si vous avez le jar:
# java -jar target/product-service-0.0.1.jar
```

Servir le frontend (option simple)
- Depuis Windows PowerShell (ou Git Bash) :
```powershell
cd frontend
python -m http.server 5500
# puis ouvrir http://localhost:5500
```

- Ou double-cliquez sur `serve.bat` (Windows) qui lance un serveur Python simple.

Tester
1. Ouvrir la page `frontend/index.html` (via serveur local).  
2. Dans le champ **Base URL**, renseigner l'URL de la gateway (ex: `http://localhost:8080`).  
3. Cliquer sur **Afficher produits**, **Afficher users** ou **Vérifier health** pour tester les endpoints.

Si vous voulez, je peux ajouter un petit script pour appeler les services automatiquement ou intégrer un proxy pour éviter les problèmes CORS.