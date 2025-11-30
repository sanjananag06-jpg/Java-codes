class Payment { void pay() { System.out.println("Processing"); } }
class UPI extends Payment { void pay() { System.out.println("UPI"); } }
class Card extends Payment { void pay() { System.out.println("Card"); } }