# Muusie - App Android

Um aplicativo Android completo para **baixar, gerenciar e reproduzir músicas do YouTube** com um player de áudio profissional.

## 🎵 Funcionalidades

### Player Completo
- ▶️ Reproduzir, pausar, próxima e anterior
- 🔊 Controle de volume
- ⏱️ Barra de progresso com tempo atual
- 📜 Fila de reprodução

### Gerenciar Biblioteca
- 📚 Visualizar todas as músicas baixadas
- 🔍 Pesquisar por título ou artista
- ⭐ Marcar favoritos
- 🗑️ Deletar músicas

### Baixar do YouTube
- 🎥 Pesquisar vídeos no YouTube
- ⬇️ Baixar áudio automaticamente
- 📊 Barra de progresso do download
- 🎬 Visualizar thumbnail

### Playlists
- ➕ Criar e gerenciar playlists
- 🎵 Adicionar/remover músicas
- 📝 Editar nome e descrição

## 📱 Telas

| Tela | Descrição |
|------|-----------|
| **Player** | Reprodutor completo com controles |
| **Biblioteca** | Lista de todas as músicas baixadas |
| **Download** | Busca e download do YouTube |
| **Playlists** | Gerenciamento de playlists |

## 🛠️ Arquitetura

### Estrutura de Camadas

```
📁 com.example.mobile/
├── 📁 model/           # Modelos de dados
│   ├── Music.kt
│   ├── Playlist.kt
│   └── YoutubeVideo.kt
├── 📁 data/            # Camada de dados
│   ├── 📁 dao/         # Data Access Objects
│   │   ├── MusicDao.kt
│   │   └── PlaylistDao.kt
│   └── 📁 db/          # Banco de dados
│       └── AppDatabase.kt
├── 📁 service/         # Serviços
│   ├── AudioPlayerService.kt
│   ├── DownloadService.kt
│   └── YoutubeApi.kt
├── 📁 repository/      # Repositórios
│   ├── MusicRepository.kt
│   └── PlaylistRepository.kt
├── 📁 viewmodel/       # ViewModels
│   ├── MusicViewModel.kt
│   ├── PlayerViewModel.kt
│   └── PlaylistViewModel.kt
├── 📁 ui/
│   └── 📁 fragment/    # Fragmentos da UI
│       ├── PlayerFragment.kt
│       ├── LibraryFragment.kt
│       ├── DownloadFragment.kt
│       └── PlaylistsFragment.kt
└── MainActivity.kt
```

## 📦 Dependências

### UI
- AndroidX AppCompat
- Android Material Design 3
- ConstraintLayout

### Banco de Dados
- Room Database
- Kotlin Coroutines

### Reprodução de Áudio
- Media3 (ExoPlayer)

### Rede
- Retrofit 2
- OkHttp

### Lifecycle
- ViewModel
- LiveData/StateFlow

## 🚀 Como Usar

### 1. Compilar
```bash
cd android
./gradlew build
```

### 2. Instalar
```bash
./gradlew installDebug
```

### 3. Executar
- Abra o app no emulador ou dispositivo
- Use a aba "Download" para pesquisar músicas no YouTube
- Clique em uma música para fazer download
- Vá para "Biblioteca" para ver todas as músicas
- Use o "Player" para reproduzir

## 📝 Configuração do Backend

Se quiser integrar com a API Spring Boot:

```kotlin
// Configurar URL base do Retrofit
val retrofit = Retrofit.Builder()
    .baseUrl("http://localhost:8080/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()
```

## 🔐 Permissões Necessárias

- `android.permission.INTERNET` - Para download do YouTube
- `android.permission.READ_EXTERNAL_STORAGE` - Para ler arquivos de áudio
- `android.permission.WRITE_EXTERNAL_STORAGE` - Para salvar arquivos

## 🗄️ Banco de Dados Local

O app usa **Room Database** para armazenar:
- Informações de músicas
- Playlists e suas músicas
- Metadados (artista, título, duração)

## 🎨 Tema

O app usa um tema escuro moderno:
- Cor primária: `#6200EE` (Roxo)
- Cor secundária: `#03DAC6` (Ciano)
- Fundo: `#121212` (Preto)

## 🔄 Fluxo de Dados

```
YouTube Search
    ↓
Download Service → File Storage
    ↓
Music Model → Room Database
    ↓
MusicRepository
    ↓
MusicViewModel → UI (LibraryFragment)
    ↓
Player Service → AudioPlayerService
    ↓
ExoPlayer → Output
```

## 🐛 TODO/Melhorias Futuras

- [ ] Integrar yt-dlp para download real
- [ ] Sincronização com backend
- [ ] Conta de usuário e backup na nuvem
- [ ] Modo offline completo
- [ ] Notificações de download
- [ ] Widgets do Android
- [ ] Suporte a áudio Hi-Fi
- [ ] Equalizer
- [ ] Temas customizáveis

## 📄 Licença

MIT License

## 👨‍💻 Desenvolvedor

Projeto criado com Kotlin e Android Modern Architecture
