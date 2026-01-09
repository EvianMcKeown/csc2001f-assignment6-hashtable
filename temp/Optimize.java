import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
//
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Optimize {
    public static void main(String[] args) {
        // 9 digit int[] to be parsed to weights later.
        int[] newWeights = { 0, 0, 0, 0, 0, 0, 0, 0, 0 };

        int size = 37;
        

        File myData = new File("mydata.txt");
        int minProbeCount = Integer.MAX_VALUE;

        try {

            String[] fileLines = new String[36];
            Scanner dataReader = new Scanner(myData);

            /**
             * Only read file once to help with performance.
             */
            for (int i = 0; i < fileLines.length; i++) {
                fileLines[i] = dataReader.nextLine();
                // System.out.println(fileLines[i]);
            }
            dataReader.close();

            /**
             * Good lord...
             * 
             * Finding min weights.
             */
            for (int c1 = 0; c1 < 5; c1++) {
                for (int c2 = 0; c2 < 5; c2++) {
                    for (int c3 = 0; c3 < 5; c3++) {
                        for (int c4 = 0; c4 < 5; c4++) {
                            for (int c5 = 0; c5 < 5; c5++) {
                                for (int c6 = 0; c6 < 5; c6++) {
                                    for (int c7 = 0; c7 < 5; c7++) {
                                        for (int c8 = 0; c8 < 5; c8++) {
                                            for (int c9 = 0; c9 < 5; c9++) {
                                                HashTable table = new LPHashTable(size);
                                                newWeights[0] = c1;
                                                newWeights[1] = c2;
                                                newWeights[2] = c3;
                                                newWeights[3] = c4;
                                                newWeights[4] = c5;
                                                newWeights[5] = c6;
                                                newWeights[6] = c7;
                                                newWeights[7] = c8;
                                                newWeights[8] = c9;
                                                
                                                table.setWeights(newWeights);
                                                table.resetProbeCount();
                                                /**
                                                 * while (dataReader.hasNextLine()) {
                                                 * String data = dataReader.nextLine();
                                                 * table.insert(data);
                                                 * }
                                                 */

                                                for (int i = 0; i < fileLines.length; i++) {
                                                    table.insert(fileLines[i]);
                                                }

                                                int curProbeCount = table.getProbeCount();
                                                // ternary operator cuz its cool...
                                                minProbeCount = (curProbeCount < minProbeCount) ? curProbeCount
                                                        : minProbeCount;

                                                
                                                 if (curProbeCount == 400) {
                                                 System.out.println(newWeights[0] + " " + newWeights[1] + " " +
                                                 newWeights[2]
                                                 + " " + newWeights[3] + " " + newWeights[4] + " " + newWeights[5] +
                                                 " "
                                                 + newWeights[6] + " " + newWeights[7] + " " + newWeights[8]);
                                                 }
                                                

                                            }
                                        }
                                    }
                                }
                            }
                        }
                        // System.out.println(c1 + " " + c2 + " "  + c3);
                    }
                    
                }
            }

            /**
             * Found min, now check how many one(s) have this probeCount.
             */

            int numOfMins = 0;

            for (int c1 = 0; c1 < 5; c1++) {
                for (int c2 = 0; c2 < 5; c2++) {
                    for (int c3 = 0; c3 < 5; c3++) {
                        for (int c4 = 0; c4 < 5; c4++) {
                            for (int c5 = 0; c5 < 5; c5++) {
                                for (int c6 = 0; c6 < 5; c6++) {
                                    for (int c7 = 0; c7 < 5; c7++) {
                                        for (int c8 = 0; c8 < 5; c8++) {
                                            for (int c9 = 0; c9 < 5; c9++) {
                                                HashTable table = new LPHashTable(size);
                                                newWeights[0] = c1;
                                                newWeights[1] = c2;
                                                newWeights[2] = c3;
                                                newWeights[3] = c4;
                                                newWeights[4] = c5;
                                                newWeights[5] = c6;
                                                newWeights[6] = c7;
                                                newWeights[7] = c8;
                                                newWeights[8] = c9;

                                                table.setWeights(newWeights);

                                                table.resetProbeCount();
                                                for (int i = 0; i < fileLines.length; i++) {
                                                    table.insert(fileLines[i]);
                                                }

                                                int curProbeCount = table.getProbeCount();
                                                //numOfMins = (curProbeCount == minProbeCount) ? numOfMins + 1
                                                //        : numOfMins;
                                                
                                                 if (curProbeCount == minProbeCount) {
                                                 numOfMins++;
                                                 }
                                                
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            System.out.println(minProbeCount + " " + numOfMins);
        } catch (Exception e) {
            // File not found
        }
    }
}
