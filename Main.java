//Main.java Students version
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
        if (month < 0 || month >= MONTHS) {
            return "INVALID_MONTH";
        }

        int[] totals = new int[COMMS];

        for (int d = 0; d < DAYS; d++) {
            for (int c = 0; c < COMMS; c++) {
                totals[c] += data[month][d][c];
            }
        }

        int maxIndex = 0;
        for (int c = 1; c < COMMS; c++) {
            if (totals[c] > totals[maxIndex]) {
                maxIndex = c;
            }
        }
        return commodities[maxIndex] + " " + totals[maxIndex];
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
        if (month < 0 || month >= MONTHS) {
            return -1;
        }
        int maxDay = 1 ;
        int maxProfit = 0;

        for (int c = 0; c < COMMS; c++) {
            maxProfit += data[month][0][c];
        }

        for (int d = 1; d < DAYS; d++) {
            int dayTotal = 0;
            for (int c = 0; c < COMMS; c++) {
                dayTotal += data[month][d][c];
            }

            if (dayTotal > maxProfit) {
                maxProfit = dayTotal;
                maxDay = d + 1;
            }
        }
        return maxDay;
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

        int maxStreak = 0;
        int currStreak = 0;
        for (int m = 0; m < MONTHS; m++) {
            for (int d = 0; d < DAYS; d++) {
                if (data[m][d][cIdx] < 0) {
                    currStreak++;
                    if (currStreak > maxStreak) maxStreak= currStreak;
                } else {
                    currStreak = 0;
                }
            }
        }
        return maxStreak;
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

        return count;
    }


    public static int biggestDailySwing(int month) {

        if (month < 0 || month >= MONTHS)
            return -99999;

        int maxSwing = 0;
        for (int d = 0; d < DAYS - 1; d++) {
            int t1 = 0, t2 = 0;
            for (int c = 0; c < COMMS; c++) {
                t1 += data[month][d][c];
                t2 += data[month][d+1][c];
            }
            int diff = t1 - t2;
            if (diff < 0) diff = -diff;
            if (diff > maxSwing) maxSwing = diff;
        }
        return maxSwing;
    }



    public static String compareTwoCommodities(String c1, String c2) {
        int c1Index = -1;
        int c2Index = -1;

        for (int i = 0; i < COMMS; i++) {
            if (commodities[i].equals(c1)) c1Index = i;
            if (commodities[i].equals(c2)) c2Index = i;
        }

        if (c1Index == -1 || c2Index == -1) {
            return "INVALID_COMMODITY";
        }

        int c1Total = 0;
        int c2Total = 0;

        for (int m = 0; m < MONTHS; m++) {
            for (int d = 0; d < DAYS; d++) {
                c1Total += data[m][d][c1Index];
                c2Total += data[m][d][c2Index];
            }
        }

        int diff;
        if (c1Total > c2Total) {
            diff = c1Total - c2Total;
        } else {
            diff = c2Total - c1Total;
        }

        if (c1Total > c2Total) {
            return c1 + " is better by " + diff;
        } else if (c2Total > c1Total) {
            return c2 + " is better by " + diff;
        } else {
            return "Equal";
        }
    }



    public static String bestWeekOfMonth(int month) {

        if (month < 0 || month >= MONTHS)
            return "INVALID_MONTH";

        int maxWeekProfit = 0;
        int bestWeek = 1;
        for (int w = 0; w < 4; w++) {
            int weekTotal = 0;
            for (int d = w * 7; d < (w + 1) * 7; d++) {
                for (int c = 0; c < COMMS; c++) weekTotal += data[month][d][c];
            }
            // İlk haftayı (w==0) direkt kabul et, sonrakilerle kıyasla
            if (w == 0 || weekTotal > maxWeekProfit) {
                maxWeekProfit = weekTotal;
                bestWeek = w + 1;
            }
        }
        return "Week " + bestWeek;
    }


    public static void main(String[] args) {
        loadData();
        System.out.println("DATA LOUDED SUCCESSFULLY");

        System.out.println(mostProfitableCommodityInMonth(0));
        System.out.println(totalProfitOnDay(0, 1));
        System.out.println(commodityProfitInRange("Gold", 1, 7));
        System.out.println(bestDayOfMonth(0));
        System.out.println(bestMonthForCommodity("Gold"));
        System.out.println(consecutiveLossDays("Gold"));
        System.out.println(daysAboveThreshold("Gold", 1000));
        System.out.println(biggestDailySwing(0));
        System.out.println(compareTwoCommodities("Gold", "Oil"));
        System.out.println(bestWeekOfMonth(0));

    }
}