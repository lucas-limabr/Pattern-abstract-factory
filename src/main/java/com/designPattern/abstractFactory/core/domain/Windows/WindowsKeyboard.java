package com.designPattern.abstractFactory.core.domain.Windows;

import com.designPattern.abstractFactory.core.Keyboard;

public class WindowsKeyboard implements Keyboard {
    @Override
    public String useShortcut(String keys) {
        return "Atalho de teclado do Windows acionado";
    }
}
