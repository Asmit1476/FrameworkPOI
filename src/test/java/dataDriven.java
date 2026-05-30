import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class dataDriven {


    //Once column is identified then scan entire testcase column to identify purchase testcase row
    public ArrayList<String> getData(String testcaseName,String sheetName) throws IOException {
        ArrayList<String> a = new ArrayList<String>();
        //It accepts fileInputStream as argument
        FileInputStream fis = new FileInputStream("C://Users//AsmitAnand//Documents//demoData.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fis); // This will get the hold of excel file

        int sheets = workbook.getNumberOfSheets(); // This will give the total count of sheets available in the excel file

        //Iterate to desired sheet
        for (int i = 0; i < sheets; i++) {

            if (workbook.getSheetName(i).equalsIgnoreCase(sheetName)) { //Get the sheet with name "testdata"

                XSSFSheet sheet = workbook.getSheetAt(i); //This will get the access of "testdata" sheet

                //Identify Testcases column by scanning the entire 1st row
                Iterator<Row> rows = sheet.iterator(); //sheet is collection of rows
                Row firstrow = rows.next(); //It will point to 1st row, if we write row.next() one more time then it will point to 2nd row and so on
                Iterator<Cell> ce = firstrow.cellIterator(); //It will iterate through cells of first row, row is collection of cells
                ce.next(); //It will point to 1st cell of first row, if we write cell.next() one more time then it will point to 2nd cell of the first row and so on
                int k = 0;
                int column = 0;
                while (ce.hasNext()) { //ce.hasNext() checks if next cell is present or not, initially it will check the first cell then 2nd and so on, it will only check but won't move

                    Cell value = ce.next(); //ce.next() will move to the next cell, Initially// it will move to 1st cell and value will store the information of cell
                    if (value.getStringCellValue().equalsIgnoreCase("TestCases")) {//value.getStringCellValue() will grab the value of cell

                        column = k;
                        System.out.println("Column is: " + column);
                    }
                    k++;

                }
                System.out.println("Column is: " + column);

                //Once column is identified then scan entire testcase colum to identify "purchase" testcase row

                while (rows.hasNext()) {

                    Row r = rows.next(); //It will point to the next row
                    if (r.getCell(column).getStringCellValue().equalsIgnoreCase(testcaseName)) //Need rows of 1st column only
                    {
                        //After you grab Purchase testcase row = pull all the data of that row and feed into test
                        Iterator<Cell> cv = r.cellIterator(); // It will help in navigating all the cells of a current row
                        while (cv.hasNext()) {
                            Cell c = cv.next();

                            if(c.getCellType()==CellType.STRING){ //checks if cell type is String or not
                                a.add(c.getStringCellValue()); //Add the data in the ArrayList
                            }else {
                                a.add(NumberToTextConverter.toText(c.getNumericCellValue())); //NumberToTextConverter.toText will convert a number to String

                            }

                        }
                    }
                }
            }
        }
        return a;
    }

    public static void main(String[] args) {

    }
}
