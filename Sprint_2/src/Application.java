import screens.WelcomePage;

public class Application {
    public static final int WIDTH = 1280;
    public static final int HEIGHT = 1000;

    public static void main(String[] args) {
        WelcomePage welcomePage = new WelcomePage(WIDTH, HEIGHT);
        welcomePage.setVisible(true);
    }
}
