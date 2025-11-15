package org.itstep.mystat.mvc.model;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Game {

	public static final String NAME = "Изучаем животных";
	private static final List<String> ANIMAL_NAMES = Arrays.asList("Верблюд", "Дельфин", "Заяц", "Зебра", "Корова",
			"Кот", "Лев", "Лошадь", "Медведь", "Носорог", "Слон", "Страус", "Тигр", "Крокодил", "Жираф");
	private int[] arrIndexAnswerVariants = new int[3];
	private int numberAnswerVariants;
	private int correctAnswerIndex;
	private int numberRepetitions;

	public int getCorrectAnswerIndex() {
		return correctAnswerIndex;
	}

	public int getNumberRepetitions() {
		return numberRepetitions;
	}

	public void incNumberRepetitions() {
		numberRepetitions++;
	}

	public String createQuestion() {
		create3RandomIndex();
		correctAnswerIndex = new Random().nextInt(arrIndexAnswerVariants.length);
		return "Где " + ANIMAL_NAMES.get(arrIndexAnswerVariants[correctAnswerIndex]) + "?";
	}

	public String createVariantAnswer() {
		if (numberAnswerVariants == 3) {
			numberAnswerVariants = 0;
		}
		numberAnswerVariants++;
		return "src/img/" + ANIMAL_NAMES.get(arrIndexAnswerVariants[numberAnswerVariants - 1]) + ".png";
	}

	private void create3RandomIndex() {
		arrIndexAnswerVariants[0] = new Random().nextInt(ANIMAL_NAMES.size());
		arrIndexAnswerVariants[1] = new Random().nextInt(ANIMAL_NAMES.size());
		while (arrIndexAnswerVariants[0] == arrIndexAnswerVariants[1]) {
			arrIndexAnswerVariants[1] = new Random().nextInt(ANIMAL_NAMES.size());
		}
		arrIndexAnswerVariants[2] = new Random().nextInt(ANIMAL_NAMES.size());
		while ((arrIndexAnswerVariants[0] == arrIndexAnswerVariants[2])
				|| (arrIndexAnswerVariants[1] == arrIndexAnswerVariants[2])) {
			arrIndexAnswerVariants[2] = new Random().nextInt(ANIMAL_NAMES.size());
		}
	}

}
