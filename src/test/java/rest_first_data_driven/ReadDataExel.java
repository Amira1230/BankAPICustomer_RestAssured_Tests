package rest_first_data_driven;

import org.apache.poi.ss.usermodel.*; // دى علشان Workbook و Sheet و Row و Cell
import org.apache.poi.xssf.usermodel.XSSFWorkbook; // دى علشان نقدر نقرأ ملفات XLSX الحديثة
import java.io.FileInputStream;
import java.io.IOException;

public class ReadDataExel {

    // عملت ميثود بتاخد ملف الاكسل واسم الشيت وترجع مصفوفة ثنائية الابعاد
    public static Object[][] getExelData(String filepath, String sheetname) throws IOException {

        // فتح ملف الاكسل
        FileInputStream file = new FileInputStream(filepath);

        // امسك ملف الاكسيل
        // ف بعمل وركبوك لان مستخدمه مكتبه Apache POI الخاصه بالاكسيل
        // فالـ Workbook دى انترفيس تمثل اى ملف اكسيل بشكل عام
        //هنا بقوله الملف من النوع XLSX ف الورك بوك بيتعامل مع الملف كاانه ملف اكسيل وجواه شيتات
        Workbook workbook = new XSSFWorkbook(file);

        // امسك الشيت اللى انا عايزه"
        Sheet sheet = workbook.getSheet(sheetname);

        // اجيب عدد الصفوف اللى فيها بيانات
        int countOfRows = sheet.getPhysicalNumberOfRows();

        // اجيب عدد الاعمده اللى فيها بيانات  (الا فى الصف الاول)
        int countOfCols = sheet.getRow(0).getLastCellNum();

        // 🔹 بنجهّز مصفوفة فاضية لتخزين البيانات.
        // استخدمنا rowsCount - 1 لأن أول صف فيه العناوين، مش الداتا.
        Object[][] data = new Object[countOfRows - 1][countOfCols];

        // اعمل لوب عشان اجيب البيانات من كل صف
        for (int i = 1; i < countOfRows; i++) {

            // امسك الصف اللى انا واقف فيه
            Row row = sheet.getRow(i);

            // اعمل لوب عشان اجيب البيانات من كل عمود
            for (int j = 0; j < countOfCols; j++) {

                // امسك الخلية اللى انا واقف فيها  (هات الخليه الاولى من الصف كذا)
                Cell cell = row.getCell(j);

                // هنا بنقرأ القيمة اللي جوه الخلية:
                // لو الخلية فاضية → نحطها نص فاضي "".
                // لو فيها رقم أو نص → نحولها لنص عادي ونخزنها في المصفوفة data.
                if (cell == null) {
                    data[i - 1][j] = "";
                } else {
                    cell.setCellType(CellType.STRING);
                    data[i - 1][j] = cell.getStringCellValue();
                }
            }
        }

        // نقفل الملف بعد القراءة
        workbook.close();
        file.close();

        return data;
    }
}
