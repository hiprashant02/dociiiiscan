package s2;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final String f52193a;

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f52194a;

        /* synthetic */ a(h0 h0Var) {
        }

        public j a() {
            if (this.f52194a != null) {
                return new j(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public a b(String str) {
            this.f52194a = str;
            return this;
        }
    }

    /* synthetic */ j(a aVar, i0 i0Var) {
        this.f52193a = aVar.f52194a;
    }

    public static a a() {
        return new a(null);
    }

    public final String b() {
        return this.f52193a;
    }
}
