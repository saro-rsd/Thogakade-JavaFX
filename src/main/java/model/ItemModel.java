package model;

//@Data
//@AllArgsConstructor
//@ToString

public class ItemModel {
    private String ItemCode;
    private String Description;
    private String PackSize;
    private double UnitPrice;
    private int QtyOnHand;

    public ItemModel(String ItemCode, String Description, String PackSize, double UnitPrice, int QtyOnHand) {
        this.ItemCode = ItemCode;
        this.Description = Description;
        this.PackSize = PackSize;
        this.UnitPrice = UnitPrice;
        this.QtyOnHand = QtyOnHand;
    }

    public void setItemCode(String ItemCode) {
        this.ItemCode = ItemCode;
    }

    public String getItemCode() {
        return ItemCode;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }

    public String getDescription() {
        return Description;
    }

    public void setPackSize(String PackSize) {
        this.PackSize = PackSize;
    }

    public String getPackSize() {
        return PackSize;
    }

    public void setUnitPrice(double UnitPrice) {
        this.UnitPrice = UnitPrice;
    }

    public double getUnitPrice() {
        return UnitPrice;
    }

    public void setQtyOnHand(int QtyOnHand) {
        this.QtyOnHand = QtyOnHand;
    }

    public int getQtyOnHand() {
        return QtyOnHand;
    }
}
