import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.function.Executable;

public class Test {

    TemperatureConverter temperatureConverter = new TemperatureConverter();
    private Executable IllegalArgumentException;

    @org.junit.jupiter.api.Test
    public void noConversionType(){
        Assertions.assertThrows(
                temperatureConverter.convert(
                        123f,temperatureConverter.ConversionType.WRONG_CONVERTER),
                IllegalArgumentException, temperatureConverter.INVALID_CONVERSION_TYPE
        );
    }

    @Parametriced test
    {0f,1f,26f,157f};
    public void KelvinToCelsiusTodoOK(float test){
        Assertions.assertEquals(
                temperatureConverter.convert(
                        test,temperatureConverter.ConversionType.KELVIN_TO_CELSIUS
                ),
                (test - temperatureConverter.KELVIN_CONSTANT)
        );
    }

    @Parametriced test
    {273.15F,300F};
    public void CelsiusToKelvinTodoOK(float test){
        Assertions.assertEquals(
                temperatureConverter.convert(
                        test, temperatureConverter.ConversionType.CELSIUS_TO_KELVIN),
                (test + temperatureConverter.KELVIN_CONSTANT)
        );
    }


    @Parametriced test
    {-1F,-124F,-16f};
    public void KelvinToCelsiusTempBleow0(float test){
        Assertions.assertThrows(
                temperatureConverter.convert(
                        test, temperatureConverter.ConversionType.KELVIN_TO_CELSIUS),
                IllegalArgumentException,temperatureConverter.INVALID_TEMPERATURE
        );
    }

    @Parametriced test
    {273.16F, 300F, 289f};
    public void CelsiusToKelvinTempAboveConstant(float test){
        Assertions.assertThrows(
                temperatureConverter.convert(
                        test, temperatureConverter.ConversionType.CELSIUS_TO_KELVIN),
                IllegalArgumentException,temperatureConverter.INVALID_TEMPERATURE
        );
    }


}