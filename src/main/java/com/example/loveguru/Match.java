package com.example.loveguru;

import java.util.ArrayList;
import java.util.List;

public class Match {
    private int[] compatibility; // religion=50, cast=20, city=5, age difference=5, hobbies=15

    public Match(ArrayList<Profile> profiles, Profile p1) {
        compatibility = new int[profiles.size()];
        matchHobbies(profiles, p1);
        matchCast(profiles, p1);
        matchCity(profiles, p1);
        matchAgeDifference(profiles, p1);
        matchReligion(profiles, p1);
    }



    public void matchHobbies(ArrayList<Profile> profiles, Profile p1) {
        for (Profile p : profiles) {
            for (Hobbies hobby : p1.getHobby()) {
                if (p.getHobby().contains(hobby)) {
                    compatibility[profiles.indexOf(p)] += 5;
                    break; // Break the loop once a match is found to avoid duplicate increments
                }
            }
        }
    }

    public void matchReligion(ArrayList<Profile> profiles, Profile p1) {
        for (Profile p : profiles) {
            if (p.getReligion().equals(p1.getReligion())) {
                compatibility[profiles.indexOf(p)] += 50;
            }
        }
    }

    public void matchCast(ArrayList<Profile> profiles, Profile p1) {
        for (Profile p : profiles) {
            if (p.getCast().equals(p1.getCast())) {
                compatibility[profiles.indexOf(p)] += 20;
            }
        }
    }

    public void matchCity(ArrayList<Profile> profiles, Profile p1) {
        for (Profile p : profiles) {
            if (p.getCity().equals(p1.getCity())) {
                compatibility[profiles.indexOf(p)] += 5;
            }
        }
    }

    public void matchAgeDifference(ArrayList<Profile> profiles, Profile p1) {
        for (Profile p : profiles) {
            if (Math.abs(p.getAge() - p1.getAge()) <= 5) {
                compatibility[profiles.indexOf(p)] += 5;
            }
        }
    }

    public List<Profile> compatibleProfiles(ArrayList<Profile> profiles, Profile p1) {
        ArrayList<Profile> compatible = new ArrayList<>();
        for (int i = 0; i < compatibility.length; i++) {
            if (compatibility[i] > 60 && !profiles.get(i).getGender().equals(p1.getGender())) {
                compatible.add(profiles.get(i));
            }
        }
        return compatible;
    }
}
