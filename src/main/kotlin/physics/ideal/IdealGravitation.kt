package physics.ideal

import physics.PhConstants
import kotlin.math.pow

object IdealGravitation {
    /**
     * @param m масса планеты/астероида (в кг)
     * @param r радиус планеты/астероида (в м)
     *
     * @return ускорение свободного падения (в м/с^2)
     *
     * @throws IllegalArgumentException
     */
    fun getAccelerationOfFreeFall(m: Double, r: Double): Double {
        require(r > 0) { "Radius must be > 0" }
        return PhConstants.G * m / r.pow(2)
    }
}