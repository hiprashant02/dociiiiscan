package xj;
/* compiled from: Standard.kt */
/* loaded from: classes5.dex */
public final class n extends Error {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String message) {
        super(message);
        kotlin.jvm.internal.r.g(message, "message");
    }

    public /* synthetic */ n(String str, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? "An operation is not implemented." : str);
    }
}
