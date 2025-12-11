import java.applet.Applet;
import java.awt.Graphics;

public class RemoteApplet extends Applet {
    public void paint(Graphics g) {
        g.drawString("Hello from a Remote Applet!", 50, 50);
    }
}