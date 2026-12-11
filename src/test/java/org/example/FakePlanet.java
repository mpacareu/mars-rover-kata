package org.example;

public class FakePlanet extends Planet {

    private boolean fakeValue;

    @Override
    public boolean isValidPosition(RoverPosition position) {
        return fakeValue;
    }

    public void setFakeValue(boolean fakeValue) {
        this.fakeValue = fakeValue;
    }
}
