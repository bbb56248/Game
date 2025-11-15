package org.itstep.mystat.mvc.view;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SpringLayout;

import org.itstep.mystat.mvc.controller.Controller;
import org.itstep.mystat.mvc.my_interface.LoggingErrorAndShowingMessage;

public class Window implements LoggingErrorAndShowingMessage {

	private Controller controller;

	private JFrame frame = new JFrame();
	private Container contentPane = new Container();
	private SpringLayout layout = new SpringLayout();
	private JLabel label = new JLabel();
	private JButton yes = new JButton();
	private JButton no = new JButton();

	private JLabel question;
	private BufferedImage butnIcon;
	private JButton butn1;
	private JButton butn2;
	private JButton butn3;

	public Window(Controller controller) {
		this.controller = controller;
	}

	public void createStartWindow() {
		frame.setSize(530, 300);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setTitle(controller.getGameName());

		contentPane = frame.getContentPane();
		contentPane.setLayout(layout);

//		label.setText("Поиграем?");

		Font labelFont = label.getFont();
		label.setFont(new Font(labelFont.getName(), Font.PLAIN, 60));
		contentPane.add(label);
//		layout.putConstraint(SpringLayout.NORTH, label, 60, SpringLayout.NORTH, contentPane);
		layout.putConstraint(SpringLayout.VERTICAL_CENTER, label, 0, SpringLayout.VERTICAL_CENTER, contentPane);
		layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, label, 0, SpringLayout.HORIZONTAL_CENTER, contentPane);

		ImageIcon appIcon = new ImageIcon("src/img/background.jpg");
		label.setIcon(appIcon);

		yes.setText("Да");
		yes.setPreferredSize(new Dimension(230, 40));
		contentPane.add(yes);
		layout.putConstraint(SpringLayout.WEST, yes, 20, SpringLayout.WEST, contentPane);
		layout.putConstraint(SpringLayout.SOUTH, yes, -20, SpringLayout.SOUTH, contentPane);
		yes.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					createGameWindow();
				} catch (IOException e1) {
					handleError(e1);
				}
			}
		});

		no.setText("Нет");
		no.setPreferredSize(new Dimension(230, 40));
		contentPane.add(no);
		layout.putConstraint(SpringLayout.WEST, no, 20, SpringLayout.EAST, yes);
		layout.putConstraint(SpringLayout.SOUTH, no, -20, SpringLayout.SOUTH, contentPane);
		no.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				frame.dispose();
			}
		});

		frame.setVisible(true);
	}

	private void createGameWindow() throws IOException {
		label.setVisible(false);
		yes.setVisible(false);
		no.setVisible(false);

		question = new JLabel(controller.getQuestion());
		Font questionFont = question.getFont();
		question.setFont(new Font(questionFont.getName(), Font.PLAIN, 60));
		contentPane.add(question);
		layout.putConstraint(SpringLayout.NORTH, question, 10, SpringLayout.NORTH, contentPane);
		layout.putConstraint(SpringLayout.HORIZONTAL_CENTER, question, 0, SpringLayout.HORIZONTAL_CENTER, contentPane);

		butnIcon = ImageIO.read(new File(controller.getVariantAnswer()));
		butn1 = new JButton("0", new ImageIcon(butnIcon));
		butn1.setPreferredSize(new Dimension(150, 150));
		contentPane.add(butn1);
		layout.putConstraint(SpringLayout.WEST, butn1, 20, SpringLayout.WEST, contentPane);
		layout.putConstraint(SpringLayout.SOUTH, butn1, -20, SpringLayout.SOUTH, contentPane);
		butn1.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				check(e);
			}
		});

		butnIcon = ImageIO.read(new File(controller.getVariantAnswer()));
		butn2 = new JButton("1", new ImageIcon(butnIcon));
		butn2.setPreferredSize(new Dimension(150, 150));
		contentPane.add(butn2);
		layout.putConstraint(SpringLayout.WEST, butn2, 20, SpringLayout.EAST, butn1);
		layout.putConstraint(SpringLayout.SOUTH, butn2, -20, SpringLayout.SOUTH, contentPane);
		butn2.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				check(e);
			}
		});

		butnIcon = ImageIO.read(new File(controller.getVariantAnswer()));
		butn3 = new JButton("2", new ImageIcon(butnIcon));
		butn3.setPreferredSize(new Dimension(150, 150));
		contentPane.add(butn3);
		layout.putConstraint(SpringLayout.WEST, butn3, 20, SpringLayout.EAST, butn2);
		layout.putConstraint(SpringLayout.SOUTH, butn3, -20, SpringLayout.SOUTH, contentPane);
		butn3.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				check(e);
			}
		});
	}

	private void refreshWindow() throws IOException {
		question.setText(controller.getQuestion());
		butnIcon = ImageIO.read(new File(controller.getVariantAnswer()));
		butn1.setIcon(new ImageIcon(butnIcon));
		butnIcon = ImageIO.read(new File(controller.getVariantAnswer()));
		butn2.setIcon(new ImageIcon(butnIcon));
		butnIcon = ImageIO.read(new File(controller.getVariantAnswer()));
		butn3.setIcon(new ImageIcon(butnIcon));
	}

	private void check(ActionEvent e) {
		if (controller.checkAnswer(((JButton) e.getSource()).getText())) {
			if (controller.checkNumberRepetitions()) {
				frame.dispose();
			} else {
				try {
					refreshWindow();
				} catch (IOException e1) {
					handleError(e1);
				}
			}
		}
	}

	private void handleError(IOException e) {
		logErrorAndShowMessage(e, "Игра: Ошибка при загрузке картинки\n( " + e.getMessage() + " )");
		frame.dispose();
	}

}
