class VipRoom extends Room{
    public VipRoom(int number, RoomSize roomSize) {
        super(number, roomSize);
    }

    @Override
    public RoomSize getRoomSize() {
        return super.getRoomSize();
    }

    @Override
    public double getPrice() {
        return switch (roomSize) {
            case SMALL -> 1000;
            case MEDIUM -> 2000;
            case LARGE -> 3000;
        };
    }
}
