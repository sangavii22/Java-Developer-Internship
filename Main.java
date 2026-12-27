public class Main {

    public static void main(String[] args) {

        Item item = new Item("SKU-001");

        Movement movement = new Movement(
                "MOVEMENT-0001",
                item,
                "in",
                11,
                "WH-B"
        );

        System.out.println("Movement ID: " + movement.getMovementId());
        System.out.println("SKU: " + movement.getItem().getSku());
        System.out.println("Direction: " + movement.getDirection());
        System.out.println("Quantity: " + movement.getQuantity());
        System.out.println("Warehouse: " + movement.getWarehouse());
    }
}