package {{GROUP_ID}}.common.types.common

import arrow.core.Either
import arrow.core.left
import arrow.core.right
import {{GROUP_ID}}.common.types.base.ValueObject
import {{GROUP_ID}}.common.types.error.Error

@JvmInline
@SuppressWarnings
value class Count internal constructor(
    private val value: Int
) : ValueObject {

    companion object {
        fun from(value: Int): Count {
            if (value < 0) {
                throw NegativeValueException()
            }
            return Count(value)
        }

        fun zero() = Count(0)
        fun max() = Count(Int.MAX_VALUE)
    }

    fun plus(plus: Int): Either<MaxValueReachedError, Count> {
        val res = value + plus
        return if (res > value) {
            Count(res).right()
        } else {
            MaxValueReachedError.left()
        }
    }

    fun minus(minus: Int): Either<MinValueReachedError, Count> {
        val res = value - minus
        return if (res >= 0) {
            Count(res).right()
        } else {
            MinValueReachedError.left()
        }
    }

    operator fun times(other: Count) = from(value * other.toIntValue())

    operator fun div(other: Count) = from(value / other.toIntValue())

    fun isZero() = value == 0

    fun increment() = plus(1)

    fun decrement() = minus(1)

    fun toIntValue() = value

    operator fun compareTo(other: Count): Int {
        return value - other.toIntValue()
    }
}

object NegativeValueError : Exception() {
    private fun readResolve(): Any = NegativeValueError
}

class NegativeValueException(
    message: String = "Count can't be negative"
) : Exception(message)

object MaxValueReachedError : Error
object MinValueReachedError : Error
