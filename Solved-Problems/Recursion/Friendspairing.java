// give n no. of friends, find the no. of ways to pair them up
// either single or in pairs
public class Friendspairing {
    public static int findFriendsPair(int n) {
        if(n == 1 || n == 2) {
            return n;
        }
        int single = findFriendsPair(n-1);
        int pair = (n-1) * findFriendsPair(n-2);

        return single+pair;
    }
    public static void main(String[] args) {
        System.out.println(findFriendsPair(3));
    }
}
