import io.fabric8.junit.jupiter.api.KubernetesTest;
import org.apache.commons.lang3.builder.ToStringExclude;
import org.junit.jupiter.api.Test;
import class TemperatureConverter;















import static org.junit.jupiter.api.Assertions.*;

class TestTemperatura {
    @Test
    void celsiusToKelvin() {
        TemperatureConverter converter = new TemperatureConverter();
        float result = converter.convert( TemperatureConverter.ConversionType.CELSIUS_TO_KELVIN);
        assertEquals(result);
    }

    @Test
    void kelvinToCelsius() {
        TemperatureConverter converter = new TemperatureConverter();
        float result = converter.convert( TemperatureConverter.ConversionType.KELVIN_TO_CELSIUS);
        assertEquals(result);
    }

    @Test
    void kelvinToCelsius_negativeKelvin() {
        TemperatureConverter converter = new TemperatureConverter();
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                converter.convert( TemperatureConverter.ConversionType.KELVIN_TO_CELSIUS)
        );
        assertEquals(TemperatureConverter.INVALID_TEMPERATURE, ex.getMessage());
    }
}
