/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnessclubapp;

// The Member class holds the details of 1 fitness club member.
// Each time staff add a member, we create one Member object.
public class Member {

    // Fields: the pieces of information stored for each member.
    // They are private so other classes can't change them directly.
    private String memberId;       // unique ID, e.g. "M001"
    private String name;           // member's full name
    private int age;               // whole number, validated between 12 and 100
    private String membershipType; // "Basic", "Standard" or "Premium"
    private int durationMonths;    // how many months they signed up for
    private double totalFee;       // final fee after any discount 

    public Member(String memberId, String name, int age,
                  String membershipType, int durationMonths, double totalFee) {
        // "this.x = x" means: put the value that was passed in into this object's field
        this.memberId = memberId;
        this.name = name;
        this.age = age;
        this.membershipType = membershipType;
        this.durationMonths = durationMonths;
        this.totalFee = totalFee;
    }

    public String getMemberId() {
        return memberId; // send the stored ID back to whoever asked
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public double getTotalFee() {
        return totalFee;
    }
}