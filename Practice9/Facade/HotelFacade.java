package Practice9.Facade;

// Facade
class HotelFacade {
    private RoomBookingSystem room = new RoomBookingSystem();
    private RestaurantSystem restaurant = new RestaurantSystem();
    private EventManagementSystem event = new EventManagementSystem();
    private CleaningService cleaning = new CleaningService();

    public void bookRoomWithServices() {
        room.bookRoom();
        restaurant.orderFood();
        cleaning.scheduleCleaning();
    }

    public void organizeEventWithRooms() {
        event.organizeEvent();
        room.bookRoom();
    }

    public void bookTableWithTaxi() {
        restaurant.bookTable();
        System.out.println("Taxi called");
    }

    public void cancelBooking() {
        room.cancelRoom();
    }
}
