# 📱 Guia: Deploy no Google Play

Instruções passo-a-passo para publicar seu app no Google Play Store.

## 📋 Checklist Pré-publicação

- [ ] App funcionando perfeitamente em testes
- [ ] Sem crashes ou bugs críticos
- [ ] Ícone de app criado (512x512 PNG)
- [ ] Screenshots (5 imagens: 1080x1920 ou 1440x2560)
- [ ] Descrição completa (4000 caracteres)
- [ ] Política de privacidade (URL)

## 🔑 Passo 1: Criar Chave de Assinatura (Signing Key)

### 1.1 Generate Signing Key no Android Studio

```
Android Studio → Build → Generate Signed Bundle/APK
```

Ou via linha de comando:

```bash
# macOS/Linux
keytool -genkey -v -keystore muusie.jks \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -alias muusie

# Windows
keytool -genkey -v -keystore muusie.jks ^
  -keyalg RSA -keysize 2048 -validity 10000 ^
  -alias muusie

```

**Preencher dados:**
```
First and last name: Seu Nome
Organizational unit: youtube-music-app
Organization: Sua Empresa
City/Locality: Sua Cidade
State/Province: Seu Estado
Two-letter country: BR
Password: [defina uma senha forte - GUARDE BEM!]
```

**Resultado:**
- Arquivo: `muusie.jks` (GUARDE EM LOCAL SEGURO!)
- Alias: `muusie`
- Validade: 10000 dias (~27 anos)


### 1.2 Salvar Chave em Local Seguro

```bash
# Copiar para pasta segura
cp youtube-music.jks ~/.android/  # macOS/Linux
```

⚠️ **IMPORTANTE**: Guarde `youtube-music.jks` em local seguro. Se perder, não conseguirá atualizar o app!

## 🏗️ Passo 2: Configurar Build Assinado

### 2.1 Criar arquivo `keystore.properties`

```bash
# Na raiz do projeto Android
cd android

echo "storeFile=muusie.jks
storePassword=SUA_SENHA_AQUI
keyAlias=muusie
keyPassword=SUA_SENHA_AQUI" > keystore.properties

```

### 2.2 Atualizar `build.gradle.kts`

```kotlin
// android/app/build.gradle.kts

plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.example.mobile"
    compileSdk = 34

    // Signing configuration
    signingConfigs {
        create("release") {
storeFile = file("../muusie.jks")
            storePassword = "SUA_SENHA"
            keyAlias = "muusie"
            keyPassword = "SUA_SENHA"

        }
    }

    defaultConfig {
        applicationId = "com.example.mobile.youtubemusicplayer"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }

    // ... resto da configuração
}
```

## 📦 Passo 3: Gerar APK/Bundle Release

### 3.1 Build APK Assinado

```bash
cd android

# Windows:
gradlew.bat assembleRelease

# macOS/Linux:
./gradlew assembleRelease
```

**Saída:**
```
app/build/outputs/apk/release/app-release.apk
```

### 3.2 Build Bundle (Recomendado para Google Play)

```bash
# Windows:
gradlew.bat bundleRelease

# macOS/Linux:
./gradlew bundleRelease
```

**Saída:**
```
app/build/outputs/bundle/release/app-release.aab
```

**Bundle vs APK:**
- **APK**: Arquivo único, maior tamanho
- **Bundle**: Google Play otimiza por dispositivo, menor download

### 3.3 Verificar APK/Bundle

```bash
# Verificar assinatura
jarsigner -verify -verbose app/build/outputs/apk/release/app-release.apk

# Verificar conteúdo
unzip -l app/build/outputs/apk/release/app-release.apk
```

## 🎮 Passo 4: Testar APK Antes de Publicar

```bash
# Instalar em dispositivo real
adb install -r app/build/outputs/apk/release/app-release.apk

# Ou em emulador
emulator -avd Pixel_6 # iniciar primeiro
adb install app/build/outputs/apk/release/app-release.apk
```

**Testar:**
- [ ] App abre
- [ ] Backend conecta
- [ ] Pode baixar música
- [ ] Reprodutor funciona
- [ ] Playlists funcionam
- [ ] Sem crashes

## 🌐 Passo 5: Criar Conta no Google Play Console

1. Acesse: https://play.google.com/console
2. **Assine**: $25 (único pagamento)
3. **Crie conta**: Com email Google
4. **Preencha**: Dados da empresa/desenvolvedora
5. **Aceite**: Contrato de desenvolvedor

## 📋 Passo 6: Publicar App

### 6.1 Criar Novo App

```
Google Play Console → Create app
```

**Preencher:**
- Nome do app: "Muusie"
- Idioma padrão: Portuguese (Brasil)
- App ou jogo: App
- Categoria: Music & Audio
- Conteúdo: Sem conteúdo 18+

### 6.2 Preencher Detalhes

#### Ícone do App (512×512 PNG)
```
Google Play Console → App integrity → App content → App icon

Pode usar imagem no:
android/app/src/main/res/mipmap-xxxhdpi/
```

#### Screenshots (5-8 imagens)

