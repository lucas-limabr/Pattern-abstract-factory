package com.designPattern.abstractFactory.core.domain.Mac;

import com.designPattern.abstractFactory.core.Keyboard;

public class MacKeyboard implements Keyboard {
    @Override
    public String useShortcut(String keys) {
        return "Atalho de teclado do MacOS acionado";
    }
}
