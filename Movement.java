public class Movement {

    private final String movementId;
    private final Item item;
    private final String direction;
    private final int quantity;
    private final String warehouse;

    public Movement(String movementId, Item item, String direction, int quantity, String warehouse) {

        if (movementId == null || movementId.isEmpty()) {
            throw new IllegalArgumentException("Invalid movement ID");
        }

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }

        if (direction == null || (!direction.equals("in") && !direction.equals("out"))) {
            throw new IllegalArgumentException("Invalid direction");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (warehouse == null || warehouse.isEmpty()) {
            throw new IllegalArgumentException("Invalid warehouse");
        }

        this.movementId = movementId;
        this.item = item;
        this.direction = direction;
        this.quantity = quantity;
        this.warehouse = warehouse;
    }

    public String getMovementId() {
        return movementId;
    }

    public Item getItem() {
        return item;
    }

    public String getDirection() {
        return direction;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getWarehouse() {
        return warehouse;
    }
}