package finallll;

import java.awt.*;
import java.net.URL;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class CustomerUpcoming extends JFrame {
    private Customer customer;

    // Nordic Night Theme Colors
    private final Color BG_COLOR = new Color(46, 52, 64);
    private final Color TEXT_COLOR = new Color(236, 239, 244);
    private final Color SECONDARY_TEXT_COLOR = new Color(216, 222, 233);
    private final Color BORDER_COLOR = new Color(67, 76, 94);

    public CustomerUpcoming(Customer customer) {
        this.customer = customer;
        this.setTitle("Upcoming Movies - Coming Soon!");
        this.setSize(1150, 750);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.getContentPane().setBackground(BG_COLOR);

        // --- Top Header Panel ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(BG_COLOR);
        topPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel headerLabel = new JLabel("Coming Soon to APU Cinema");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        headerLabel.setForeground(TEXT_COLOR);
        topPanel.add(headerLabel, BorderLayout.WEST);
        
        // Back Button to return to the main dashboard
        JButton backBtn = new JButton("< Back to Now Showing");
        backBtn.setBackground(new Color(67, 76, 94)); // Subtle grey-blue
        backBtn.setForeground(Color.WHITE);
        backBtn.setContentAreaFilled(false);
        backBtn.setOpaque(true);
        backBtn.addActionListener(e -> {
            new MainMenu(customer).setVisible(true);
            this.dispose();
        });
        topPanel.add(backBtn, BorderLayout.EAST);
        
        this.add(topPanel, BorderLayout.NORTH);

        // --- Dynamic Movie Grid ---
        JPanel gridPanel = new JPanel(new GridLayout(0, 3, 20, 20));
        gridPanel.setBackground(BG_COLOR);
        gridPanel.setBorder(new EmptyBorder(10, 20, 20, 20));

        List<Movie> movies = Movie.loadMovies();
        int upcomingCount = 0;
        
        // LOOP: Only add movies that are "Upcoming"
        for (Movie m : movies) {
            if (m.getStatus().equals("Upcoming")) {
                gridPanel.add(createUpcomingCard(m));
                upcomingCount++;
            }
        }

        // If there are no upcoming movies, show a friendly message instead of a blank screen
        if (upcomingCount == 0) {
            JLabel emptyLabel = new JLabel("There are currently no upcoming movies. Check back later!", SwingConstants.CENTER);
            emptyLabel.setFont(new Font("Segoe UI", Font.ITALIC, 18));
            emptyLabel.setForeground(SECONDARY_TEXT_COLOR);
            gridPanel.setLayout(new BorderLayout());
            gridPanel.add(emptyLabel, BorderLayout.CENTER);
        }

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.getViewport().setBackground(BG_COLOR); 
        scrollPane.setBorder(null); 
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); 
        this.add(scrollPane, BorderLayout.CENTER);
    }

    // --- Helper Method to build the Card ---
    private JPanel createUpcomingCard(Movie movie) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(BG_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 2), 
            new EmptyBorder(10, 10, 15, 10) 
        )); 

        // 1. Load the Poster
        JLabel posterLabel = new JLabel("Loading image...", SwingConstants.CENTER);
        posterLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        posterLabel.setForeground(SECONDARY_TEXT_COLOR);
        
        ImageIcon poster = fetchPoster(movie.getImageUrl());
        if (poster != null) {
            posterLabel.setText("");
            posterLabel.setIcon(poster);
        } else {
            posterLabel.setText("No Image Available");
        }

        // Click interaction for upcoming movies
        posterLabel.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
        posterLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                JOptionPane.showMessageDialog(CustomerUpcoming.this, 
                    movie.getTitle() + " is coming soon!\nKeep an eye out for when showtimes drop.", 
                    "Coming Soon", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // 2. Movie Title
        JLabel titleLabel = new JLabel(movie.getTitle());
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(TEXT_COLOR); 
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 3. Genre & Status Label
        JLabel infoLabel = new JLabel(movie.getGenre() + " | Status: Upcoming");
        infoLabel.setForeground(new Color(215, 153, 33)); // A warm gold/orange to stand out
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(posterLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(infoLabel);

        return card;
    }

    // --- The Image Fetcher ---
    private ImageIcon fetchPoster(String urlString) {
        if (urlString == null || urlString.trim().isEmpty() || urlString.equalsIgnoreCase("null")) {
            return null;
        }
        
        try {
            java.net.URI uri = new java.net.URI(urlString.trim());
            URL imageUrl = uri.toURL();
            java.net.HttpURLConnection connection = (java.net.HttpURLConnection) imageUrl.openConnection();
            connection.setInstanceFollowRedirects(true);
            connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
            connection.setRequestProperty("Accept", "image/webp,image/apng,image/*,*/*;q=0.8");
            connection.setRequestProperty("Referer", "https://www.google.com/");
            
            // Check for successful connection
            int responseCode = connection.getResponseCode();
            if (responseCode == 200) {
                Image img = ImageIO.read(connection.getInputStream());
                if (img != null) {
                    // Scale down to fit nicely in the grid (Width: 220, Height: 330)
                    return new ImageIcon(img.getScaledInstance(220, 330, Image.SCALE_SMOOTH));
                }
            }
        } catch (Exception e) {
            System.err.println("Failed to load image for URL: " + urlString);
        }
        return null;
    }
}