package dev.cttv.data

enum class ChannelSource(
    val label: String,
    val playlistUrl: String,
    val cacheFileName: String,
    val country: String? = null,
    val useTvgIds: Boolean = true,
) {
    Coban66(
        "coban66",
        "https://dl.dropboxusercontent.com/s/o5vygit34v9ryly71gam4/coban66.m3u?rlkey=auyoon54hfubajt16nc7u7dbn&st=70gyvtcu&dl=0",
        "channels-coban66.m3u",
        useTvgIds = false, // Coban66 reuses TVG IDs across different channels.
    ),
    IptvOrg(
        "iptv-org",
        "https://raw.githubusercontent.com/iptv-org/iptv/refs/heads/master/streams/vn.m3u",
        "channels-vn.m3u",
        country = "Vietnam",
    );

    companion object {
        val Default = Coban66
    }
}
