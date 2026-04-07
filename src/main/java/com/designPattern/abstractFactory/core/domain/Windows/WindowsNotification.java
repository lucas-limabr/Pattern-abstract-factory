package com.designPattern.abstractFactory.core.domain.Windows;

import com.designPattern.abstractFactory.core.Notification;

public class WindowsNotification implements Notification {

    @Override
    public String sendNotification() {
        return "Notificação enviada pelo OS Windows";
    }
}
