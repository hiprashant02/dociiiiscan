package pb;

import pb.d;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
final class y extends d.a {

    /* renamed from: a  reason: collision with root package name */
    private int f50236a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f50237b;

    /* renamed from: c  reason: collision with root package name */
    private byte f50238c;

    @Override // pb.d.a
    public final d a() {
        if (this.f50238c != 3) {
            StringBuilder sb2 = new StringBuilder();
            if ((this.f50238c & 1) == 0) {
                sb2.append(" appUpdateType");
            }
            if ((this.f50238c & 2) == 0) {
                sb2.append(" allowAssetPackDeletion");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
        }
        return new a0(this.f50236a, this.f50237b, null);
    }

    @Override // pb.d.a
    public final d.a b(boolean z10) {
        this.f50237b = z10;
        this.f50238c = (byte) (this.f50238c | 2);
        return this;
    }

    public final d.a c(int i10) {
        this.f50236a = i10;
        this.f50238c = (byte) (this.f50238c | 1);
        return this;
    }
}
