package modelos;

import com.poiji.annotation.ExcelCellName;
import com.poiji.annotation.ExcelSheet;

@ExcelSheet("precios")
public class PrecioProducto {
    @ExcelCellName("Name")
    private  String name;
    @ExcelCellName("Price")
    private  int price;

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}
