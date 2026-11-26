# A4.2 · Proxy inverso, control de acceso y HTTPS (DYJ Nails)

| Ruta | Contenido |
|---|---|
| `nginx/conf.d/dyjnails.conf` | Sitio Nginx: redirección 80→443, TLS 1.2/1.3, HSTS, SPA, `/api/` y `/actuator/` |
| `nginx/.htpasswd` | Usuario `admin` (bcrypt) para `/actuator/` |
| `certs/dyjnails.crt` | Certificado autofirmado (SAN: dyjnails.des.local, www.dyjnails.des.local, 127.0.0.1). La clave `.key` no se sube al repositorio |
| `backend/` | API Spring Boot 3 (`/api/servicios`, `/api/info`, Actuator) con `server.forward-headers-strategy=framework` |
| `pruebas/*.txt` | Salida literal de las pruebas con curl/openssl |
| `capturas/*.png` | Capturas del navegador y del terminal |
| `A4.2_Memoria_DYJ_Nails.docx` | Documento de entrega |

## Puesta en marcha (Ubuntu)
```bash
sudo apt install nginx apache2-utils openjdk-17-jdk maven
openssl req -x509 -nodes -days 365 -newkey rsa:2048 -keyout certs/dyjnails.key -out certs/dyjnails.crt \
  -subj "/C=ES/O=DYJ Nails (DAW)/CN=dyjnails.des.local" \
  -addext "subjectAltName=DNS:dyjnails.des.local,DNS:www.dyjnails.des.local,IP:127.0.0.1"
sudo mkdir -p /etc/nginx/certs /var/www/dyjnails && sudo cp certs/* /etc/nginx/certs/
sudo htpasswd -cB /etc/nginx/.htpasswd admin
sudo cp nginx/conf.d/dyjnails.conf /etc/nginx/conf.d/ && sudo rm -f /etc/nginx/sites-enabled/default
sudo cp -r ../index.html ../styles.css ../main.js ../scene3d.js ../lib ../assets /var/www/dyjnails/
echo "127.0.0.1 dyjnails.des.local www.dyjnails.des.local" | sudo tee -a /etc/hosts
sudo nginx -t && sudo systemctl reload nginx
(cd backend && mvn package -DskipTests && java -jar target/dyj-api-1.0.0.jar)
```
