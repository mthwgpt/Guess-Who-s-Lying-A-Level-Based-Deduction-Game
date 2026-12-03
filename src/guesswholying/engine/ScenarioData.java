package guesswholying.engine;

/** Scenario catalogue and the name pools. */
public final class ScenarioData {
    public static final Scenario[] SCENARIOS = {
        new Scenario("The Missing Wallet", "12:30 PM",
            "A customer's wallet was taken from a table in Rosa's Cafe during the lunch rush. "
          + "Nobody saw who took it. Everyone was asked where they were at 12:30. All but one of them are telling the truth.",
            "Cashier,Waiter,Cook,Cleaner,Customer,Manager,Delivery Rider",
            "at the counter|counting money", "at the front door|greeting people",
            "in the kitchen|cooking lunch", "in the restroom|mopping the floor",
            "at table five|eating lunch", "in the office|checking the bills",
            "outside the shop|waiting for an order"),
        new Scenario("The Stolen Bike", "5:45 PM",
            "A new red bike was stolen from the parking area of a small apartment building. "
          + "The lock was cut and nobody heard a sound. One person is lying about where they were.",
            "Neighbor,Security Guard,Delivery Rider,Landlord,Student,Janitor,Jogger",
            "in the parking area|washing a car", "at the gate|checking visitors",
            "at the main door|giving a package", "in the hallway|talking on the phone",
            "on the stairs|carrying bags", "in the garden|cleaning leaves",
            "on the road|running"),
        new Scenario("The Missing Birthday Cake", "3:00 PM",
            "The big birthday cake was gone from the kitchen table one hour before the party. "
          + "Only the family and a few friends were in the house. One of them is not telling the truth.",
            "Mom,Dad,Big Sister,Little Brother,Aunt,Neighbor,Family Friend",
            "in the kitchen|washing dishes", "in the garage|looking for chairs",
            "in the living room|hanging balloons", "in the garden|playing with the dog",
            "in the bedroom|wrapping a gift", "at the front door|ringing the bell",
            "in the bathroom|washing hands"),
        new Scenario("The Stolen Lunch Money", "10:20 AM",
            "The class money for the school trip was taken from the teacher's bag. "
          + "The bag was in the classroom and the door was open. The principal asked everyone one question, and one answer is a lie.",
            "Teacher,Student,Janitor,Principal,Librarian,Security Guard,Coach",
            "in the classroom|writing on the board", "in the canteen|buying snacks",
            "in the hallway|sweeping the floor", "in the office|signing papers",
            "in the library|reading a book", "at the gate|checking bags",
            "on the playground|playing ball"),
        new Scenario("The Missing Phone", "2:30 PM",
            "The boss's new phone is missing from his desk at the office. "
          + "He left it there for ten minutes while he went out. One worker is not telling the truth.",
            "Boss,Secretary,Driver,Cleaner,New Worker,Accountant,Guard",
            "in the meeting room|reading a report", "at the front desk|answering calls",
            "in the parking lot|washing the car", "in the pantry|making coffee",
            "at the desk|typing emails", "in the accounting room|counting papers",
            "at the entrance|checking IDs"),
        new Scenario("The Stolen Groceries", "7:00 PM",
            "A bag full of groceries was taken from a cart near the door of the supermarket. "
          + "The camera was broken that day. All the workers say they did not see anything, but one of them is lying.",
            "Cashier,Bagger,Store Manager,Shelf Stocker,Customer,Guard,Butcher",
            "at the cashier|scanning items", "at the exit|putting items in bags",
            "in the office|writing a report", "in aisle three|filling the shelves",
            "in the fruit section|picking apples", "at the door|watching the people",
            "in the meat section|cutting chicken"),
        new Scenario("The Broken Window", "4:30 PM",
            "Someone broke the front window of Mrs. Cruz's house with a ball and ran away. "
          + "Many people were on the street at that time. One of them is lying about where they were.",
            "Store Owner,Tricycle Driver,Neighbor,Teenager,Barber,Street Vendor,Old Man",
            "in the store|selling candy", "at the corner|waiting for passengers",
            "at home|cooking a snack", "at the court|playing basketball",
            "in the barber shop|cutting hair", "by the road|selling fish balls",
            "on the bench|reading the newspaper"),
        new Scenario("The Lost Dog", "9:00 AM",
            "Mr. Lim's small brown dog, Bobby, was taken from the park while he was buying water. "
          + "He asked everyone in the park what they were doing. One of them is not telling the truth.",
            "Dog Walker,Park Guard,Ice Cream Seller,Jogger,Gardener,Mother,Photographer",
            "near the lake|walking a dog", "at the gate|opening the park",
            "near the fountain|selling ice cream", "on the track|running",
            "in the flower bed|planting flowers", "on the bench|feeding the baby",
            "under the big tree|taking photos")
    };

    public static final String[] FEMALE = {"Shaina Villanueva", "Kate Cantos", "Camille Epa", "Ayella Carpio", "Gladelyn Ramos", "Lesly Mabini",
        "Erikka Dela Roca", "Rodalyn Ebora", "Kristelle Panganiban", "Ronabel Doliente", "Trixie Ebora", "Karen Ocbina"};
    public static final String[] MALE = {"Mathew Gupit", "Rob Ona", "Jeff Sayson", "Marc Cabodil", "Darren Adao", "Chrismar Acuna",
        "Tier Dela Cruz", "Hendrix Sena", "Cris Manalo", "Clark Abarquez", "Kriz Buela", "Sherwin Cablao"};
}