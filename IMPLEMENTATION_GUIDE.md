# 🚀 Guia de Implementação - Muusie

Este documento ajuda na continuação do desenvolvimento do app após a estrutura inicial.

## ✅ O que foi feito

### ✔️ Estrutura Base
- [x] Modelos de dados (Music, Playlist, YoutubeVideo)
- [x] Banco de dados Room
- [x] DAOs para acesso aos dados
- [x] Repositórios
- [x] ViewModels
- [x] Serviços (AudioPlayer, Download, YoutubeApi)
- [x] Fragmentos da UI
- [x] Layouts XML
- [x] Navegação com Bottom Navigation

### ✔️ Dependências Configuradas
- [x] ExoPlayer para reprodução
- [x] Room Database
- [x] Retrofit para API
- [x] Coroutines
- [x] Material Design 3

## 📋 O que Falta Implementar

### 1. **Adaptadores RecyclerView** ⭐ PRIORITÁRIO

#### MusicListAdapter.kt
```kotlin
class MusicListAdapter(
    private val onMusicClick: (Music) -> Unit,
    private val onFavoritClick: (Music) -> Unit,
    private val onDeleteClick: (Music) -> Unit
) : RecyclerView.Adapter<MusicListAdapter.ViewHolder>()
```

**Localização:** `android/app/src/main/kotlin/com/example/mobile/ui/adapter/`

**O que fazer:**
- Criar arquivo `MusicListAdapter.kt`
- Implementar `ViewHolder` com binding
- Exibir capa, título, artista
- Botões para favoritar e deletar

#### YoutubeVideoAdapter.kt
```kotlin
class YoutubeVideoAdapter(
    private val onDownloadClick: (YoutubeVideo) -> Unit
) : RecyclerView.Adapter<YoutubeVideoAdapter.ViewHolder>()
```

**O que fazer:**
- Mostrar thumbnail
- Título e duração
- Botão de download com progresso

#### PlaylistAdapter.kt
- Listar playlists
- Mostrar quantidade de músicas
- Deletar playlist

### 2. **Integração de APIs** 

#### YouTube Data API
```kotlin
// Em YoutubeApi.kt - já criado, falta integração
@GET("search")
suspend fun searchVideos(...): YoutubeSearchResponse
```

**O que fazer:**
1. Obter API Key do Google Cloud
2. Configurar Retrofit para YouTube
3. Implementar busca em DownloadFragment

#### Backend Spring Boot
```kotlin
// Conectar ao backend em localhost:8080
val retrofit = Retrofit.Builder()
    .baseUrl("http://10.0.2.2:8080/")  // Para emulador
    .addConverterFactory(GsonConverterFactory.create())
    .build()
```

### 3. **Download Real do YouTube**

**Opções:**
- **youtube-dl / yt-dlp** - Executar como processo externo
- **YoutubeExtractor** - Biblioteca Android (descontinuada)
- **Backend** - Fazer download no backend e transferir para o app

**Recomendado:** Usar backend Spring Boot com yt-dlp

```python
# backend/scripts/download.py
import yt_dlp

def download_audio(video_url):
    ydl_opts = {
        'format': 'bestaudio/best',
        'postprocessors': [{
            'key': 'FFmpegExtractAudio',
            'preferredcodec': 'mp3',
        }],
    }
    with yt_dlp.YoutubeDL(ydl_opts) as ydl:
        info = ydl.extract_info(video_url, download=True)
        return info['filepath']
```

### 4. **Diálogos e Interações**

#### CreatePlaylistDialog.kt
```kotlin
class CreatePlaylistDialog : DialogFragment() {
    // Input de nome e descrição
    // Botões OK/Cancelar
}
```

#### DeleteConfirmDialog.kt
- Confirmar exclusão de música/playlist

### 5. **ViewBinding Setup** 

Os Fragments já usam binding! Exemplo em `PlayerFragment.kt`:

