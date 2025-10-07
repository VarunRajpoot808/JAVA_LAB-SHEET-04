12. Inner (Non-Static) Class Example – Library and Member

class Library {
    private String libraryName = "City Central Library";

    // Non-static inner class
    class Member {
        String memberName;
        int memberId;

        Member(String name, int id) {
            this.memberName = name;
            this.memberId = id;
        }

        void displayInfo() {
            System.out.println("Library: " + libraryName);
            System.out.println("Member Name: " + memberName);
            System.out.println("Member ID: " + memberId);
        }
    }

    public static void main(String[] args) {
        Library lib = new Library();

        // Create inner class object using outer class instance
        Library.Member m1 = lib.new Member("Ayush Kumar", 101);
        m1.displayInfo();
    }
}
