package com.bot_xopek.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.ScreenUtils;
import com.bot_xopek.game.MainGame;
import com.bot_xopek.game.ui.Button;
import com.bot_xopek.game.ui.Image;

/** First screen of the application. Displayed after the application is created. */
public class FirstScreen extends BaseScreen {
    public FirstScreen (MainGame game) {
    super(game);
}
    @Override
    public  void  show() {
        images.clear();
        images.add(new Image(0, 0, viewport.getWorldWidth(), viewport.getWorldHeight(), 0.2f, "zzamay.png"));
        images.add(new Image(viewport.getWorldWidth()/2-viewport.getWorldWidth()/5.106f/2, viewport.getWorldHeight()/1.739f, viewport.getWorldWidth()/5.106f, viewport.getWorldHeight()/2.872f, "zamay.png"));
        buttons.clear();
        buttons.add(new Button(viewport.getWorldWidth()/2-200, viewport.getWorldHeight()/1.6875f, 400, 100, "button.png", null));
        buttons.add(new Button(viewport.getWorldWidth()/2 - viewport.getWorldWidth()/4.8f/2, viewport.getWorldHeight()/8, viewport.getWorldWidth()/4.8f, viewport.getWorldHeight()/10.8f, "exitbutton.png", () -> Gdx.app.exit()));


        game.backgroundMusic.setLooping(true); // Чтобы музыка играла по кругу 🔁
        game.backgroundMusic.play();
        game.backgroundMusic.setVolume(0.001f);
    }
    @Override
    public void render(float delta) {
        ScreenUtils.clear(0f, 153/255f, 81/255f, 1);
        super.render(delta);
    }
}
