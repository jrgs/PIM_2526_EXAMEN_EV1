import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class TemperatureConverterTest {
   @Test
    public void conversionTypeNull() {
        TemperatureConverter tc = new TemperatureConverter();

        try{

             tc.convert(20,null);

        }catch(IllegalArgumentException e){
            Assertions.assertEquals("Invalid conversion type", e.getMessage());
        }
    }

    @Test
    public void conversionTemperatureMinusZero() {
        TemperatureConverter tc = new TemperatureConverter();
        try{

            tc.convert(-20, TemperatureConverter.ConversionType.KELVIN_TO_CELSIUS);
        }catch(IllegalArgumentException e) {
            Assertions.assertEquals(TemperatureConverter.INVALID_TEMPERATURE, e.getMessage());
        }
    }

    @Test
    public void conversionTemperatureMinorToKELVIN() {
        TemperatureConverter tc = new TemperatureConverter();
        try{
            float temp = -(TemperatureConverter.KELVIN_CONSTANT);
            tc.convert(temp, TemperatureConverter.ConversionType.CELSIUS_TO_KELVIN);
        }catch(IllegalArgumentException e) {
            Assertions.assertEquals(TemperatureConverter.INVALID_TEMPERATURE, e.getMessage());
        }
    }


}
