package quanly;

import java.math.BigDecimal;
import javax.swing.JOptionPane;

public class QuanLyKetQua extends javax.swing.JFrame {

    public QuanLyKetQua() {
        initComponents();
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienDongDangChon();
            }
        });
        napCombo();
        napBang();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTieuDe = new javax.swing.JLabel();
        lblTimKiem = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        btnTatCa = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        lblSV = new javax.swing.JLabel();
        cboSV = new javax.swing.JComboBox<>();
        lblMH = new javax.swing.JLabel();
        cboMH = new javax.swing.JComboBox<>();
        lblHocKy = new javax.swing.JLabel();
        cboHocKy = new javax.swing.JComboBox<>();
        lblNamHoc = new javax.swing.JLabel();
        txtNamHoc = new javax.swing.JTextField();
        lblQT = new javax.swing.JLabel();
        txtQT = new javax.swing.JTextField();
        lblThi = new javax.swing.JLabel();
        txtThi = new javax.swing.JTextField();
        lblTongKet = new javax.swing.JLabel();
        lblTK = new javax.swing.JLabel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Quản lý điểm");

        lblTieuDe.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTieuDe.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTieuDe.setText("QUẢN LÝ ĐIỂM");

        lblTimKiem.setText("Từ khóa tìm kiếm:");

        txtSearch.addActionListener(this::txtSearchActionPerformed);

        btnTimKiem.setText("Tìm kiếm");
        btnTimKiem.addActionListener(this::btnTimKiemActionPerformed);

        btnTatCa.setText("Hiện tất cả");
        btnTatCa.addActionListener(this::btnTatCaActionPerformed);

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã SV", "Họ tên", "Mã môn", "Tên môn", "Học kỳ", "Năm học", "Điểm QT", "Điểm thi", "Điểm TK"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setFillsViewportHeight(true);
        table.setRowHeight(24);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(table);

        lblSV.setText("Sinh viên:");

        lblMH.setText("Môn học:");

        lblHocKy.setText("Học kỳ:");

        cboHocKy.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3" }));

        lblNamHoc.setText("Năm học (vd 2025-2026):");

        txtNamHoc.setText("2025-2026");

        lblQT.setText("Điểm quá trình (0-10):");

        lblThi.setText("Điểm thi (0-10):");

        lblTongKet.setText("Điểm tổng kết:");

        lblTK.setText("(tự tính: 30% quá trình + 70% thi)");

        btnThem.setText("Thêm");
        btnThem.addActionListener(this::btnThemActionPerformed);

        btnSua.setText("Sửa");
        btnSua.addActionListener(this::btnSuaActionPerformed);

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(this::btnXoaActionPerformed);

        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTieuDe, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTimKiem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTimKiem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTatCa)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1040, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSV)
                            .addComponent(lblHocKy)
                            .addComponent(lblQT)
                            .addComponent(lblTongKet))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cboSV, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                            .addComponent(cboHocKy, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                            .addComponent(txtQT, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                            .addComponent(lblTK, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMH)
                            .addComponent(lblNamHoc)
                            .addComponent(lblThi))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cboMH, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                            .addComponent(txtNamHoc, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                            .addComponent(txtThi, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTieuDe)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTimKiem)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem)
                    .addComponent(btnTatCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSV)
                    .addComponent(cboSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblMH)
                    .addComponent(cboMH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHocKy)
                    .addComponent(cboHocKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNamHoc)
                    .addComponent(txtNamHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblQT)
                    .addComponent(txtQT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblThi)
                    .addComponent(txtThi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTongKet)
                    .addComponent(lblTK))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnLamMoi))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        napBang();
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        napBang();
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void btnTatCaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTatCaActionPerformed
        txtSearch.setText("");
        napBang();
    }//GEN-LAST:event_btnTatCaActionPerformed

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        if (!cboSV.isEnabled()) {
            JOptionPane.showMessageDialog(this, "Đang chọn một dòng trong bảng. Bấm \"Làm mới\" trước khi thêm mới.");
            return;
        }
        if (hopLe() && KetNoiCSDL.thucThi(this,
                "INSERT INTO DIEM(DiemQuaTrinh, DiemThi, MaSV, MaMH, HocKy, NamHoc) VALUES(?,?,?,?,?,?)",
                diem(txtQT.getText()), diem(txtThi.getText()), KetNoiCSDL.layMa(cboSV), KetNoiCSDL.layMa(cboMH),
                Integer.valueOf((String) cboHocKy.getSelectedItem()), txtNamHoc.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Thêm điểm thành công.");
            lamMoi();
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        if (table.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn điểm cần sửa trong bảng.");
            return;
        }
        if (hopLe() && KetNoiCSDL.thucThi(this,
                "UPDATE DIEM SET DiemQuaTrinh=?, DiemThi=? WHERE MaSV=? AND MaMH=? AND HocKy=? AND NamHoc=?",
                diem(txtQT.getText()), diem(txtThi.getText()), KetNoiCSDL.layMa(cboSV), KetNoiCSDL.layMa(cboMH),
                Integer.valueOf((String) cboHocKy.getSelectedItem()), txtNamHoc.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Cập nhật điểm thành công.");
            lamMoi();
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        if (table.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn điểm cần xóa trong bảng.");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this, "Xóa điểm môn " + o(2) + " của sinh viên " + o(0) + "?",
                "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (chon == JOptionPane.YES_OPTION && KetNoiCSDL.thucThi(this,
                "DELETE FROM DIEM WHERE MaSV=? AND MaMH=? AND HocKy=? AND NamHoc=?",
                o(0), o(2), Integer.valueOf(o(4)), o(5))) {
            JOptionPane.showMessageDialog(this, "Đã xóa điểm.");
            lamMoi();
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        lamMoi();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void napCombo() {
        KetNoiCSDL.napCombo(this, cboSV, "SELECT MaSV, HoTen FROM SINHVIEN ORDER BY MaSV");
        KetNoiCSDL.napCombo(this, cboMH, "SELECT MaMH, TenMH FROM MONHOC ORDER BY MaMH");
    }

    private void napBang() {
        String tuKhoa = "%" + txtSearch.getText().trim() + "%";
        KetNoiCSDL.napBang(this, table,
                "SELECT d.MaSV, sv.HoTen, d.MaMH, mh.TenMH, d.HocKy, d.NamHoc, d.DiemQuaTrinh, d.DiemThi, d.DiemTongKet "
                + "FROM DIEM d JOIN SINHVIEN sv ON d.MaSV = sv.MaSV JOIN MONHOC mh ON d.MaMH = mh.MaMH "
                + "WHERE d.MaSV LIKE ? OR sv.HoTen LIKE ? OR mh.TenMH LIKE ? ORDER BY d.MaSV, d.MaMH", tuKhoa, tuKhoa, tuKhoa);
    }

    private String o(int cot) {
        return table.getValueAt(table.getSelectedRow(), cot).toString();
    }

    private void hienDongDangChon() {
        if (table.getSelectedRow() < 0) {
            return;
        }
        KetNoiCSDL.chonMa(cboSV, o(0));
        KetNoiCSDL.chonMa(cboMH, o(2));
        cboHocKy.setSelectedItem(o(4));
        txtNamHoc.setText(o(5));
        txtQT.setText(o(6));
        txtThi.setText(o(7));
        lblTK.setText(o(8));
        moKhoa(false);
    }

    private void lamMoi() {
        napCombo();
        cboHocKy.setSelectedIndex(0);
        txtNamHoc.setText("2025-2026");
        txtQT.setText("");
        txtThi.setText("");
        lblTK.setText("(tự tính: 30% quá trình + 70% thi)");
        moKhoa(true);
        table.clearSelection();
        txtSearch.setText("");
        napBang();
    }

    /** Kiểm tra dữ liệu nhập, sai thì báo và trả về false. */
    private boolean hopLe() {
        if (cboSV.getSelectedItem() == null || cboMH.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Cần có sinh viên và môn học trước khi nhập điểm.");
            return false;
        }
        if (!txtNamHoc.getText().trim().matches("\\d{4}-\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Năm học phải có dạng 2025-2026.");
            return false;
        }
        try {
            diem(txtQT.getText());
            diem(txtThi.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Điểm phải là số từ 0 đến 10.");
            return false;
        }
        return true;
    }

    /** Đổi chữ thành điểm; để trống là chưa có điểm (null), sai hoặc ngoài 0-10 thì ném NumberFormatException. */
    private static BigDecimal diem(String s) {
        if (s.trim().isEmpty()) {
            return null;
        }
        BigDecimal d = new BigDecimal(s.trim().replace(',', '.'));
        if (d.signum() < 0 || d.compareTo(BigDecimal.TEN) > 0) {
            throw new NumberFormatException();
        }
        return d;
    }

    /** Sinh viên, môn, học kỳ, năm học là khóa chính nên không cho đổi khi đang sửa. */
    private void moKhoa(boolean mo) {
        cboSV.setEnabled(mo);
        cboMH.setEnabled(mo);
        cboHocKy.setEnabled(mo);
        txtNamHoc.setEnabled(mo);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnTatCa;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboHocKy;
    private javax.swing.JComboBox<String> cboMH;
    private javax.swing.JComboBox<String> cboSV;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHocKy;
    private javax.swing.JLabel lblMH;
    private javax.swing.JLabel lblNamHoc;
    private javax.swing.JLabel lblQT;
    private javax.swing.JLabel lblSV;
    private javax.swing.JLabel lblTK;
    private javax.swing.JLabel lblThi;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JLabel lblTimKiem;
    private javax.swing.JLabel lblTongKet;
    private javax.swing.JTable table;
    private javax.swing.JTextField txtNamHoc;
    private javax.swing.JTextField txtQT;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtThi;
    // End of variables declaration//GEN-END:variables
}
