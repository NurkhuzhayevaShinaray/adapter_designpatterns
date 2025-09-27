public class Mp3Adapter implements IMediaPlayer {
    private EngineAdaptee adaptee;

    public Mp3Adapter(EngineAdaptee adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public void play(String fileName) {
        try {
            adaptee.playMp3(fileName);
        } catch (Exception e) {
            System.out.println("Error using EngineAdaptee: " + e.getMessage());
        }
    }
}
