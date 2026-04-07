package com.designPattern.abstractFactory.core;

public class OperatingSystemTools {

    private final Keyboard keyboard;
    private final Notification notification;
    private final Button button;

    public OperatingSystemTools(AbstractFactoryToolsOS abstractFactory)
    {
        this.keyboard = abstractFactory.createKeyboard();
        this.notification = abstractFactory.notification();
        this.button = abstractFactory.createButton();
    }

    public String useKeyboard(String keys)
    {
        return this.keyboard.useShortcut(keys);
    }

    public String sendNotification()
    {
        return this.notification.sendNotification();
    }

    public String renderButton()
    {
        return this.button.renderButton();
    }
}
