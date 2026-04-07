package com.designPattern.abstractFactory.core.domain.Windows;

import com.designPattern.abstractFactory.core.Button;

public class WindowsButton implements Button {
    @Override
    public String renderButton() {
        return "Botão renderizado na interface gráfica do OS Windows";
    }
}
