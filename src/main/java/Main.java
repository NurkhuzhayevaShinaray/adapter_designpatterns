public class Main {
    public static void main(String[] args) throws Exception {
        IMediaPlayer player = new Mp3Adapter(new EngineAdaptee());
        player.play("weeknd_song.mp3");
    }
}
