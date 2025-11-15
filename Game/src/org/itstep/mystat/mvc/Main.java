package org.itstep.mystat.mvc;

import org.itstep.mystat.mvc.controller.Controller;
import org.itstep.mystat.mvc.model.Game;
import org.itstep.mystat.mvc.view.Window;

public class Main {

	public static void main(String[] args) {
		Game game = new Game();
		Controller controller = new Controller(game);
		Window window = new Window(controller);
		window.createStartWindow();
	}

}
