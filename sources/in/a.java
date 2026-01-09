package in;
/* loaded from: classes5.dex */
public abstract class a {
    public static long a(long j10, long j11, int i10) {
        long j12 = j11 & ((j10 >>> i10) ^ j10);
        return j10 ^ (j12 ^ (j12 << i10));
    }
}
