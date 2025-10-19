

abstract class Area {
    protected String name;
    protected int occupants = 0;
    protected boolean[] lights = new boolean[3]; // index 0 -> light 1

    Area(String name) { this.name = name; }

    public String getName() { return name; }

    public synchronized void addOccupants(int n) {
        for (int i = 0; i < n; i++) {
            occupants++;
        }
    }

    public synchronized void removeOccupants(int n) {
        for (int i = 0; i < n; i++) {
            if (occupants > 0) occupants--;
            else break;
        }
    }

    public void switchOnLight(int lightNumber) {
        lights[lightNumber - 1] = true;
    }

    public void switchOffLight(int lightNumber) {
        lights[lightNumber - 1] = false;
    }

    public String report() {
        StringBuilder sb = new StringBuilder();
        sb.append("Area: ").append(name).append(System.lineSeparator());
        sb.append("Occupants: ").append(occupants).append(System.lineSeparator());
        for (int i = 0; i < lights.length; i++) {
            sb.append("Light ").append(i + 1).append(": ").append(lights[i] ? "ON" : "OFF").append(System.lineSeparator());
        }
        return sb.toString();
    }
}
