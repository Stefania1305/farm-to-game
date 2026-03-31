import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class StartPanel extends JPanel implements ActionListener {
    JFrame window;
    Timer timer;
    int titleY = 80;
    int direction = 1;
    // menu
    boolean showingSettings = false;
    // color pallet
    Color SD_BROWN = new Color(107, 55, 16);
    Color SD_BEIGE = new Color(221, 160, 89);
    Color SD_YELLOW = new Color(255, 217, 33);
    Color SD_DARK_BROWN = new Color(60, 30, 10);
    Color SD_SKY = new Color(89, 201, 241);
    JButton playButton, settingsButton, backButton;
    public StartPanel(JFrame window) {
        this.window = window;
        setPreferredSize(new Dimension(480, 480));
        setLayout(null);
        // menu panel
        playButton = createStardewButton("PLAY", 220);
        settingsButton = createStardewButton("SETTINGS", 280);
        backButton = createStardewButton("BACK", 360);
        backButton.setVisible(false);
        add(playButton);
        add(settingsButton);
        add(backButton);
        playButton.addActionListener(e -> startGame());
        settingsButton.addActionListener(e -> toggleSettings(true));
        backButton.addActionListener(e -> toggleSettings(false));
        timer = new Timer(40, this);
        timer.start();
    }

    private void toggleSettings(boolean show) {
        showingSettings = show;
        playButton.setVisible(!show);
        settingsButton.setVisible(!show);
        backButton.setVisible(show);
        repaint();
    }

    private JButton createStardewButton(String text, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(140, y, 200, 45);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFont(new Font("Monospaced", Font.BOLD, 20));
        btn.setForeground(SD_DARK_BROWN);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setForeground(Color.WHITE); }
            public void mouseExited(MouseEvent e) { btn.setForeground(SD_DARK_BROWN); }
        });
        return btn;
    }

    void startGame() { // toggles game panel and game starts
        timer.stop();
        window.getContentPane().removeAll();
        GamePanel game = new GamePanel();
        window.add(game);
        window.revalidate();
        window.repaint();
        game.requestFocusInWindow();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // background that looks like the sky
        g2d.setColor(SD_SKY);
        g2d.fillRect(0, 0, getWidth(), getHeight());
        // "grass" in the bottom side
        g2d.setColor(new Color(34, 139, 34));
        g2d.fillRect(0, 420, getWidth(), 60);
        if (showingSettings) {
            drawSettingsMenu(g2d);
        } else {
            drawMainMenu(g2d);
        }
    }

    private void drawMainMenu(Graphics2D g2d) {
        // Ttitle
        String title = "Farm to Game";
        g2d.setFont(new Font("Serif", Font.BOLD, 62));
        g2d.setColor(SD_BROWN);
        for(int i=-3; i<=3; i++) {
            for(int j=-3; j<=3; j++) g2d.drawString(title, 45 + i, titleY + j);
        }
        g2d.setColor(SD_YELLOW);
        g2d.drawString(title, 45, titleY);
        // buttons
        drawWoodPlank(g2d, playButton);
        drawWoodPlank(g2d, settingsButton);
    }

    private void drawSettingsMenu(Graphics2D g2d) {
        g2d.setColor(new Color(0, 0, 0, 120));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        // setting panel
        int pX = 50, pY = 60, pW = 380, pH = 340;
        g2d.setColor(SD_BEIGE);
        g2d.fillRect(pX, pY, pW, pH);
        g2d.setColor(SD_BROWN);
        g2d.setStroke(new BasicStroke(6));
        g2d.drawRect(pX, pY, pW, pH);
        // title
        g2d.setFont(new Font("Monospaced", Font.BOLD, 30));
        g2d.drawString("CONTROLS", pX + 110, pY + 50);
        // text
        g2d.setFont(new Font("Monospaced", Font.PLAIN, 15));
        g2d.setColor(SD_DARK_BROWN);
        String[] text = {
                "W,A,S,D - Move around",
                "SPACE   - To plant, dig up soil",
                "cut trees, break roks and interact",
                "1 to 8  - Select item from Hotbar",
                "GOAL    - Buy Stardew!"
        };
        for (int i = 0; i < text.length; i++) {
            g2d.drawString(text[i], pX + 40, pY + 110 + (i * 40));
        }
        drawWoodPlank(g2d, backButton);
    }

    private void drawWoodPlank(Graphics2D g2d, JButton btn) {
        if (!btn.isVisible()) return;
        g2d.setColor(SD_BEIGE);
        g2d.fillRect(btn.getX(), btn.getY(), btn.getWidth(), btn.getHeight());
        g2d.setColor(SD_BROWN);
        g2d.setStroke(new BasicStroke(4));
        g2d.drawRect(btn.getX(), btn.getY(), btn.getWidth(), btn.getHeight());
        g2d.fillRect(btn.getX(), btn.getY(), 6, 6);
        g2d.fillRect(btn.getX() + btn.getWidth()-6, btn.getY(), 6, 6);
        g2d.fillRect(btn.getX(), btn.getY() + btn.getHeight()-6, 6, 6);
        g2d.fillRect(btn.getX() + btn.getWidth()-6, btn.getY() + btn.getHeight()-6, 6, 6);
    }

    public void actionPerformed(ActionEvent e) {
        if (!showingSettings) {
            titleY += direction;
            if (titleY > 100 || titleY < 75) direction *= -1;
        }
        repaint();
    }
}
