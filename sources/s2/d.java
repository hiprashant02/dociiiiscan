package s2;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private String f52189a;

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f52190a;

        /* synthetic */ a(w wVar) {
        }

        public d a() {
            String str = this.f52190a;
            if (str != null) {
                d dVar = new d(null);
                dVar.f52189a = str;
                return dVar;
            }
            throw new IllegalArgumentException("Purchase token must be set");
        }

        public a b(String str) {
            this.f52190a = str;
            return this;
        }
    }

    /* synthetic */ d(x xVar) {
    }

    public static a b() {
        return new a(null);
    }

    public String a() {
        return this.f52189a;
    }
}
