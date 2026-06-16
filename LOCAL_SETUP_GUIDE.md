# 🚀 Guia Completo - Setup Local

Instruções para rodar **Muusie** completamente em seu computador com dados reais.

## 📋 Pré-requisitos

- **Java**: JDK 17+ ([Download](https://www.oracle.com/java/technologies/downloads/))
- **Android Studio**: Para o app ([Download](https://developer.android.com/studio))
- **Docker**: Para PostgreSQL ([Download](https://www.docker.com/products/docker-desktop))
- **Docker Compose**: (Vem com Docker Desktop)
- **Git**: Para clonar ([Download](https://git-scm.com/))

### Verificar Instalação

```bash
# Verificar Java
java -version

# Verificar Docker
docker --version
docker-compose --version

# Verificar Git
git --version
```

## 🛠️ Passo 1: Setup do Ambiente

### 1.1 Banco de Dados (PostgreSQL + Redis)

```bash
# Navegar ao diretório do projeto
cd novo-projeto

# Windows:
setup.bat

# macOS/Linux:
chmod +x setup.sh
./setup.sh
```

Isso inicia:
- **PostgreSQL** na porta `5432`
- **Redis** na porta `6379`
- **pgAdmin** em `http://localhost:5050`

### 1.2 Verificar Banco de Dados

Acesse pgAdmin:
```
URL: http://localhost:5050
Email: admin@example.com
Senha: admin
```

Adicionar servidor:
- **Host**: postgres
- **Usuario**: postgres
- **Senha**: postgres
- **Database**: youtube_music

## 🔧 Passo 2: Rodar Backend

### 2.1 Compilar Backend

```bash
cd backend

# Windows:
gradlew.bat build

# macOS/Linux:
./gradlew build
```

### 2.2 Iniciar API

```bash
# Windows:
gradlew.bat bootRun

# macOS/Linux:
./gradlew bootRun
```

**Saída esperada:**
```
Started Application in X.XXX seconds (JVM running for X.XXX)
Tomcat started on port(s): 8080
```

### 2.3 Verificar API

Abra no navegador:
- **Health**: http://localhost:8080/api/v1/health
- **Swagger**: http://localhost:8080/swagger-ui.html

## 📱 Passo 3: Rodar App Android

### 3.1 Abrir em Android Studio

```bash
# Abrir Android Studio
cd android
# File → Open → Selecionar pasta 'android'
```

### 3.2 Configurar Emulador

1. **Abrir Device Manager** (lado direito do Android Studio)
2. **Criar novo dispositivo** (se necessário)
   - Modelo: Pixel 6
   - Android: 13 (API 33+)
3. **Iniciar emulador**

### 3.3 Compilar e Rodar

```bash
# Instalar no emulador
cd android
./gradlew installDebug

# Ou no Android Studio:
# Clicar em Run (Play button)
```

## 🧪 Testar Localmente

### Backend - Criar Música

```bash
curl -X POST http://localhost:8080/api/v1/musics/download \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Minha Música",
    "artist": "Artista",
    "duration": 180000,
    "youtubeVideoId": "dQw4w9WgXcQ",
    "thumbnailUrl": "https://example.com/image.jpg"
  }'
```

### Backend - Listar Músicas

```bash
curl http://localhost:8080/api/v1/musics?page=0&size=10
```

### Backend - Buscar Música

```bash
curl "http://localhost:8080/api/v1/musics/search?query=minha"
```

### Backend - Criar Playlist

```bash
curl -X POST http://localhost:8080/api/v1/playlists \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Minha Playlist",
    "description": "Descrição opcional"
  }'
```

## 📊 Estrutura de Dados

### PostgreSQL - Tabelas

```sql
-- Usuários
CREATE TABLE users (
  id BIGSERIAL PRIMARY KEY,
  username VARCHAR(255) UNIQUE NOT NULL,
  email VARCHAR(255) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  created_at TIMESTAMP NOT NULL
);

-- Músicas
CREATE TABLE musics (
  id BIGSERIAL PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  artist VARCHAR(255) NOT NULL,
  duration BIGINT NOT NULL,
  file_key VARCHAR(255) UNIQUE NOT NULL,
  thumbnail_url TEXT,
  youtube_video_id VARCHAR(11) UNIQUE,
  file_path VARCHAR(255) NOT NULL,
  file_size BIGINT NOT NULL,
  status VARCHAR(50) NOT NULL DEFAULT 'DOWNLOADED',
  created_at TIMESTAMP NOT NULL,
  updated_at TIMESTAMP NOT NULL,
  user_id BIGINT REFERENCES users(id)
);

-- Playlists
CREATE TABLE playlists (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  description TEXT,
  created_at TIMESTAMP NOT NULL,
  updated_at TIMESTAMP NOT NULL,
  user_id BIGINT REFERENCES users(id)
);

-- Relação Playlist-Musica
CREATE TABLE playlist_musics (
  playlist_id BIGINT NOT NULL REFERENCES playlists(id),
  music_id BIGINT NOT NULL REFERENCES musics(id),
  PRIMARY KEY (playlist_id, music_id)
);
```

## 🔗 Conexão Android-Backend

O app está configurado para conectar automaticamente:

- **Emulador**: `http://10.0.2.2:8080`
- **Dispositivo real**: `http://localhost:8080` (mesma rede)

Para mudar, edite:
```kotlin
// android/app/src/main/kotlin/com/example/mobile/service/ApiClient.kt
private const val BASE_URL = "http://10.0.2.2:8080/" // Emulador
```

## 📁 Estrutura de Arquivos Baixados

Músicas são salvas em:
```
./downloads/
  ├── dQw4w9WgXcQ.mp3
  ├── abc123def456.mp3
  └── ...
```

Configure em:
```yaml
# backend/src/main/resources/application.yml
app:
  music:
    storage-path: ./downloads
```

## 🐛 Troubleshooting

### Erro: "Conexão recusada"

```bash
# Verificar se PostgreSQL está rodando
docker ps

# Se não aparecer, reiniciar:
docker-compose down
docker-compose up -d
```

### Erro: "API não responde"

```bash
# Verificar porta 8080
lsof -i :8080  # macOS/Linux
netstat -ano | findstr :8080  # Windows

# Se ocupada, mude a porta em:
# backend/src/main/resources/application.yml
server:
  port: 9090
```

### Erro: "Emulador não conecta com backend"

- Verifique `BASE_URL` em `ApiClient.kt`
- Use `10.0.2.2` para emulador (special alias para localhost)
- Use `192.168.1.X` para dispositivo real (mesmo que seu PC)

### Erro: "Database não existe"

```bash
# Entrar no pgAdmin e criar database:
# http://localhost:5050
# Create → Database → youtube_music
```

## 🔄 Ciclo de Desenvolvimento

1. **Backend**: Fazer mudança → `gradlew build` → `gradlew bootRun`
2. **Android**: Fazer mudança → Clicar Run no Android Studio
3. **Testar**: Usar app ou curl para testar

## 📈 Próximos Passos

Depois de tudo funcionando localmente:

### Build Release

```bash
# Android - Gerar APK assinado
./gradlew assembleRelease

# APK estará em:
# android/app/build/outputs/apk/release/app-release-unsigned.apk
```

### Deploy no Google Play

1. **Assinar APK** (veja `GOOGLE_PLAY_SETUP.md`)
2. **Criar conta** em Google Play Console
3. **Upload** do APK assinado
4. **Preencher** metadados (descrição, screenshots)
5. **Publicar**

### Deploy Backend

- **Cloud Run** (Google Cloud)
- **Heroku** (Fácil, gratuito)
- **AWS EC2** (Mais controle)
- **VPS** (DigitalOcean, Linode)

## 📚 Referências

- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Android Docs](https://developer.android.com/)
- [PostgreSQL Docs](https://www.postgresql.org/docs/)
- [Docker Docs](https://docs.docker.com/)
- [Retrofit Docs](https://square.github.io/retrofit/)

## 💡 Dicas

- **Hot Reload**: Spring DevTools (já incluído)
- **Logs**: Veja em `backend/logs/` ou console
- **API Testing**: Use Postman ou Insomnia
- **Database Browser**: pgAdmin web ou DBeaver desktop

## ✅ Checklist

- [ ] Docker instalado e rodando
- [ ] PostgreSQL conectado
- [ ] Backend compilando
- [ ] API respondendo em localhost:8080
- [ ] Emulador/dispositivo Android rodando
- [ ] App conectando com backend
- [ ] Primeira música baixada
- [ ] Playlist criada

---

**Está funcionando? 🎉 Agora vá para Google Play!**

Próximo: [GOOGLE_PLAY_SETUP.md](./GOOGLE_PLAY_SETUP.md)
