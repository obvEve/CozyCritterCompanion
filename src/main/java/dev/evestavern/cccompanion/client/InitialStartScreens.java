package dev.evestavern.cccompanion.client;

import dev.evestavern.cccompanion.client.gui.InitialStartScreen;
import java.util.function.Consumer;

public enum InitialStartScreens {
    GENDER("wildfire_gender", null),
    IRIS_SHADERS("iris", null);

    private final String requiredMod;
    private final Consumer<?> consumer;

    InitialStartScreens(String requiredMod, Consumer<InitialStartScreen> interfaceConsumer) {
        this.requiredMod = requiredMod;
        this.consumer = interfaceConsumer;
    }

    public String getRequiredMod() {
        return requiredMod;
    }

    public Consumer<?> getConsumer() {
        return consumer;
    }
}
