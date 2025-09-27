import physics.ideal.IdealGas
import physics.ideal.IdealGravitation
import kotlin.math.pow

fun main() {
    print(IdealGravitation.getAccelerationOfFreeFall(5.9733 * 10.0.pow(24), 6.37 * 10.0.pow(6)))
}