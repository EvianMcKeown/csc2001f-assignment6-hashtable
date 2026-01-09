/**
 * Simple hash table implementation using quadratic probing.
 *
 * @author Stephan Jamieson
 * @version 24/4/2015
 */
public class QPHashTable  extends HashTable {


    /**
     * Create an QPHashTable with DEFAULT_SIZE table.
     */
    public QPHashTable() { super(); }

    /**
     * Create an QPHashTable with the given default size table.
     */
    public QPHashTable(final int size) { super(size); }

    /**
     * Find the index for entry: if entry is in the table, then returns its position;
     * if it is not in the table then returns the index of the first free slot.
     * Returns -1 if a slot is not found (such as when the table is full under LP).
     *
     */
    protected int findIndex(String key) {
      // Implement using linear probing.
      int hash = hashFunction(key);
      // System.out.println(table[hash] + " WITH HASH =" + hash);
      incProbeCount();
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
        int increments = 1;
        int originalHash = hash;
        while ((table[hash] != null) && (!table[hash].equals(key)) && (increments <= this.tableSize())) {
          /**
           * Increment the index using quadratic probing.
           * We do this until either we find an empty space or we find the that the
           * value is in the hashtable.
           * OR
           * We go through every possible slot and find no empty spaces, stop,
           * and return -1.
           */
          hash = (originalHash + (increments * increments)) % this.tableSize();
          incProbeCount();
          increments++;
  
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
