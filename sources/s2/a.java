package s2;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private String f52185a;

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* renamed from: s2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0695a {

        /* renamed from: a  reason: collision with root package name */
        private String f52186a;

        /* synthetic */ C0695a(l lVar) {
        }

        public a a() {
            String str = this.f52186a;
            if (str != null) {
                a aVar = new a(null);
                aVar.f52185a = str;
                return aVar;
            }
            throw new IllegalArgumentException("Purchase token must be set");
        }

        public C0695a b(String str) {
            this.f52186a = str;
            return this;
        }
    }

    /* synthetic */ a(m mVar) {
    }

    public static C0695a b() {
        return new C0695a(null);
    }

    public String a() {
        return this.f52185a;
    }
}
