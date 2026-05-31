package com.bot_xopek.game.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.Input.Buttons;

public class Button {
    // Интерфейс для лямбда выражения
    public interface ClickListener {
        void onClick();
    }
    private ClickListener listener;
    float delta;
    // Расположенние кнопки Изначальное/Текущее
    float x, xCur;
    float y, yCur;

    // Высота кнопки Изначальный/Текущий/Минимальный/Максимальный/При нажатии
    public float height, hCur, hMin, hMax, hEnd;
    // Ширина кнопки Изначальный/Текущий/Минимальный/Максимальный/При нажатии
    public float width, wCur, wMin, wMax, wEnd;

    Rectangle rect;
    Texture texture;

    //если false - кнопка разморожена тобишь АКТИВНА
    public boolean freeze = true;

    //если true - Кнопка зажата
    public boolean buttonActive = false;
    //если true - Кнопка нажата ОКОНЧАТЕЛЬНО
    public boolean pressButton = false;
    //если true - Все кнопки перестают работать
    public static boolean allButtonsStop = false;
    //если true - Кнопка завершила работу
    public boolean workEnd = false;

    boolean mouseOnButton = false;

    // Создаем кнопку и её хитбокс
    public Button(float x, float y, float width, float height, String text, ClickListener listener) {

        this.listener = listener;

        this.x = xCur = x;
        this.y = yCur = y;
        this.width = wCur = width; wMin = width *0.9f; wMax = width * 1.1f; wEnd = width * 0.8f;
        this.height = hCur = height; hMin = height *0.9f; hMax = height * 1.1f; hEnd = height * 0.8f;

        rect = new Rectangle(x, y, width, height);
        texture = new Texture(text);
    }
    // Логика поведения кнопки
    public void render(Vector3 touch, float delta) {
        workEnd = false;
        this.delta = delta;
        //Проверка находится ли курсор на кнопке и возможна ли работа кнопки
        if(rect.contains(touch.x, touch.y)) {
            mouseOnButton = true;

            if(!allButtonsStop) {
                //Размораживаем кнопку
                freeze = false;
                //Нажатие кнопки в данный момент
                if (Gdx.input.isButtonJustPressed(Buttons.LEFT)) {
                    buttonActive = true;
                }
                //ЕСЛИ НАЖАТИЕ ЗАКОНЧИЛОСЬ В МОМЕНТ НАХОЖДЕНИЯ В КНОПКЕ
                if (buttonActive && !Gdx.input.isButtonPressed(Buttons.LEFT)) {
                    buttonActive = false;
                    allButtonsStop = true;
                    pressButton = true;
                }
                //Уменьшаем при зажатии
                if (buttonActive && (hCur > hMin || wCur > wMax)) {
                    sizeDown(wMin, hMin);
                }
                //Увеличиваем при отсутствии зажатия
                else if (!pressButton && (hMax > hCur || wMax > wMin)) {
                    sizeUp(wMax, hMax);
                }
        }
        // Если отвели мышку (Грубо говоря)
        } else {
            mouseOnButton = false;
            //Замораживаем кнопку
            freeze = true;
        }
        //Если кнопка заморожена
        if (freeze && !pressButton) {
            if (hCur > height || wCur > width) {
                sizeDown(width, height);
            }
            if (hCur < height || wCur < width) {
                sizeUp(width, height);
            }
            //выключаем активность при ненаведении
            if (buttonActive && !Gdx.input.isButtonPressed(Buttons.LEFT)) {
                buttonActive = false;
            }
        }
        //Если кнопка нажата ОКОНЧАТЕЛЬНО
        if (allButtonsStop && pressButton) {

            if (wCur > wMin || hCur > hMin) {
                sizeDown(wEnd, hEnd);
            } else {
                allButtonsStop = false;
                pressButton = false;
                workEnd = true;
                if (listener != null) {
                    listener.onClick();
                }
            }
        }
    }
    // Отрисовка кнопки
    public void draw(SpriteBatch batch) {
        batch.draw(texture,xCur, yCur, wCur, hCur);
    }
    //Получаем состояние наведения (Для курсора)
    public boolean onMouse() {
        return mouseOnButton;
    }
    // Увеличение кнопки до Нужного размера
    private void sizeUp(float targetW, float targetH) {
        hCur += (targetH-hCur) * 10f * delta;
        wCur += (targetW-wCur) * 10f * delta;
        xCur = x - ((wCur-width)/2f);
        yCur = y - ((hCur-height)/2f);
    }
    // Уменьшение кнопки до Нужного размера
    private void sizeDown(float targetW, float targetH) {
        hCur -= (hCur-targetH) * 20f * delta;
        wCur -= (wCur-targetW) * 20f * delta;
        xCur = x - ((wCur-width)/2f);
        yCur = y - ((hCur-height)/2f);

    }
}
