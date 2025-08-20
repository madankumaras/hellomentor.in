package resources;

import java.util.*;
import java.util.stream.Collectors;

public class ExcelWebinarData {
    private List<ExcelWebinarInfo> all;

    public ExcelWebinarData(List<ExcelWebinarInfo> all) {
        this.all = all;
    }

    public static ExcelWebinarData load(String excelPath, String sheetName) throws Exception {
        Object[][] data = ExcelDataProvider.readExcelData(excelPath, sheetName);
        List<ExcelWebinarInfo> webinars = new ArrayList<>();

        for (Object[] row : data) {
            webinars.add(new ExcelWebinarInfo(
                    row[0].toString(), // planType
                    row[1].toString(), // title
                    row[2].toString(), // date
                    row[3].toString(), // time
                    row[4].toString(), // description
                    row[5].toString(), // image Url
                    row[6].toString(), // redirect Url
                    row[7].toString() // liveBadge
            ));
        }
        return new ExcelWebinarData(webinars);
    }

    public List<ExcelWebinarInfo> getUGWebinars() {
        return all.stream().filter(x -> x.getPlanType().equalsIgnoreCase("UG"))
                .collect(Collectors.toList());
    }

    public List<ExcelWebinarInfo> getPGWebinars() {
        return all.stream().filter(x -> x.getPlanType().equalsIgnoreCase("PG"))
                .collect(Collectors.toList());
    }

    public boolean hasUGWebinars() { return !getUGWebinars().isEmpty(); }
    public boolean hasPGWebinars() { return !getPGWebinars().isEmpty(); }

    public ExcelWebinarInfo getLatestUG() { return getUGWebinars().get(0); }
    public ExcelWebinarInfo getLatestPG() { return getPGWebinars().get(0); }
}
