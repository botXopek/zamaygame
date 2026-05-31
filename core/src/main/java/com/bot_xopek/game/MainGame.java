package com.bot_xopek.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.bot_xopek.game.screens.FirstScreen;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class MainGame extends Game {
    SpriteBatch batch;
    public BitmapFont font;
    public Music backgroundMusic;
    @Override
    public void create() {
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(2f);
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("ZAMAY_-_Porokh_70419606.mp3"));
        this.setScreen(new FirstScreen(this));
    }
    public SpriteBatch getBatch() {
        return batch;
    }
}
