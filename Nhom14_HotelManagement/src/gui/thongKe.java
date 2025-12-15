package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.Font;
import java.awt.geom.Rectangle2D;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.time.YearMonth;
import java.util.*;

import DAO.HoaDon_DAO;

import org.jfree.chart.*;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.*;
import org.jfree.chart.plot.*;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.title.TextTitle;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.chart.ui.*;

import com.itextpdf.awt.DefaultFontMapper;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

public class thongKe extends JPanel {

    private final HoaDon_DAO hoaDonDAO = new HoaDon_DAO();

    private JComboBox<Integer> cboNamNgay, cboThangNgay, cboNamThang;
    private ChartPanel chartPanelNgay, chartPanelThang, chartPanelNam;

    private final NumberFormat vndFormat =
            NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));

    public thongKe() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("BÁO CÁO DOANH THU KHÁCH SẠN", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(title, BorderLayout.NORTH);

        JTabbedPane tabPane = new JTabbedPane();
        tabPane.setFont(new Font("Segoe UI", Font.BOLD, 15));

        tabPane.addTab("Theo Ngày", createTabNgay());
        tabPane.addTab("Theo Tháng", createTabThang());
        tabPane.addTab("Theo Năm", createTabNam());

        add(tabPane, BorderLayout.CENTER);
    }

    // ================= TAB NGÀY =================
    private JPanel createTabNgay() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = createControlPanel();

        cboNamNgay = new JComboBox<>(new Integer[]{2023, 2024, 2025, 2026});
        cboThangNgay = new JComboBox<>();
        for (int i = 1; i <= 12; i++) cboThangNgay.addItem(i);

        JButton btnThongKe = createStyledButton("Thống kê");
        btnThongKe.addActionListener(e -> updateChartNgay());

        JButton btnPdf = createStyledButton("Xuất PDF");
        btnPdf.addActionListener(e ->
                chooseAndExport(chartPanelNgay.getChart())
        );

        top.add(new JLabel("Năm:"));
        top.add(cboNamNgay);
        top.add(new JLabel("Tháng:"));
        top.add(cboThangNgay);
        top.add(btnThongKe);
        top.add(btnPdf);

        chartPanelNgay = new ChartPanel(createEmptyChart());

        panel.add(top, BorderLayout.NORTH);
        panel.add(chartPanelNgay, BorderLayout.CENTER);

        updateChartNgay();
        return panel;
    }

    private void updateChartNgay() {
        int nam = (Integer) cboNamNgay.getSelectedItem();
        int thang = (Integer) cboThangNgay.getSelectedItem();

        Map<Integer, Double> data =
                new TreeMap<>(Optional.ofNullable(
                        hoaDonDAO.thongKeTheoNgay(thang, nam))
                        .orElse(new HashMap<>()));

        DefaultCategoryDataset ds = new DefaultCategoryDataset();
        int days = YearMonth.of(nam, thang).lengthOfMonth();

        for (int i = 1; i <= days; i++)
            ds.addValue(data.getOrDefault(i, 0.0), "Doanh thu", String.valueOf(i));

        chartPanelNgay.setChart(
                createBarChart(ds, "Doanh thu theo ngày " + thang + "/" + nam, "Ngày")
        );
    }

    // ================= TAB THÁNG =================
    private JPanel createTabThang() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = createControlPanel();

        cboNamThang = new JComboBox<>(new Integer[]{2023, 2024, 2025, 2026});

        JButton btnThongKe = createStyledButton("Thống kê");
        btnThongKe.addActionListener(e -> updateChartThang());

        JButton btnPdf = createStyledButton("Xuất PDF");
        btnPdf.addActionListener(e ->
                chooseAndExport(chartPanelThang.getChart())
        );

        top.add(new JLabel("Năm:"));
        top.add(cboNamThang);
        top.add(btnThongKe);
        top.add(btnPdf);

        chartPanelThang = new ChartPanel(createEmptyChart());

        panel.add(top, BorderLayout.NORTH);
        panel.add(chartPanelThang, BorderLayout.CENTER);

        updateChartThang();
        return panel;
    }

    private void updateChartThang() {
        int nam = (Integer) cboNamThang.getSelectedItem();

        Map<Integer, Double> data =
                new TreeMap<>(Optional.ofNullable(
                        hoaDonDAO.thongKeTheoThang(nam))
                        .orElse(new HashMap<>()));

        DefaultCategoryDataset ds = new DefaultCategoryDataset();
        for (int i = 1; i <= 12; i++)
            ds.addValue(data.getOrDefault(i, 0.0), "Doanh thu", String.valueOf(i));

        chartPanelThang.setChart(
                createBarChart(ds, "Doanh thu theo tháng năm " + nam, "Tháng")
        );
    }

    // ================= TAB NĂM =================
    private JPanel createTabNam() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel top = createControlPanel();

        JButton btnPdf = createStyledButton("Xuất PDF");
        btnPdf.addActionListener(e ->
                chooseAndExport(chartPanelNam.getChart())
        );
        top.add(btnPdf);

        chartPanelNam = new ChartPanel(createEmptyChart());

        panel.add(top, BorderLayout.NORTH);
        panel.add(chartPanelNam, BorderLayout.CENTER);

        updateChartNam();
        return panel;
    }

    private void updateChartNam() {
        Map<Integer, Double> data =
                new TreeMap<>(Optional.ofNullable(
                        hoaDonDAO.thongKeTheoNam())
                        .orElse(new HashMap<>()));

        DefaultCategoryDataset ds = new DefaultCategoryDataset();
        data.forEach((y, v) ->
                ds.addValue(v, "Doanh thu", String.valueOf(y)));

        chartPanelNam.setChart(
                createBarChart(ds, "Doanh thu theo năm", "Năm")
        );
    }

    // ================= BIỂU ĐỒ =================
    private JFreeChart createBarChart(DefaultCategoryDataset ds, String title, String xLabel) {

        JFreeChart chart = ChartFactory.createBarChart(
                title, xLabel, "Doanh thu (VND)",
                ds, PlotOrientation.VERTICAL,
                false, true, false
        );

        CategoryPlot plot = chart.getCategoryPlot();
        BarRenderer r = (BarRenderer) plot.getRenderer();

        r.setDefaultItemLabelGenerator(
                new StandardCategoryItemLabelGenerator("{2}", vndFormat));
        r.setDefaultItemLabelsVisible(true);

        NumberAxis axis = (NumberAxis) plot.getRangeAxis();
        axis.setNumberFormatOverride(vndFormat);

        return chart;
    }

    private JFreeChart createEmptyChart() {
        return ChartFactory.createBarChart(
                "", "", "", new DefaultCategoryDataset(),
                PlotOrientation.VERTICAL, false, false, false);
    }

    // ================= PDF =================
    private void chooseAndExport(JFreeChart chart) {
        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new java.io.File("ThongKeDoanhThu.pdf"));

        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            exportChartToPDF(chart, fc.getSelectedFile().getAbsolutePath());
        }
    }

    private void exportChartToPDF(JFreeChart chart, String path) {
        try {
            Document doc = new Document(PageSize.A4.rotate());
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(path));
            doc.open();

            PdfContentByte cb = writer.getDirectContent();
            Graphics2D g2 = cb.createGraphics(
                    PageSize.A4.getHeight(),
                    PageSize.A4.getWidth(),
                    new DefaultFontMapper()
            );

            chart.draw(g2,
                    new Rectangle2D.Double(0, 0,
                            PageSize.A4.getHeight(),
                            PageSize.A4.getWidth()));

            g2.dispose();
            doc.close();

            JOptionPane.showMessageDialog(this, "Xuất PDF thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Xuất PDF thất bại!");
        }
    }

    // ================= UI =================
    private JPanel createControlPanel() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        return p;
    }

    private JButton createStyledButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return b;
    }
}
