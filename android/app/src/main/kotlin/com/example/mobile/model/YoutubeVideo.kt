package com.example.mobile.model

data class YoutubeVideo(
    val videoId: String,
    val title: String,
    val artist: String,
    val duration: Long = 0L,
    val thumbnailUrl: String = "",
    val url: String = ""
) {
    val youtubeUrl: String get() = "https://www.youtube.com/watch?v=$videoId"
}

data class YoutubeSearchResponse(
    val items: List<YoutubeVideoItem> = emptyList()
)

data class YoutubeVideoItem(
    val id: YoutubeId,
    val snippet: YoutubeSnippet
)

data class YoutubeId(
    val videoId: String
)

data class YoutubeSnippet(
    val title: String,
    val channelTitle: String,
    val thumbnails: YoutubeThumbnails
)

data class YoutubeThumbnails(
    val medium: YoutubeThumbnail?,
    val default: YoutubeThumbnail?
)

data class YoutubeThumbnail(
    val url: String
)
