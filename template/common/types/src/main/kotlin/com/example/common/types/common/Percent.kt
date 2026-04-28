package {{GROUP_ID}}.common.types.common

private val ONE_HUNDRED = Count.from(100)

data class Percent(
    private val value: Count
) {
    fun toIntValue() = value.toIntValue()

    companion object {
        fun create(value: Int) = Percent(Count.from(value))

        fun create(total: Count, value: Count) =
            if (total == Count.zero())
                zero()
            else Percent(value * ONE_HUNDRED / total)

        fun zero() = Percent(Count.zero())
    }

    fun calculateForSizeAsInt(size: Int) = (Count.from(size) * value / ONE_HUNDRED).toIntValue()

    operator fun compareTo(other: Percent): Int {
        return value.toIntValue() - other.toIntValue()
    }
}
