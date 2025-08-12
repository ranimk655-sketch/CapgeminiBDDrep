import java.io.FileInputStream;

public class Excelutilties 
{
public static void main(String[] args) {
	public static Object[][] getData(String filePath, String sheetName) throws Exception
	{
		FileInputStream=new FileInputStream("C:\\Users\\Dell\\Documents\\sel.xlsx");
		String filePath = System.getProperty("user.dir") + "/testdata/TestData.xlsx";
		FileInputStream fis = new FileInputStream(filePath);
		
		 Object sheet;
		 int rows = ((Object) sheet).getPhysicalNumberOfRows(2);
		 
	        int cols = ((Object) sheet).getRow(1).getLastCellNum(1);
	        
	        Object[][] data = new Object[rows - 1][cols];
	        for (int i = 1; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
	            }
	        }
	        wb.close();
	        return data;
	    }
	}

				
	}
}
}
