public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven() {
        return 40;
    };

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int minutesInOven) {
        final int remainingMinutes = expectedMinutesInOven() - minutesInOven;
        if (remainingMinutes < 0) {
            throw new IllegalArgumentException(
            String.format(
                "A receita já ultrapassou o tempo em %d minutos.",
                -remainingMinutes
            )
        );
        }
        return remainingMinutes;
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layers) {
        if (layers < 0) {
            throw new IllegalArgumentException("Número de camadas não pode ser negativo.");
        };
        return (layers * 2);
    };

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int layers, int minutes) {
        return (preparationTimeInMinutes(layers) + minutes);
    }
}
