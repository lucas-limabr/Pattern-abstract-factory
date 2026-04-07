package com.designPattern.abstractFactory.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.security.Key;

import static org.junit.jupiter.api.Assertions.*;

class OperatingSystemToolsTest {

    AbstractFactoryToolsOS abstractFactory;
    OperatingSystemTools operatingSystemTools;

    @Test
    @DisplayName("Deve acionar o atalho de teclado do Windows")
    void useKeyboardWindows() {
        abstractFactory = new WindowsFactory();
        operatingSystemTools = new OperatingSystemTools(abstractFactory);

        assertEquals("Atalho de teclado do Windows acionado", operatingSystemTools.useKeyboard("Ctrl + C"));
    }

    @Test
    @DisplayName("Deve acionar o atalho de teclado do MacOS")
    void useKeyboardMac() {
        abstractFactory = new MacFactory();
        operatingSystemTools = new OperatingSystemTools(abstractFactory);

        assertEquals("Atalho de teclado do MacOS acionado", operatingSystemTools.useKeyboard("Ctrl + C"));
    }

    @Test
    @DisplayName("Deve enviar notificação do Windows")
    void sendNotificationWindows() {

        abstractFactory = new WindowsFactory();
        operatingSystemTools = new OperatingSystemTools(abstractFactory);

        assertEquals("Notificação enviada pelo OS Windows", operatingSystemTools.sendNotification());
    }

    @Test
    @DisplayName("Deve enviar notificação do MacOS")
    void sendNotificationMac() {

        abstractFactory = new MacFactory();
        operatingSystemTools = new OperatingSystemTools(abstractFactory);

        assertEquals("Notificação enviada pelo SO MacOS", operatingSystemTools.sendNotification());
    }

    @Test
    @DisplayName("Deve renderizar um botão no estilo do Windows")
    void renderButtonWindows() {

        abstractFactory = new WindowsFactory();
        operatingSystemTools = new OperatingSystemTools(abstractFactory);

        assertEquals("Botão renderizado na interface gráfica do OS Windows", operatingSystemTools.renderButton());
    }

    @Test
    @DisplayName("Deve renderizar um botão no estilo do MacOS")
    void renderButtonMac() {

        abstractFactory = new MacFactory();
        operatingSystemTools = new OperatingSystemTools(abstractFactory);

        assertEquals("Botão renderizado na interface gráfica do OS MacOS", operatingSystemTools.renderButton());
    }
}