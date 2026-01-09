import java.util.List;

/**
 * Simple hash table implementation using linear probing.
 *
 * @author Stephan Jamieson + Modified by Evian McKeown
 * @version 24/4/2015 + 19/5/2023
 */
public class LPHashTable extends HashTable {

  /**
   * Create an LPHashTable with DEFAULT_SIZE table.
   */
  public LPHashTable() {
    super();
  }

  /**
   * Create an LPHashTable with the given default size table.
   */
  public LPHashTable(final int size) {
    super(size);
  }

  /**
   * Find the index for entry: if entry is in the table, then returns its
   * position;
   * if it is not in the table then returns the index of the first free slot.
   * Returns -1 if a slot is not found (such as when the table is full under LP).
   */
  protected int findIndex(String key) {
    // Implement using linear probing.
    int hash = hashFunction(key);
    // System.out.println(table[hash] + " WITH HASH =" + hash);
    incProbeCount();
    // String temp = table[hash];
    if (table[hash] == null) {
      /**
       * If nothing is found in the corresponding hash, then the entry is not in the
       * hashtable. =>> So return -1.
       */
      return hash;
    } else if (table[hash].equals(key)) {
      /**
       * If the item stored in the corresponding is equal to or key, then return the
       * index (hash).
       */
      return hash;
    } else {
      int increments = 0;
      while ((table[hash] != null) && (!table[hash].equals(key)) && (increments <= this.tableSize())) {
        /**
         * Increment the index (linearly).
         * We do this until either we find an empty space or we find the that the
         * value is in the hashtable.
         * OR
         * We go through every possible slot and find no empty spaces, stop,
         * and return -1.
         */
        hash = (hash + 1) % this.tableSize();
        increments++;
        incProbeCount();

        // System.out.println(increments);
      }
      if ((table[hash] == null) || (table[hash].equals(key))) {
        return hash;
      } else if (increments >= this.tableSize()) {
        return -1;
      } else {
        /**
         * Should not happen, here for debugging.
         */
        return -2;
      }
    }
  }
}
