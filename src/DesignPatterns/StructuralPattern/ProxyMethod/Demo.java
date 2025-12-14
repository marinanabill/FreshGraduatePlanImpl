package DesignPatterns.StructuralPattern.ProxyMethod;

public class Demo {

    public void runDemo() {
        YouTubeDownloader downloader = new CachedYouTubeDownloader();

        System.out.println("First download:");
        downloader.downloadVideo("https://youtu.be/abc123");

        System.out.println("Second download (should be cached):");
        downloader.downloadVideo("https://youtu.be/abc123");

        System.out.println("New video download:");
        downloader.downloadVideo("https://youtu.be/xyz999");
    }
}
