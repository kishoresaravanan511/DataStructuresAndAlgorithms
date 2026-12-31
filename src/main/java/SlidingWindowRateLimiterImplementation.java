import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class SlidingWindowRateLimiterImplementation
{
    public static void main(String[] args) {
        RateLimiter limiter = new RateLimiter(3,10);

        System.out.println(
        limiter.allowRequest("user1", 1)+" " +
        limiter.allowRequest("user1", 3) +" "  +
        limiter.allowRequest("user1", 7) + " "  +
        limiter.allowRequest("user1", 8) + " " +
        limiter.allowRequest("user2", 8) + " " +
        limiter.allowRequest("user1", 11)
                );
    }
}
class RateLimiter {
    private final int maxRequests;
    private final long windowSizeInSeconds;
    private final Map<String, Queue<Long>> userReq;
    public RateLimiter(int maxRequests, long windowSizeInSeconds) {
        this.maxRequests = maxRequests;
        this.windowSizeInSeconds = windowSizeInSeconds;
        this.userReq = new HashMap<>();
    }

    public boolean allowRequest(String userId, long timestampInSeconds) {
        Queue<Long> timestamps = userReq.computeIfAbsent(userId,x -> new ArrayDeque<>());

        long windowStart = timestampInSeconds - windowSizeInSeconds;

        while(!timestamps.isEmpty()  && timestamps.peek() <= windowStart)
        {
            timestamps.poll();
        }
        if(timestamps.size() < maxRequests)
        {
            timestamps.offer(timestampInSeconds);
            return true;
        }
        return false;
    }
}