package com.designPattern.abstractFactory.core.domain.Mac;

import com.designPattern.abstractFactory.core.Button;

public class MacButton implements Button {

    @Override
    public String renderButton() {
        return "Botão renderizado na interface gráfica do OS MacOS";
    }
}
