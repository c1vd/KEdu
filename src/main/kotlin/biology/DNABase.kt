package biology

enum class DNABase {
    A, G, T, C;

    /**
     * Метод, симулирующий транскрипцию
     * @return [RNABase], производя транскрипцию, при этом сам [DNABase] не меняется
     */
    fun toRNABase(): RNABase {
        return when (this) {
            A -> RNABase.U
            G -> RNABase.C
            T -> RNABase.A
            C -> RNABase.G
        }
    }

    /**
     * Основание, которое в норме должно быть соединено с этим
     */
    val complementary: DNABase
        get() = when (this) {
            A -> T
            T -> A
            C -> G
            G -> C
        }
}