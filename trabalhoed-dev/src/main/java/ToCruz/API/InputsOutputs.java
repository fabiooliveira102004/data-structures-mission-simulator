package ToCruz.API;

public class InputsOutputs {
    private String name;

    public InputsOutputs(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "EntradasSaidas{" +
                "name='" + name + '\'' +
                '}';
    }
}
