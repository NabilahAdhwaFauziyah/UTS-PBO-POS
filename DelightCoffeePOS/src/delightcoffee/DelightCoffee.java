package delightcoffee;

import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Delight Coffee - Point of Sales sederhana untuk 5 menu minuman.
 * Dibuat menggunakan Java Swing JFrame agar dapat dijalankan di NetBeans.
 */
public class DelightCoffee extends JFrame {
    private final String[] menu = {
        "Americano", "Cafe Latte", "Cappuccino", "Matcha Latte", "Chocolate"
    };
    private final int[] harga = {18000, 25000, 25000, 23000, 22000};
    private final JSpinner[] jumlah = new JSpinner[5];
    private final JLabel lblTotal = new JLabel("Rp0");
    private final JTextArea areaStruk = new JTextArea(12, 28);
    private final NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    public DelightCoffee() {
        setTitle("Delight Coffee | Point of Sales");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 570);
        setMinimumSize(new Dimension(780, 520));
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        Color cream = new Color(250, 246, 238);
        Color brown = new Color(91, 59, 42);
        Color coffee = new Color(126, 82, 55);

        JPanel root = new JPanel(new BorderLayout(14, 14));
        root.setBackground(cream);
        root.setBorder(new EmptyBorder(18, 18, 18, 18));
        setContentPane(root);

        JLabel title = new JLabel("DELIGHT COFFEE", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(brown);
        JLabel subtitle = new JLabel("POINT OF SALES • MINUMAN CAFE", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(coffee);

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 3));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);
        root.add(heading, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(1, 2, 14, 0));
        content.setOpaque(false);
        root.add(content, BorderLayout.CENTER);

        JPanel menuPanel = new JPanel(new BorderLayout(8, 8));
        menuPanel.setBackground(Color.WHITE);
        menuPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 215, 201)),
            new EmptyBorder(12, 12, 12, 12)
        ));
        JLabel menuTitle = new JLabel("Pilih Menu Minuman");
        menuTitle.setFont(new Font("SansSerif", Font.BOLD, 17));
        menuTitle.setForeground(brown);
        menuPanel.add(menuTitle, BorderLayout.NORTH);

        JPanel rows = new JPanel(new GridLayout(5, 1, 0, 8));
        rows.setOpaque(false);
        for (int i = 0; i < menu.length; i++) {
            JPanel row = new JPanel(new BorderLayout(8, 4));
            row.setBackground(cream);
            row.setBorder(new EmptyBorder(8, 9, 8, 9));

            JPanel info = new JPanel(new GridLayout(2, 1, 0, 3));
            info.setOpaque(false);
            JLabel name = new JLabel(menu[i]);
            name.setFont(new Font("SansSerif", Font.BOLD, 14));
            JLabel price = new JLabel(formatRupiah(harga[i]));
            price.setForeground(coffee);
            info.add(name);
            info.add(price);

            jumlah[i] = new JSpinner(new SpinnerNumberModel(0, 0, 99, 1));
            jumlah[i].setPreferredSize(new Dimension(65, 30));
            row.add(info, BorderLayout.CENTER);
            row.add(jumlah[i], BorderLayout.EAST);
            rows.add(row);
        }
        menuPanel.add(rows, BorderLayout.CENTER);
        content.add(menuPanel);

        JPanel receiptPanel = new JPanel(new BorderLayout(8, 8));
        receiptPanel.setBackground(Color.WHITE);
        receiptPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 215, 201)),
            new EmptyBorder(12, 12, 12, 12)
        ));
        JLabel receiptTitle = new JLabel("Ringkasan Pesanan");
        receiptTitle.setFont(new Font("SansSerif", Font.BOLD, 17));
        receiptTitle.setForeground(brown);
        receiptPanel.add(receiptTitle, BorderLayout.NORTH);

        areaStruk.setEditable(false);
        areaStruk.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        areaStruk.setText("DELIGHT COFFEE\\nPilih jumlah minuman, lalu klik HITUNG TOTAL.\\n");
        areaStruk.setBackground(new Color(255, 253, 249));
        receiptPanel.add(new JScrollPane(areaStruk), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        bottom.setOpaque(false);
        JPanel totalPanel = new JPanel(new BorderLayout());
        totalPanel.setOpaque(false);
        JLabel totalLabel = new JLabel("TOTAL BAYAR");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        totalLabel.setForeground(brown);
        lblTotal.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTotal.setForeground(new Color(36, 116, 75));
        totalPanel.add(totalLabel, BorderLayout.WEST);
        totalPanel.add(lblTotal, BorderLayout.EAST);
        bottom.add(totalPanel, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(1, 3, 7, 0));
        buttons.setOpaque(false);
        JButton hitung = new JButton("HITUNG TOTAL");
        JButton reset = new JButton("RESET");
        JButton keluar = new JButton("KELUAR");
        styleButton(hitung, new Color(91, 59, 42), Color.WHITE);
        styleButton(reset, new Color(225, 215, 201), brown);
        styleButton(keluar, new Color(145, 64, 54), Color.WHITE);
        hitung.addActionListener(e -> hitungTotal());
        reset.addActionListener(e -> resetPesanan());
        keluar.addActionListener(e -> dispose());
        buttons.add(hitung);
        buttons.add(reset);
        buttons.add(keluar);
        bottom.add(buttons, BorderLayout.SOUTH);
        receiptPanel.add(bottom, BorderLayout.SOUTH);
        content.add(receiptPanel);

        JLabel footer = new JLabel("Terima kasih telah berkunjung ke Delight Coffee ☕", SwingConstants.CENTER);
        footer.setForeground(coffee);
        footer.setFont(new Font("SansSerif", Font.ITALIC, 12));
        root.add(footer, BorderLayout.SOUTH);
    }

    private void styleButton(JButton button, Color background, Color foreground) {
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 11));
        button.setBorder(new EmptyBorder(10, 8, 10, 8));
        button.setOpaque(true);
    }

    private String formatRupiah(int value) {
        return rupiah.format(value).replace(",00", "");
    }

    private void hitungTotal() {
        int total = 0;
        StringBuilder struk = new StringBuilder();
        struk.append("          DELIGHT COFFEE\\n");
        struk.append("--------------------------------\\n");
        struk.append(String.format("%-17s %3s %9s%n", "Menu", "Qty", "Subtotal"));
        struk.append("--------------------------------\\n");
        boolean adaPesanan = false;

        for (int i = 0; i < menu.length; i++) {
            int qty = (Integer) jumlah[i].getValue();
            if (qty > 0) {
                adaPesanan = true;
                int subtotal = qty * harga[i];
                total += subtotal;
                struk.append(String.format("%-17s %3d %9s%n", menu[i], qty, formatRupiah(subtotal)));
            }
        }

        if (!adaPesanan) {
            JOptionPane.showMessageDialog(this, "Pilih minimal satu minuman terlebih dahulu.",
                "Pesanan kosong", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        struk.append("--------------------------------\\n");
        struk.append("TOTAL: ").append(formatRupiah(total)).append("\\n");
        struk.append("\\nTerima kasih! Selamat menikmati.");
        areaStruk.setText(struk.toString());
        lblTotal.setText(formatRupiah(total));
    }

    private void resetPesanan() {
        for (JSpinner spinner : jumlah) {
            spinner.setValue(0);
        }
        lblTotal.setText("Rp0");
        areaStruk.setText("DELIGHT COFFEE\\nPilih jumlah minuman, lalu klik HITUNG TOTAL.\\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DelightCoffee().setVisible(true));
    }
}
