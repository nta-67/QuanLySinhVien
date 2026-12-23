package quanly;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** File chạy chính: mở form đăng nhập. */
public class QuanLy {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
            // dùng giao diện mặc định
        }
        SwingUtilities.invokeLater(() -> new DangNhap().setVisible(true));
    }
}
