package org.itstep.mystat.mvc.controller;

import org.itstep.mystat.mvc.model.Game;

public class Controller {

	private Game game;

	public Controller(Game game) {
		this.game = game;
	}

	public String getGameName() {
		return Game.NAME;
	}

	public String getQuestion() {
		return game.createQuestion();
	}

	public String getVariantAnswer() {
		return game.createVariantAnswer();
	}

	public boolean checkAnswer(String answer) {
		if (game.getCorrectAnswerIndex() == Integer.valueOf(answer)) {
			game.incNumberRepetitions();
			return true;
		}
		return false;
	}

	public boolean checkNumberRepetitions() {
		if (game.getNumberRepetitions() == 10) {
			return true;
		}
		return false;
	}

}
