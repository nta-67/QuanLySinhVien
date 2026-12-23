package quanly;

import java.awt.Component;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/** Kết nối SQL Server và các hàm dùng chung cho các form. */
public class KetNoiCSDL {

    private static final String HOST = "localhost";
    private static final String DATABASE = "QuanLySinhVien";
    private static final String USER = "sa";
    private static final String PASS = "MAT_KHAU_SQL_CUA_BAN";

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:sqlserver://" + HOST
                + ";databaseName=" + DATABASE
                + ";encrypt=true;trustServerCertificate=true";
        return DriverManager.getConnection(url, USER, PASS);
    }

    /** Chạy INSERT / UPDATE / DELETE. Có lỗi thì báo cho người dùng và trả về false. */
    public static boolean thucThi(Component form, String sql, Object... thamSo) {
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ganThamSo(ps, thamSo);
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            baoLoi(form, ex);
            return false;
        }
    }

    /** Đổ kết quả SELECT vào bảng; số cột của câu SELECT phải bằng số cột của bảng. */
    public static void napBang(Component form, JTable bang, String sql, Object... thamSo) {
        DefaultTableModel model = (DefaultTableModel) bang.getModel();
        model.setRowCount(0);
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ganThamSo(ps, thamSo);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] dong = new Object[model.getColumnCount()];
                    for (int i = 0; i < dong.length; i++) {
                        dong[i] = hienThi(rs.getObject(i + 1));
                    }
                    model.addRow(dong);
                }
            }
        } catch (SQLException ex) {
            baoLoi(form, ex);
        }
    }

    /** Đổ dữ liệu vào ComboBox dạng "mã - tên"; câu SELECT lấy 2 cột: mã, tên. */
    public static void napCombo(Component form, JComboBox<String> cbo, String sql) {
        cbo.removeAllItems();
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cbo.addItem(rs.getString(1) + " - " + rs.getString(2));
            }
        } catch (SQLException ex) {
            baoLoi(form, ex);
        }
    }

    /** Lấy phần mã của mục đang chọn trong ComboBox, null nếu chưa có mục nào. */
    public static String layMa(JComboBox<String> cbo) {
        String s = (String) cbo.getSelectedItem();
        return s == null ? null : s.substring(0, s.indexOf(" - "));
    }

    /** Chọn mục có mã tương ứng trong ComboBox. */
    public static void chonMa(JComboBox<String> cbo, String ma) {
        for (int i = 0; i < cbo.getItemCount(); i++) {
            if (cbo.getItemAt(i).startsWith(ma + " - ")) {
                cbo.setSelectedIndex(i);
                return;
            }
        }
    }

    /** Ô để trống thì lưu NULL. */
    public static String rongThanhNull(String s) {
        return s.trim().isEmpty() ? null : s.trim();
    }

    public static void baoLoi(Component form, SQLException ex) {
        String m = String.valueOf(ex.getMessage());
        String low = m.toLowerCase();
        String text;
        if (low.contains("login failed") || low.contains("tcp/ip") || low.contains("cannot open database") || low.contains("connection")) {
            text = "Không kết nối được cơ sở dữ liệu.\nHãy kiểm tra SQL Server đã chạy chưa và tài khoản/mật khẩu trong file KetNoiCSDL.java.";
        } else if (low.contains("unique key")) {
            text = "Giá trị bị trùng với bản ghi khác (ví dụ email hoặc tên khoa đã tồn tại).";
        } else if (low.contains("primary key")) {
            text = "Mã này đã tồn tại, vui lòng nhập mã khác.";
        } else if (low.contains("reference constraint")) {
            text = "Không thể xóa vì dữ liệu đang được sử dụng ở bảng khác.";
        } else if (low.contains("foreign key")) {
            text = "Dữ liệu tham chiếu không hợp lệ (lớp, khoa, môn học hoặc sinh viên không tồn tại).";
        } else if (low.contains("check constraint")) {
            text = "Dữ liệu không hợp lệ (vi phạm ràng buộc của cơ sở dữ liệu).";
        } else {
            text = m;
        }
        JOptionPane.showMessageDialog(form, text, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    private static void ganThamSo(PreparedStatement ps, Object... thamSo) throws SQLException {
        for (int i = 0; i < thamSo.length; i++) {
            ps.setObject(i + 1, thamSo[i]);
        }
    }

    private static String hienThi(Object v) {
        if (v == null) {
            return "";
        }
        if (v instanceof Date) {
            return ((Date) v).toLocalDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        if (v instanceof BigDecimal) {
            return String.format("%.2f", v);
        }
        return v.toString();
    }

    /** Chạy riêng file này (Shift+F6) để thử kết nối. */
    public static void main(String[] args) {
        try (Connection c = getConnection()) {
            System.out.println("Kết nối thành công!");
        } catch (SQLException ex) {
            System.out.println("Kết nối thất bại: " + ex.getMessage());
        }
    }
}
