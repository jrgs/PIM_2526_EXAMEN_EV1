import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;
class TemperatureConverterTest {

    @DisplayName("conversion type null must throw exception")
    @Test
    void TestNullValues() throws NoSuchFieldException, IllegalAccessException {
        TemperatureConverter converter = new TemperatureConverter();
        Exception ex = assertThrows(IllegalArgumentException.class, ()->{
            converter.convert(15.5F, null);
        });
        Field exceptionMessageField = TemperatureConverter.class.getDeclaredField("INVALID_CONVERSION_TYPE");
        exceptionMessageField.setAccessible(true);
        String fieldValue = (String) exceptionMessageField.get(converter);
        assertEquals(ex.getMessage(), fieldValue);
    }

    @DisplayName("Temperature must be greater than 0")
    @Test
    void testTemperature() {
        TemperatureConverter converter = new TemperatureConverter();
        Exception ex = assertThrows(IllegalArgumentException.class, ()->{
           converter.convert(-1f, TemperatureConverter.ConversionType.KELVIN_TO_CELSIUS);
        });
        assertEquals(ex.getMessage(), TemperatureConverter.INVALID_TEMPERATURE);
    }

    @DisplayName("Testing convertion between Kº to Cº")
    @Test
    void testKelvinToCelsius() {
        TemperatureConverter converter = new TemperatureConverter();
        assertEquals(18F, converter.convert(291.15f, TemperatureConverter.ConversionType.KELVIN_TO_CELSIUS));
    }

    @DisplayName("Testing convertion between Cº to Kº")
    @Test
    void testCelsiusToKelvin() {
        TemperatureConverter converter = new TemperatureConverter();
        assertEquals(291.15F, converter.convert(18F, TemperatureConverter.ConversionType.CELSIUS_TO_KELVIN));
    }

    @DisplayName("Test Kelvin below constant")
    @Test
    void testInvalidKelvin() {
        TemperatureConverter converter = new TemperatureConverter();
        Exception ex = assertThrows(IllegalArgumentException.class, ()->{
            converter.convert(-300.10F, TemperatureConverter.ConversionType.CELSIUS_TO_KELVIN);
        });
        assertEquals(ex.getMessage(), TemperatureConverter.INVALID_TEMPERATURE);
    }
  
}