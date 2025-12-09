import org.junit.jupiter.api.Test;

public class TemperatureConverterTest {
    TemperatureConverter temperatureConverter = new TemperatureConverter();

    // conversionType == null
    @Test
    public void testConvertCaso1() {
        assertions.assertEquals( null, temperatureConverter.convert(0));
    }
    // conversionType == ConversionType.KELVIN_TO_CELSIUS - ( temperature < 0 )
    @Test
    public void testConvertCaso2() {
        assertions.assertEquals( ConversionType.KELVIN_TO_CELSIUS, temperatureConverter.convert(-2));
    }

    // conversionType == ConversionType.CELSIUS_TO_KELVIN - temperature < -KELVIN_CONSTANT
    @Test
    public void testConvertCaso3() {
        assertions.assertEquals( ConversionType.CELSIUS_TO_KELVIN, temperatureConverter.convert(100));
    }


    // Nunca detecte el error, me sentia mal. Asi que ire a consulta a mirarlo... FELIZ TARDE!
}
