package my.maven.project.approvazioni.config;

import org.springframework.stereotype.Component;

import javax.validation.*;
import javax.validation.executable.ExecutableValidator;
import javax.validation.metadata.BeanDescriptor;
import java.util.Collections;
import java.util.Set;

/**
 * 
 * @author by Andrea Zaccanti
 * Date 15 Aprile 2020
 * 
 */
@Component
public class RequestValidator implements Validator {

	@Override
	public <T> Set<ConstraintViolation<T>> validate(T object, Class<?>... groups) {

		javax.validation.ValidatorFactory factory = javax.validation.Validation.buildDefaultValidatorFactory();
		Validator validator = factory.getValidator();

		Set<ConstraintViolation<T>> violations = validator.validate(object);
		if (!violations.isEmpty()) {
			throw new ConstraintViolationException(violations);
		}

		return violations;

	}

	@Override
	public <T> Set<ConstraintViolation<T>> validateProperty(T object, String propertyName, Class<?>... groups) {
		return Collections.emptySet();
	}

	@Override
	public <T> Set<ConstraintViolation<T>> validateValue(Class<T> beanType, String propertyName, Object value, Class<?>... groups) {
		return Collections.emptySet();
	}

	@Override
	public BeanDescriptor getConstraintsForClass(Class<?> clazz) {
		return null;
	}

	@Override
	public <T> T unwrap(Class<T> type) {
		return null;
	}

	@Override
	public ExecutableValidator forExecutables() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		factory.getValidator().forExecutables();
		return null;
	}

}
