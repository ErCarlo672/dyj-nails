# A4.2 · Proxy inverso, control de acceso y HTTPS

| Ruta | Contenido |
|---|---|
| `nginx/conf.d/app.conf` | Sitio Nginx: redirección 80→443, TLS 1.2/1.3, HSTS, SPA, `/api/` y `/actuator/` |
| `nginx/.htpasswd` | Usuario `admin` (bcrypt) para `/actuator/` |
| `certs/app.crt` | Certificado autofirmado (SAN: app.des.local, www.app.des.local, 127.0.0.1). La clave `.key` no se sube al repositorio |
| `web/` | SPA de ejemplo (HTML + JS) que consume la API |
| `backend/` | API Spring Boot 3 (`/api/libros`, `/api/info`, Actuator) con `server.forward-headers-strategy=framework` |
| `pruebas/*.txt` | Salida literal de las pruebas con curl/openssl |
| `capturas/*.png` | Capturas del navegador y del terminal |
| `A4.2_Memoria.docx` | Documento de entrega |
| `A4.2_config.zip` | Configuración comprimida |

## Puesta en marcha (Ubuntu 24.04)
```bash
sudo apt install nginx apache2-utils openjdk-17-jdk maven
openssl req -x509 -nodes -days 365 -newkey rsa:2048 -keyout certs/app.key -out certs/app.crt \
  -subj "/C=ES/O=DES (DAW)/CN=app.des.local" \
  -addext "subjectAltName=DNS:app.des.local,DNS:www.app.des.local,IP:127.0.0.1"
sudo mkdir -p /etc/nginx/certs /var/www/app && sudo cp certs/* /etc/nginx/certs/
sudo htpasswd -cB /etc/nginx/.htpasswd admin
sudo cp nginx/conf.d/app.conf /etc/nginx/conf.d/ && sudo rm -f /etc/nginx/sites-enabled/default
sudo cp -r web/* /var/www/app/
echo "127.0.0.1 app.des.local www.app.des.local" | sudo tee -a /etc/hosts
sudo nginx -t && sudo systemctl reload nginx
(cd backend && mvn package -DskipTests && java -jar target/api-1.0.0.jar)
```
