package com.designPattern.abstractFactory.core;

public interface AbstractFactoryToolsOS {

    Button createButton();

    Notification notification();

    Keyboard createKeyboard();
}
