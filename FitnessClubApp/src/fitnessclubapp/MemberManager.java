/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnessclubapp;

import java.util.ArrayList;
import java.util.List;

// MemberManager keeps track of all the members that staff have added.
public class MemberManager {

    // The list that stores every member (starts empty)
    private List<Member> members = new ArrayList<>();

    // Adds a new member to the end of the list.
    public void addMember(Member member) {
        members.add(member);
    }

    // Deletes the member with this ID. Returns true if one was removed.
    public boolean deleteMember(String memberId) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getMemberId().equalsIgnoreCase(memberId)) {
                members.remove(i);
                return true;
            }
        }
        return false;
    }

    // Returns the full list.
    public List<Member> getMembers() {
        return members;
    }
}