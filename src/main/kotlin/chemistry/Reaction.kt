package chemistry


/**
 * @param name название реакции
 * @param products продукты реакции в виде таблицы молекула - количество
 * @param results результаты реакции в виде таблицы молекула - количество
 * @param conditions условия протекания реакции, кроме температуры
 * @param temperature температура при которой протекает реакция
 */
class Reaction(
    val name: String,
    val products: Map<Molecule, Int>,
    val results: Map<Molecule, Int>,
    val conditions: List<Condition>,
    val temperature: Double = 20.0,
)