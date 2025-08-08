package data;

import com.poiji.bind.Poiji;
import modelos.ItemProducto;

import java.io.File;
import java.util.List;

public class ExcelReader {
    private static final String dataExcelPath = "src/test/resources/data/dataExcel.xlsx";

    public static List<ItemProducto> leerListaProductsExcel (){
        return Poiji.fromExcel(new File(dataExcelPath), ItemProducto.class);
    }


}
