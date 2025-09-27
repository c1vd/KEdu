package biology


class DNA {
    /**
     * Пары нуклеотидов, могут быть указаны вручную, даже, если будет нарушаться принцип комплементарности
     */
    val nucleotidePairs: MutableList<Pair<DNABase, DNABase>>

    /**
     * @param nucleotidePairs пары нуклеотидов, которые указываются вручную, чтобы можно было посмотреть, что будет происходить при нестандартных ситуациях
     */
    constructor(nucleotidePairs: List<Pair<DNABase, DNABase>>) {
        this.nucleotidePairs = nucleotidePairs.toMutableList()
    }

    /**
     * @param nucleotides нуклеотиды одной цепочки днк, используется принцип комплементарности
     */
    //constructor(nucleotides: List<DNABase>) : this(nucleotides.map { base -> base to base.complementary })
}