```kotlin
private var _binding: FragmentPlayerBinding? = null
private val binding get() = _binding!!

override fun onCreateView(...): View {
    _binding = FragmentPlayerBinding.inflate(inflater, container, false)
    return binding.root
}
```

**Próximos passos:** Apenas completar os adaptadores

### 6. **Permissões do Manifesto**

Adicionar em `AndroidManifest.xml`:

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
```

### 7. **Notificações de Download**

```kotlin
class DownloadNotificationManager(context: Context) {
    fun showProgress(musicTitle: String, progress: Int)
    fun showComplete(musicTitle: String)
    fun showError(musicTitle: String, error: String)
}
```

## 📁 Arquivos a Criar

```
android/app/src/main/
├── kotlin/com/example/mobile/
│   ├── ui/
│   │   ├── adapter/
│   │   │   ├── MusicListAdapter.kt
│   │   │   ├── YoutubeVideoAdapter.kt
│   │   │   └── PlaylistAdapter.kt
│   │   ├── dialog/
│   │   │   ├── CreatePlaylistDialog.kt
│   │   │   └── DeleteConfirmDialog.kt
│   │   └── ...
│   ├── notification/
│   │   └── DownloadNotificationManager.kt
│   └── ...
├── res/
│   ├── layout/
│   │   ├── item_music.xml
│   │   ├── item_youtube_video.xml
│   │   ├── item_playlist.xml
│   │   ├── dialog_create_playlist.xml
│   │   └── dialog_delete_confirm.xml
│   └── ...
```

## 🔗 Ordem de Implementação Recomendada

1. **MusicListAdapter** → Mostrar músicas
2. **PlaylistAdapter** → Mostrar playlists
3. **CreatePlaylistDialog** → Criar playlists
4. **YoutubeVideoAdapter** → Mostrar videos
5. **YouTube API Integration** → Buscar videos
6. **Download Service** → Baixar áudio
7. **Notificações** → Feedback visual

## 💡 Dicas

### Usar Service Locator para DI
```kotlin
class LibraryFragment : Fragment() {
    private val repository by lazy {
        ServiceLocator.getMusicRepository(requireContext())
    }
}
```

### StateFlow em Fragments
```kotlin
lifecycleScope.launch {
    viewModel.musicList.collect { musics ->
        adapter.submitList(musics)
    }
}
```

### RecyclerView List Adapter
```kotlin
class MusicListAdapter : ListAdapter<Music, MusicListAdapter.ViewHolder>(MusicDiffUtil())

class MusicDiffUtil : DiffUtil.ItemCallback<Music>() {
    override fun areItemsTheSame(old: Music, new: Music) = old.id == new.id
    override fun areContentsTheSame(old: Music, new: Music) = old == new
}
```

## 📚 Referências

- [Android Room Database](https://developer.android.com/training/data-storage/room)
- [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)
- [RecyclerView](https://developer.android.com/guide/topics/ui/layout/recyclerview)
- [ExoPlayer](https://developer.android.com/guide/topics/media/exoplayer)
- [Coroutines Flow](https://developer.android.com/kotlin/flow)

## 🐛 Debugging

### Verificar banco de dados
```kotlin
// No onCreate do Activity
if (BuildConfig.DEBUG) {
    val db = AppDatabase.getDatabase(this)
    lifecycleScope.launch {
        db.musicDao().getAllMusic().collect {
            Log.d("DB", "Músicas: $it")
        }
    }
}
```

### Logs da API
```kotlin
val client = OkHttpClient.Builder()
    .addInterceptor(HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    })
    .build()
```

## ✨ Próximos Passos Após Básico Pronto

- [ ] Sincronizar com backend
- [ ] Conta de usuário
- [ ] Backup na nuvem
- [ ] Widget de controle de reprodução
- [ ] Tema claro/escuro
- [ ] Equalizer
- [ ] Modo offline
- [ ] Cache inteligente

---

**Boa implementação! 🎵**
