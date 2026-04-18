class commonRoom extends Room{
    public commonRoom(int number, RoomSize roomSize) {
        super(number, roomSize);
    }

    @Override
    public RoomSize getRoomSize() {
        return super.getRoomSize();
    }

    @Override
    public double getPrice() {
        return switch (roomSize) {
            case SMALL -> 500;
            case MEDIUM -> 1000;
            case LARGE -> 1500;
        };
    }
}
