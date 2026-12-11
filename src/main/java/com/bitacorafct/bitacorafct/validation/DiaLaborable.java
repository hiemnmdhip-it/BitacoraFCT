package com.bitacorafct.bitacorafct.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = DiaLaborableValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface DiaLaborable {

    String message() default "Las jornadas de prácticas solo pueden registrarse de lunes a viernes.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}