package cn.xiaozhou233.orangex.manager;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class FriendManager {
    private final List<String> friends = new ArrayList<String>();

    public void addFriend(String name) {
        if (!this.isFriend(name)) {
            this.friends.add(name);
        }
    }

    public void removeFriend(String name) {
        this.friends.removeIf(friend -> friend.equalsIgnoreCase(name));
    }

    public boolean isFriend(String name) {
        return this.friends.stream().anyMatch(friend -> friend.equalsIgnoreCase(name));
    }

    public String getFriendsFormatted() {
        return String.join((CharSequence)"\n", this.friends);
    }

    public void clear() {
        this.friends.clear();
    }

    @Generated
    public List<String> getFriends() {
        return this.friends;
    }
}
