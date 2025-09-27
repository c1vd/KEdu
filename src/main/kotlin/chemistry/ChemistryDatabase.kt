package chemistry


/**
 * @property elements зарегистрированные элементы
 * @property molecules зарегистрированные молекулы
 * @property reactions зарегистрированные реакции
 */
class ChemistryDatabase {
    val elements = mutableListOf<Element>()

    val molecules = mutableListOf<Molecule>()

    val reactions = mutableListOf<Reaction>()


    /**
     * Регистрирует новый элемент в базе данных
     *
     * @param element элемент, который нужно добавить
     *
     * @throws IllegalArgumentException если уже есть элемент с таким атомным номером
     */
    fun register(element: Element) {
        require(!elements.any { it.atomicNumber == element.atomicNumber }) { "Element with same atomic number exists yet" }

        elements.add(element)
    }

    /**
     * Регистрирует новую молекулу в базе данных
     *
     * @param molecule молекула, которую нужно добавить
     *
     * @throws IllegalArgumentException если уже есть молекула с таким названием
     */
    fun register(molecule: Molecule) {
        require(!molecules.any { it.name == molecule.name }) { "Molecule with same name exists yet" }

        molecules.add(molecule)
    }

    /**
     * Регистрирует новую реакцию в базе данных
     *
     * @param reaction реакция, которую нужно добавить
     */
    fun register(reaction: Reaction) {
        reactions.add(reaction)
    }
}