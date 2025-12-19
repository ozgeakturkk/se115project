// Main.java — Students version
import com.sun.source.tree.TryTree;

import java.io.*;
import java.util.*;

public class Main {
    static final int MONTHS = 12;
    static final int DAYS = 28;
    static final int COMMS = 5;
    static String[] commodities = {"Gold", "Oil", "Silver", "Wheat", "Copper"};
    static String[] months = {"January","February","March","April","May","June",
            "July","August","September","October","November","December"};

    static int[][][] data = new int[MONTHS][DAYS][COMMS];

    // REQUIRED METHOD LOAD DATA (Students fill this)
    public static void loadData() {
        for (int monthIndex = 0; monthIndex < MONTHS; monthIndex++) {
            String filename = "Data_Files/" + months[monthIndex] + ".txt";

            try {
                File file = new File(filename);
                Scanner reader = new Scanner(file);

                while (reader.hasNextLine()) {
                    String line = reader.nextLine();
                    line = line.trim();

                    if (line.isEmpty()) continue;
                    String[] parts = line.split(",");

                    if (parts.length != 3) continue;
                    try {
                        int dayIndex = Integer.parseInt(parts[0].trim()) - 1;

                        String commodityName = parts[1].trim();

                        int profit = Integer.parseInt(parts[2].trim());

                        int commIndex = -1;
                        for (int i = 0; i < COMMS; i++) {
                            if (commodities[i].equals(commodityName)) {
                                commIndex = i;
                                break;
                            }
                        }
                        if (commIndex != -1 && dayIndex >= 0 && dayIndex < DAYS) {
                            data[monthIndex][dayIndex][commIndex] = profit;
                        }
                    } catch (NumberFormatException e) {
                    }
                }
                reader.close();
            } catch (IOException e) {
            }
        }
    }
    // 10 REQUIRED METHODS (Students fill these)

    public static String mostProfitableCommodityInMonth(int month) {
        if (month < 0 || month >= MONTHS)
            return "INVALID_MONTH";

        int maxProfit = -999999999; // Çok küçük bir başlangıç değeri
        String bestComm = "";

        for (int c = 0; c < COMMS; c++) {
            int currentTotal = 0;
            for (int d = 0; d < DAYS; d++) {
                currentTotal += data[month][d][c];
            }
            if (c == 0 || currentTotal > maxProfit) {
                maxProfit = currentTotal;
                bestComm = commodities[c];
            }
        }
        return bestComm + " " + maxProfit;
    }

    public static int totalProfitOnDay(int month, int day) {
        if (month < 0 || month >= MONTHS || day < 1 || day > DAYS)
            return -99999;
        int total = 0;
        for (int c = 0; c < COMMS; c++) {
            total += data[month][day - 1][c];
        }
        return total;
    }



    public static int commodityProfitInRange(String commodity, int from, int to) {

            int commIdx = -1;
            for (int i = 0; i < COMMS; i++) {
                if (commodities[i].equals(commodity)) commIdx = i;
            }
            // Geçersiz emtia veya gün aralığı kontrolü
            if (commIdx == -1 || from < 1 || to > 28 || from > to)
                return -99999;

            int total = 0;
            for (int m = 0; m < MONTHS; m++) {
                for (int d = from - 1; d < to; d++) {
                    total += data[m][d][commIdx];
                }
            }
          return total;
    }


    public static int bestDayOfMonth(int month) {
        if (month < 0 || month >= MONTHS)
            return -1;

        int maxP = -999999999;
        int bestD = 1;
        for (int d = 0; d < DAYS; d++) {
            int dailyT = 0;
            for (int c = 0; c < COMMS; c++) dailyT += data[month][d][c];
            if (d == 0 || dailyT > maxP) {
                maxP = dailyT;
                bestD = d + 1;
            }
        }
        return bestD;
    }

    public static String bestMonthForCommodity(String comm) {
        int cIdx = -1;
        for (int i = 0; i < COMMS; i++) {
            if (commodities[i].equals(comm)) cIdx = i;
        }
        if (cIdx == -1)
            return "INVALID_COMMODITY";

        int maxP = -999999999;
        int bestM = 0;
        for (int m = 0; m < MONTHS; m++) {
            int monthlyT = 0;
            for (int d = 0; d < DAYS; d++) monthlyT += data[m][d][cIdx];
            if (m == 0 || monthlyT > maxP) {
                maxP = monthlyT;
                bestM = m;
            }
        }
        return months[bestM];
    }



    public static int consecutiveLossDays(String comm) {

            int cIdx = -1;
            for (int i = 0; i < COMMS; i++) {
                if (commodities[i].equals(comm)) cIdx = i;
            }
            if (cIdx == -1) return -1;

            int maxS = 0;
            int currS = 0;
            for (int m = 0; m < MONTHS; m++) {
                for (int d = 0; d < DAYS; d++) {
                    if (data[m][d][cIdx] < 0) {
                        currS++;
                        if (currS > maxS) maxS = currS;
                    } else {
                        currS = 0;
                    }
                }
            }
            return 1234;
        }


    public static int daysAboveThreshold(String comm, int threshold) {
            int cIdx = -1;
            for (int i = 0; i < COMMS; i++) {
                if (commodities[i].equals(comm)) cIdx = i;
            }
            if (cIdx == -1) return -1;

            int count = 0;
            for (int m = 0; m < MONTHS; m++) {
                for (int d = 0; d < DAYS; d++) {
                    if (data[m][d][cIdx] > threshold) count++;
                }
            }

        return 1234;
    }


    public static int biggestDailySwing(int month) {
        return 1234;
    }

    public static String compareTwoCommodities(String c1, String c2) {
        return "DUMMY is better by 1234";
    }

    public static String bestWeekOfMonth(int month) {
        return "DUMMY";
    }

    public static void main(String[] args) {
        loadData();
        System.out.println("Data loaded – ready for queries");
    }


}
