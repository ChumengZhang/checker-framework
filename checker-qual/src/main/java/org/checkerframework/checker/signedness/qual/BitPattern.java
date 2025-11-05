package org.checkerframework.checker.signedness.qual;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;

/**
 * The value is a bit pattern that should not be interpreted as a signed or unsigned value. Rather,
 * the value is manipulated as a collection of bits, such as the return value of {@link
 * Double#doubleToLongBits} or a value used as a bitset.
 *
 * <p>All bitwise operators and shifts are permitted on {@code @BitPattern} values. All arithmetic
 * operators are forbidden.
 *
 * @checker_framework.manual #signedness-checker Signedness Checker
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@SubtypeOf({UnknownSignedness.class})
public @interface BitPattern {}


