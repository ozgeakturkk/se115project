// Main.java — Students version
import java.io.*;

public class Main {
public static void main(String[] args) {

}
    static final int MONTHS = 12;
    static final int DAYS = 28;
    static final int COMMS = 5;

    static String[] commodities = {"Gold", "Oil", "Silver", "Wheat", "Copper"};
    static String[] months = {"January","February","March","April","May","June",
            "July","August","September","October","November","December"};

    static int[][][] profitData = new int[MONTHS][DAYS][COMMS];



    //methodes

    public static void loadData() {

        // Ay ay dosyaları dolaş
        for (int m = 0; m < 12; m++) {

            String fileName = "Data_Files/" + months[m] + ".txt";

            try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

                String line;

                // Dosyadaki her satırı oku
                while ((line = br.readLine()) != null) {

                    // Day,Commodity,Profit
                    String[] parts = line.split(",");

                    int day = Integer.parseInt(parts[0]) - 1; // 0–27
                    String commodity = parts[1];
                    int profit = Integer.parseInt(parts[2]);

                    int cIndex = getCommodity(commodity);


                    // Güvenli kontrol (robust)
                    if (day >= 0 && day < 28 && cIndex != -1) {
                        profitData[m][day][cIndex] = profit;
                    }
                }

            } catch (Exception e) {
                // KURAL: hiçbir şey yazdırma, exception fırlatma
            }
        }
    }

    private static int getCommodity(String commodity) {
        return Integer.parseInt(commodities[Integer.parseInt(commodity) - 1]);
    }

    public static String mostProfitableCommodityInMonth(int month) {

        // Geçersiz ay kontrolü
        if (month < 0 || month >= MONTHS) {
            return "INVALID_MONTH";
        }

        int maxProfit = Integer.MIN_VALUE;
        int bestCommodityIndex = -1;

        // Her commodity için toplam kârı hesapla
        for (int c = 0; c < COMMS; c++) {

            int sum = 0;

            for (int d = 0; d < DAYS; d++) {
                sum += profitData[month][d][c];
            }

            if (sum > maxProfit) {
                maxProfit = sum;
                bestCommodityIndex = c;
            }
        }

        // Format: "Commodity totalProfit"
        return commodities[bestCommodityIndex] + " " + maxProfit;
    }





    public static int totalProfitOnDay(int month, int day) {

        // Geçersiz input kontrolü
        if (month < 0 || month >= MONTHS || day < 1 || day > DAYS) {
            return -99999;
        }

        int sum = 0;
        int d = day - 1; // 0–27 aralığına çeviriyoruz

        // 5 commodity’nin toplamı
        for (int c = 0; c < COMMS; c++) {
            sum += profitData[month][d][c];
        }

        return sum;
    }




















}