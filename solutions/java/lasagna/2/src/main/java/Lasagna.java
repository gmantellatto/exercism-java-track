public class Lasagna {
    public int expectedMinutesInOven() {
        return 40;
    };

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

    public int preparationTimeInMinutes(int layers) {
        if (layers < 0) {
            throw new IllegalArgumentException("Número de camadas não pode ser negativo.");
        };
        return (layers * 2);
    };

    public int totalTimeInMinutes(int layers, int minutes) {
        return (preparationTimeInMinutes(layers) + minutes);
    }
}
