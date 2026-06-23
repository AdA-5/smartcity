# Smart City Guide – Nairobi    
### Spring Boot + Thymeleaf + H2 (embedded DB)
[web-production-bf2d2.up.railway.app](https://web-production-bf2d2.up.railway.app/)

---

## Deploy to Railway (Free — get a public link)

### Step 1 — Push to GitHub
1. Create a new repo on github.com
2. 2. Open PowerShell inside the project folder and run:
```
git init
git add .
git commit -m "first commit"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/smart-city-guide.git
git push -u origin main
```

### Step 2 — Deploy on Railway
[web-production-bf2d2.up.railway.app](https://web-production-bf2d2.up.railway.app/)
1. Go to **railway.app** and sign in with GitHub
2. Click **New Project → Deploy from GitHub repo**
3. Select your `smart-city-guide` repo
4. Railway auto-detects Java/Maven and builds it
5. Wait ~3 minutes for build to finish
6. Click **Settings → Networking → Generate Domain**
7. You get a link like `smart-city-guide.up.railway.app` ✅

### No database setup needed — H2 is embedded.

---

## Run Locally (PowerShell)

```powershell
cd smart-city-guide
mvn spring-boot:run
```
Open: http://localhost:8080

---

## Login Credentials

| Username   | Password     | Role     |
|------------|--------------|----------|
| admin      | Admin@1234   | Admin    |
| operator   | Op@12345     | Operator |

Go to `/login` to access the admin panel.

---

## Tech Stack
- Java 17
- Spring Boot 3.2
- Spring Security (BCrypt passwords)
- Spring Data JPA
- H2 embedded database (file-based, persists data)
- Thymeleaf templates
- Maven
