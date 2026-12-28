public class Computador implements VideoPlayer, MusicPlayer {

    @Override
    public void playMusic() {
        System.out.println("O Computador está tocando música");
    }

    @Override
    public void pauseMusic() {
        System.out.println("O Computador está pausando música");
    }

    @Override
    public void stopMusic() {
        System.out.println("O Computador está parando música");
    }

    @Override
    public void playVideo() {
        System.out.println("O Computador está reproduzindo vídeo");
    }

    @Override
    public void pauseVideo() {
        System.out.println("O Computador está pausando vídeo");
    }

    @Override
    public void stopVideo() {
        System.out.println("O Computador está parando vídeo");
    }
}
