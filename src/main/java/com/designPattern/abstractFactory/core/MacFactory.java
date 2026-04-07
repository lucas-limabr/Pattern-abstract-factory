package com.designPattern.abstractFactory.core;

import com.designPattern.abstractFactory.core.Button;
import com.designPattern.abstractFactory.core.domain.Mac.MacButton;
import com.designPattern.abstractFactory.core.domain.Mac.MacKeyboard;
import com.designPattern.abstractFactory.core.domain.Mac.MacNotification;

public class MacFactory implements AbstractFactoryToolsOS{
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Notification notification() {
        return new MacNotification();
    }

    @Override
    public Keyboard createKeyboard() {
        return new MacKeyboard();
    }
}
