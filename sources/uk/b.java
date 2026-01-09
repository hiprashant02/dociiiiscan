package uk;

import xj.e0;
import xk.g0;
import xk.j0;
/* compiled from: BufferedChannel.kt */
/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final i<Object> f53782a = new i<>(-1, null, null, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final int f53783b;

    /* renamed from: c  reason: collision with root package name */
    private static final int f53784c;

    /* renamed from: d  reason: collision with root package name */
    public static final g0 f53785d;

    /* renamed from: e  reason: collision with root package name */
    private static final g0 f53786e;

    /* renamed from: f  reason: collision with root package name */
    private static final g0 f53787f;

    /* renamed from: g  reason: collision with root package name */
    private static final g0 f53788g;

    /* renamed from: h  reason: collision with root package name */
    private static final g0 f53789h;

    /* renamed from: i  reason: collision with root package name */
    private static final g0 f53790i;

    /* renamed from: j  reason: collision with root package name */
    private static final g0 f53791j;

    /* renamed from: k  reason: collision with root package name */
    private static final g0 f53792k;

    /* renamed from: l  reason: collision with root package name */
    private static final g0 f53793l;

    /* renamed from: m  reason: collision with root package name */
    private static final g0 f53794m;

    /* renamed from: n  reason: collision with root package name */
    private static final g0 f53795n;

    /* renamed from: o  reason: collision with root package name */
    private static final g0 f53796o;

    /* renamed from: p  reason: collision with root package name */
    private static final g0 f53797p;

    /* renamed from: q  reason: collision with root package name */
    private static final g0 f53798q;

    /* renamed from: r  reason: collision with root package name */
    private static final g0 f53799r;

    /* renamed from: s  reason: collision with root package name */
    private static final g0 f53800s;

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* compiled from: BufferedChannel.kt */
    /* loaded from: classes5.dex */
    /* synthetic */ class a<E> extends kotlin.jvm.internal.o implements jk.p<Long, i<E>, i<E>> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f53801b = new a();

        a() {
            super(2, b.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final i<E> a(long j10, i<E> iVar) {
            return b.x(j10, iVar);
        }

        @Override // jk.p
        public /* bridge */ /* synthetic */ Object invoke(Long l10, Object obj) {
            return a(l10.longValue(), (i) obj);
        }
    }

    static {
        int e10;
        int e11;
        e10 = j0.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);
        f53783b = e10;
        e11 = j0.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);
        f53784c = e11;
        f53785d = new g0("BUFFERED");
        f53786e = new g0("SHOULD_BUFFER");
        f53787f = new g0("S_RESUMING_BY_RCV");
        f53788g = new g0("RESUMING_BY_EB");
        f53789h = new g0("POISONED");
        f53790i = new g0("DONE_RCV");
        f53791j = new g0("INTERRUPTED_SEND");
        f53792k = new g0("INTERRUPTED_RCV");
        f53793l = new g0("CHANNEL_CLOSED");
        f53794m = new g0("SUSPEND");
        f53795n = new g0("SUSPEND_NO_WAITER");
        f53796o = new g0("FAILED");
        f53797p = new g0("NO_RECEIVE_RESULT");
        f53798q = new g0("CLOSE_HANDLER_CLOSED");
        f53799r = new g0("CLOSE_HANDLER_INVOKED");
        f53800s = new g0("NO_CLOSE_CAUSE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i10) {
        if (i10 != 0) {
            if (i10 != Integer.MAX_VALUE) {
                return i10;
            }
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean B(sk.m<? super T> mVar, T t10, jk.l<? super Throwable, e0> lVar) {
        Object j10 = mVar.j(t10, null, lVar);
        if (j10 != null) {
            mVar.A(j10);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean C(sk.m mVar, Object obj, jk.l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        return B(mVar, obj, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j10, boolean z10) {
        long j11;
        if (z10) {
            j11 = 4611686018427387904L;
        } else {
            j11 = 0;
        }
        return j11 + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j10, int i10) {
        return (i10 << 60) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> i<E> x(long j10, i<E> iVar) {
        return new i<>(j10, iVar, iVar.x(), 0);
    }

    public static final <E> pk.f<i<E>> y() {
        return a.f53801b;
    }

    public static final g0 z() {
        return f53793l;
    }
}
