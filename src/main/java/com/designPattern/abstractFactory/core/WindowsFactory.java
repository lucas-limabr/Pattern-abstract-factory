package com.designPattern.abstractFactory.core;

import com.designPattern.abstractFactory.core.domain.Windows.WindowsButton;
import com.designPattern.abstractFactory.core.domain.Windows.WindowsKeyboard;
import com.designPattern.abstractFactory.core.domain.Windows.WindowsNotification;

public class WindowsFactory implements AbstractFactoryToolsOS{
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Notification notification() {
        return new WindowsNotification();
    }

    @Override
    public Keyboard createKeyboard() {
        return new WindowsKeyboard();
    }
}