Dimensões recomendadas:
- **Telefone**: 1080×1920 ou 1440×2560
- **Tablet**: 1200×1920 ou 1600×2560

Incluir:
1. Tela do Player
2. Biblioteca de músicas
3. Download do YouTube
4. Playlists
5. Configurações (se tiver)

#### Descrição

```
Título: Muusie - Baixe e Reproduza Músicas

Descrição curta (80 caracteres):
Baixe e reproduza músicas do YouTube com nosso player

Descrição completa (4000 caracteres):

Muusie é um aplicativo completo para:

✨ Funcionalidades:
• Baixar áudio de vídeos do YouTube
• Reproduzir com controles profissionais
• Organizar em playlists customizadas
• Buscar por título ou artista
• Modo favoritos
• Sincronização com backend

🎵 O que você consegue fazer:
1. Pesquisar vídeos do YouTube
2. Fazer download do áudio
3. Reproduzir em qualquer lugar
4. Criar playlists
5. Compartilhar com amigos

⚡ Características:
- Interface moderna e intuitiva
- Reprodutor com ExoPlayer
- Banco de dados local Room
- Sincronização com servidor
- Design Material 3
- Tema escuro

📱 Requisitos:
- Android 7.0 (API 24) ou superior
- 100MB de espaço livre
- Conexão com internet

🔒 Privacidade:
Seu arquivo de chave fica salvo localmente.
Veja nossa política de privacidade: [URL]

💬 Suporte:
Email: seu-email@example.com

Versão: 1.0.0
Desenvolvido com ❤️
```

#### Categoria & Conteúdo

- **Categoria**: Music & Audio
- **Tipo de conteúdo**: Não contém publicidade
- **Classificação Etária**: 3+ (PEGI 3)
- **Direitos Autorais**: Você concorda que respeita direitos

#### Política de Privacidade

```
Crie um arquivo PRIVACY_POLICY.md:

# Política de Privacidade

## Coleta de Dados
Coletamos apenas dados necessários para o funcionamento:
- URL de vídeos do YouTube
- Metadados de músicas
- Dados de preferência local

## Armazenamento
- Dados armazenados localmente no dispositivo
- Opcional: sincronização com servidor
- Não compartilhamos com terceiros

## Direitos do Usuário
Você pode solicitar deleção de dados a qualquer momento.

Email: seu-email@example.com
Data: [data atual]
```

Host em seu site ou:
- GitHub Pages (gratuito)
- Google Sites

### 6.3 Upload do APK/Bundle

```
Google Play Console → Release → Production
→ Upload → Selecionar arquivo AAB
```

**Ou for APK:**
```
Google Play Console → Release → Internal testing
→ Upload APK para testar antes
```

### 6.4 Revisar e Publicar

1. **Revisar**: Todos os detalhes
2. **Testar**: Em dispositivos reais
3. **Publicar**: Clicar "Publish"

## ⏳ Passo 7: Aguardar Aprovação

Google Play fará revisão:
- ⏱️ **Tempo**: 2-4 horas (geralmente)
- 🔍 **Verificação**: Conformidade, segurança, conteúdo
- ✅ **Resultado**: Email de aprovação

## 🚀 Depois da Publicação

### Monitorar Performance

```
Google Play Console → Manage releases → View release
```

Ver:
- Downloads
- Reviews
- Crashes
- Velocidade de instalação

### Atualizar App

```bash
# 1. Aumentar versionCode em build.gradle.kts
versionCode = 2  // Era 1

# 2. Aumentar versionName se necessário
versionName = "1.0.1"

# 3. Build e publicar
./gradlew bundleRelease

# 4. Upload em Google Play Console
```

## 📊 Versioning Strategy

Recomendado:
```
versionCode = 1, versionName = "1.0.0"   # Launch
versionCode = 2, versionName = "1.0.1"   # Bug fixes
versionCode = 3, versionName = "1.1.0"   # Features
versionCode = 4, versionName = "2.0.0"   # Major redesign
```

## 💰 Monetização (Opcional)

Depois de publicado, considere:

- **Google Play Billing**: In-app purchases
- **AdMob**: Publicidade (Banner, Interstitial)
- **Subscriptions**: Premium features

Configure em:
```
Google Play Console → Monetization
```

## 🎯 Checklist Final

- [ ] APK/Bundle assinado corretamente
- [ ] Testado em dispositivo real
- [ ] Ícone e screenshots criados
- [ ] Descrição completa
- [ ] Política de privacidade
- [ ] Conta Google Play Console
- [ ] Upload bem-sucedido
- [ ] Aprovação recebida
- [ ] App disponível na loja

## 🔗 Links Importantes

- [Google Play Console](https://play.google.com/console)
- [Android Developers - Publish](https://developer.android.com/studio/publish)
- [App Signing Policy](https://support.google.com/googleplay/android-developer/answer/9842756)
- [Content Rating](https://support.google.com/googleplay/android-developer/answer/188189)

---

**Seu app estará em 2 bilhões de dispositivos Android! 🎉**
