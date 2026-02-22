# Déploiement UAT - libala.personnel-inpp.cloud

## Prérequis

- Ubuntu avec Nginx installé
- Certbot (Let's Encrypt) installé : `sudo apt install certbot python3-certbot-nginx`
- Java 17+ installé
- DNS `libala.personnel-inpp.cloud` → IP du VPS (vérifié avec `nslookup`)

---

## Étape 1 : Créer la structure et déployer le JAR

**Sur le VPS :**
```bash
sudo mkdir -p /var/www/libala
sudo chown -R $USER:www-data /var/www/libala
```

**Depuis ta machine locale** (après `mvn package`) :
```bash
scp target/gateway-0.0.1-SNAPSHOT.jar user@ton-vps:/var/www/libala/gateway.jar
```

**Ou build directement sur le serveur** :
```bash
# git clone / copier le projet, puis :
./mvnw package -DskipTests
sudo cp target/gateway-0.0.1-SNAPSHOT.jar /var/www/libala/gateway.jar
```

---

## Étape 2 : Configuration Nginx

```bash
# Se placer dans deploy/ ou adapter le chemin
cd /chemin/vers/gateway/deploy
sudo cp nginx/libala.personnel-inpp.cloud.conf /etc/nginx/sites-available/

# Activer le site
sudo ln -sf /etc/nginx/sites-available/libala.personnel-inpp.cloud.conf /etc/nginx/sites-enabled/

# Tester la config
sudo nginx -t

# Recharger Nginx
sudo systemctl reload nginx
```

---

## Étape 3 : Activer HTTPS avec Let's Encrypt

```bash
sudo certbot --nginx -d libala.personnel-inpp.cloud
```

- Répondre aux questions (email, conditions)
- Certbot modifie automatiquement la config Nginx pour ajouter SSL et la redirection HTTP → HTTPS

---

## Étape 4 : Démarrer le Gateway

```bash
# Adapter le chemin dans gateway.service si besoin, puis :
sudo cp gateway.service /etc/systemd/system/
sudo systemctl daemon-reload
sudo systemctl enable gateway
sudo systemctl start gateway
sudo systemctl status gateway
```

---

## Vérification

- HTTP : https://libala.personnel-inpp.cloud/actuator/health
- Devrait retourner : `{"status":"UP",...}`

---

## Fichiers de config à adapter

- `application-uat.properties` : URLs des microservices en UAT, `issuer-uri` JWT, etc.
