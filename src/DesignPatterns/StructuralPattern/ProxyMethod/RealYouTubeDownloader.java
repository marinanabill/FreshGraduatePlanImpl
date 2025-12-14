package DesignPatterns.StructuralPattern.ProxyMethod;

public class RealYouTubeDownloader implements YouTubeDownloader {

    @Override
    public String downloadVideo(String url) {
        System.out.println("Connecting to YouTube...");
        System.out.println("Downloading video from: " + url);

        try {
            Thread.sleep(2000); // simulate long network operation
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return "VideoContent{" + url + "}";
    }
}
