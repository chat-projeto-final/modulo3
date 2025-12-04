package com.kaykys.lambda;

import java.util.function.Consumer;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import com.kaykys.lambda.dto.MathInputDto;

@Component
public class MathConsumerFunction {

    @Bean
    public Consumer<MathInputDto> calculationConsumerFunction() {
        return calculation -> {
            double result = switch (calculation.operation()) {
                case "+" -> calculation.number1() + calculation.number2();
                case "-" -> calculation.number1() - calculation.number2();
                case "*" -> calculation.number1() * calculation.number2();
                case "/" -> calculation.number1() / calculation.number2();
                default -> throw new IllegalArgumentException("Unsupported operation, use +, -, * or /");
            };

            System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
            System.out.printf(
                "RESULT: %f %s %f = %.5f\n",
                calculation.number1(),
                calculation.operation(),
                calculation.number2(),
                result
            );
            System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        };
    }
}
