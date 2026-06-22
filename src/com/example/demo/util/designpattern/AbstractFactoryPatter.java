package com.example.demo.util.designpattern;
interface Button {
    void render();
}

class WindowsButton implements Button {
    public void render() { System.out.println("Windows Button"); }
}

class MacOSButton implements Button {
    public void render() { System.out.println("MacOS Button"); }
}

interface GUIFactory {
    Button createButton();
 
}

class WindowsFactory implements GUIFactory {
    public Button createButton() { return new WindowsButton(); }
}

class MacOSFactory implements GUIFactory {
    public Button createButton() { return new MacOSButton(); }
}

public class AbstractFactoryPatter {
    public static void main(String[] args) {
        GUIFactory factory = new WindowsFactory();
        Button button = factory.createButton();
        button.render();
    }
}
