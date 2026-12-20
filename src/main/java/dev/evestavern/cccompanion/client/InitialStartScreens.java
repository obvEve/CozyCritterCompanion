package dev.evestavern.cccompanion.client;

public enum InitialStartScreens {
    GENDER("wildfire_gender"),
    IRIS_SHADERS("iris");

    private final String requiredMod;

    InitialStartScreens(String requiredMod) {
        this.requiredMod = requiredMod;
    }

    public String getRequiredMod() {
        return requiredMod;
    }
}
