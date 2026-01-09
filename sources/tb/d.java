package tb;

import android.app.PendingIntent;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
final class d extends a {

    /* renamed from: a  reason: collision with root package name */
    private final PendingIntent f52974a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f52975b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent != null) {
            this.f52974a = pendingIntent;
            this.f52975b = z10;
            return;
        }
        throw new NullPointerException("Null pendingIntent");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // tb.a
    public final PendingIntent a() {
        return this.f52974a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // tb.a
    public final boolean e() {
        return this.f52975b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f52974a.equals(aVar.a()) && this.f52975b == aVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (this.f52974a.hashCode() ^ 1000003) * 1000003;
        if (true != this.f52975b) {
            i10 = 1237;
        } else {
            i10 = 1231;
        }
        return hashCode ^ i10;
    }

    public final String toString() {
        String obj = this.f52974a.toString();
        boolean z10 = this.f52975b;
        return "ReviewInfo{pendingIntent=" + obj + ", isNoOp=" + z10 + "}";
    }
}
