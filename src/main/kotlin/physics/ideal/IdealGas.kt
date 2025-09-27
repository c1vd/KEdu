package physics.ideal

import physics.PhConstants

object IdealGas {
    /**
     * Метод, возвращающий объём идеального газа при заданном давлении, количество вещества и температуре
     *
     * @param pressure давление (в Па)
     * @param substanceAmount количество вещества (в моль)
     * @param temperature температура (в К)
     *
     * @return объём газа при заданных характеристиках
     *
     * @throws IllegalArgumentException
     */
    fun getVolume(pressure: Double, substanceAmount: Double, temperature: Double): Double {
        require(pressure > 0) { "Pressure must be > 0" }
        require(substanceAmount > 0) { "Substance amount must be > 0" }
        require(temperature > 0) { "Temperature must be > 0" }
        return substanceAmount * PhConstants.R * temperature / pressure
    }

    /**
     * Метод, возвращающий объём идеального газа при заданном давлении, массе, относительной молекулярной массе и температуре
     *
     * @param pressure давление (в Па)
     * @param mass масса вещества (в г)
     * @param molecularMass относительная молекулярная масса (в г/моль)
     * @param temperature температура (в К)
     *
     * @return объём газа при заданных характеристиках
     *
     * @throws IllegalArgumentException
     */
    fun getVolume(pressure: Double, mass: Double, molecularMass: Double, temperature: Double): Double {
        return getVolume(pressure, mass / molecularMass, temperature)
    }

    fun getPressure(volume: Double, substanceAmount: Double, temperature: Double): Double {
        return substanceAmount * PhConstants.R * temperature / volume
    }

    fun getPressure(volume: Double, mass: Double, molecularMass: Double, temperature: Double): Double {
        return getPressure(volume, mass / molecularMass, temperature)
    }


}