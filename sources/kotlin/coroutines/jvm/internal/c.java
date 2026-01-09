package kotlin.coroutines.jvm.internal;
/* compiled from: ContinuationImpl.kt */
/* loaded from: classes5.dex */
public final class c implements bk.e<Object> {

    /* renamed from: a  reason: collision with root package name */
    public static final c f48028a = new c();

    private c() {
    }

    @Override // bk.e
    public bk.i getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // bk.e
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
