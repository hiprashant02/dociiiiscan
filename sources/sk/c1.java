package sk;
/* compiled from: EventLoop.common.kt */
/* loaded from: classes5.dex */
public final class c1 {

    /* renamed from: a  reason: collision with root package name */
    private static final xk.g0 f52526a = new xk.g0("REMOVED_TASK");

    /* renamed from: b  reason: collision with root package name */
    private static final xk.g0 f52527b = new xk.g0("CLOSED_EMPTY");

    public static final long c(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        if (j10 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j10;
    }
}
