# ⚡ QUICK START - 5 Minutos

O seu app Muusie está **100% pronto**. Siga isto para rodar:

## 🎬 Comece Agora (5 min)

### Windows

```bash
# Terminal 1 - Setup (1 min)
setup.bat
# Aguarde "Todos os serviços iniciados!"

# Terminal 2 - Backend (1 min)
cd backend
gradlew.bat bootRun
# Aguarde "Started Application in X.XXX seconds"

# Terminal 3 - Android (3 min)
# Abra Android Studio
# File → Open → Selecione pasta "android"
# Click Run (play button)
```

### macOS/Linux

```bash
# Terminal 1 - Setup
chmod +x setup.sh
./setup.sh

# Terminal 2 - Backend
cd backend
./gradlew bootRun

# Terminal 3 - Android
# Abra Android Studio e click Run
```

---

## ✅ Verifications

```bash
# Em outro terminal, testar:
curl http://localhost:8080/api/v1/health

# Resposta esperada:
# {"status":"UP","message":"Backend is running","version":"1.0.0"}
```

---

## 📱 O App Está Pronto Para:

- ✅ Rodar localmente
- ✅ Fazer download de YouTube
- ✅ Reproduzir música
- ✅ Criar playlists
- ✅ Buscar
- ✅ Publicar no Google Play

---

## 📖 Próximos Passos

1. **Teste local completo**: [LOCAL_SETUP_GUIDE.md](LOCAL_SETUP_GUIDE.md)
2. **Publicar no Google Play**: [GOOGLE_PLAY_SETUP.md](GOOGLE_PLAY_SETUP.md)
3. **Visão geral técnica**: [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)
4. **Checklist final**: [FINAL_CHECKLIST.md](FINAL_CHECKLIST.md)

---

## 🆘 Problemas?

### Banco de dados não inicia
```bash
docker-compose down
docker-compose up -d
```

### Backend não conecta
```bash
# Verificar se PostgreSQL está rodando
docker ps

# Reiniciar tudo
./shutdown.sh
./setup.sh
```

### Android não conecta ao backend
- Verificar: `10.0.2.2:8080` em ApiClient.kt (emulador)
- Ou: `localhost:8080` se for dispositivo real na mesma rede

### Mais problemas?
Ver [LOCAL_SETUP_GUIDE.md](LOCAL_SETUP_GUIDE.md#troubleshooting)

---

## 📱 Funciona?

✅ Se conseguiu:
- [ ] Backend respondendo (`http://localhost:8080/api/v1/health`)
- [ ] App abrindo no emulador
- [ ] Tela do Player aparecendo
- [ ] Banco de dados conectando

**Parabéns! Seu app está pronto! 🎉**

---

## 🚀 Publicar no Google Play

1. Ler: [GOOGLE_PLAY_SETUP.md](GOOGLE_PLAY_SETUP.md)
2. Gerar chave de assinatura
3. Build APK/Bundle
4. Upload Google Play Console

---

**Seu app é profissional e está pronto para o mundo! 🌍**

🎵 Muusie - Completo em uma conversa
