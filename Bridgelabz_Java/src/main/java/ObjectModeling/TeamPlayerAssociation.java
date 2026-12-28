/*
 * Q9. Model association between teams and players
 * Practice the problem with a small runnable example.
 */
package ObjectModeling;

public class TeamPlayerAssociation {
    // Demonstrate this operation using the relevant Java API.
    static class Player {
        String name;
        Player(String name) {
            this.name = name;
        }
    }
    static class Team {
        String name;
        java.util.List < Player > players = new java.util.ArrayList <> ();
        Team(String name) {
            this.name = name;
        }
        void add(Player player) {
            players.add(player);
        }
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        Player player = new Player("Ravi");
        Team team = new Team("Blue");
        team.add(player);
        System.out.println(team.name + " has " + team.players.get(0).name);
    }
}
