package Practice9.Facade;

// Client
public class Main {
    public static void main(String[] args) {
        HotelFacade facade = new HotelFacade();

        facade.bookRoomWithServices();
        facade.organizeEventWithRooms();
        facade.bookTableWithTaxi();
        facade.cancelBooking();
    }
}