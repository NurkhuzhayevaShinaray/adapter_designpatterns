import javax.script.*;

public class EngineAdaptee {
    private ScriptEngine engine;
    private Object mp3Player;

    public EngineAdaptee() throws Exception {
        ScriptEngineManager manager = new ScriptEngineManager();
        engine = manager.getEngineByName("nashorn");

        engine.eval(new java.io.FileReader("src/main/resources/mplayer.js"));
        mp3Player = engine.get("mp3Player");
    }

    public void playMp3(String fileName) throws Exception {
        Invocable invocable = (Invocable) engine;
        invocable.invokeMethod(mp3Player, "play", fileName);
    }
}
