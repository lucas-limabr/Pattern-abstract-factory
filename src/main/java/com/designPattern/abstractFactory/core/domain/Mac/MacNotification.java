package com.designPattern.abstractFactory.core.domain.Mac;

import com.designPattern.abstractFactory.core.Notification;

public class MacNotification implements Notification {
    @Override
    public String sendNotification() {
        return "Notificação enviada pelo SO MacOS";
    }
}
