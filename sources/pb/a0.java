package pb;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
final class a0 extends d {

    /* renamed from: a  reason: collision with root package name */
    private final int f50194a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f50195b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ a0(int i10, boolean z10, z zVar) {
        this.f50194a = i10;
        this.f50195b = z10;
    }

    @Override // pb.d
    public final boolean a() {
        return this.f50195b;
    }

    @Override // pb.d
    public final int b() {
        return this.f50194a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f50194a == dVar.b() && this.f50195b == dVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = this.f50194a ^ 1000003;
        if (true != this.f50195b) {
            i10 = 1237;
        } else {
            i10 = 1231;
        }
        return (i11 * 1000003) ^ i10;
    }

    public final String toString() {
        int i10 = this.f50194a;
        boolean z10 = this.f50195b;
        return "AppUpdateOptions{appUpdateType=" + i10 + ", allowAssetPackDeletion=" + z10 + "}";
    }
}
