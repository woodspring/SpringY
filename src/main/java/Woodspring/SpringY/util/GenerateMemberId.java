package Woodspring.SpringY.util;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

public class GenerateMemberId {
    AtomicLong memId = new AtomicLong(100);
    static volatile GenerateMemberId memberId = null;
    static ReentrantLock rLock = new ReentrantLock();
    static public GenerateMemberId generateMemberId() {
        if ( memberId == null) {
            rLock.lock();
            try {
                memberId = new GenerateMemberId();
            } finally {
                rLock.unlock();
            }
        }
        return memberId;
    }
    private GenerateMemberId() {

    }

    public Long getMemberId() {
        return memId.getAndIncrement();
    }
}
