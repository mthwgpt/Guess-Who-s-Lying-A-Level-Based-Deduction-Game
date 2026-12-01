package guesswholying.engine;

/** One case template: title, time, story, roles and the places/activities. */
public class Scenario {
    public String title, intro, time; public String[] roles, where, doing;
    public Scenario(String title, String time, String intro, String roles, String... places) {
        this.title = title; this.time = time; this.intro = intro; this.roles = roles.split(",");
        where = new String[places.length]; doing = new String[places.length];
        for (int i = 0; i < places.length; i++) { String[] p = places[i].split("\\|"); where[i] = p[0]; doing[i] = p[1]; }
    }
}
