class Doctor {
    void fee() { System.out.println("General Fee: 300"); }
}

class Dentist extends Doctor {
    void fee() { System.out.println("Dentist Fee: 500"); }
}