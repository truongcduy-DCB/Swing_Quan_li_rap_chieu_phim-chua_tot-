package GUI;

import java.awt.Color;

import javax.swing.JDialog;
import javax.swing.JPanel;

public class TaoHoaDon_GUI extends JDialog {
//HoaDon_create-Ve_capnhatmadondat-Ve_laytheolichchieu-LichChieu_laytatca-DonDatVe_tao
	public TaoHoaDon_GUI() {
		super();
		setSize(1100, 700);
		setLocationRelativeTo(null);
		setBackground(Color.white);

		JPanel p = new DatVe_GUI();
		add(p);
		setVisible(true);
	}

}
