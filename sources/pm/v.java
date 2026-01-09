package pm;

import org.bouncycastle.asn1.i1;
/* loaded from: classes5.dex */
public interface v extends y {

    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: c  reason: collision with root package name */
        public static final a f50490c;

        /* renamed from: d  reason: collision with root package name */
        public static final a f50491d;

        /* renamed from: e  reason: collision with root package name */
        public static final a f50492e;

        /* renamed from: f  reason: collision with root package name */
        public static final a f50493f;

        /* renamed from: g  reason: collision with root package name */
        public static final a f50494g;

        /* renamed from: a  reason: collision with root package name */
        private final String f50495a;

        /* renamed from: b  reason: collision with root package name */
        final km.a f50496b;

        static {
            org.bouncycastle.asn1.q qVar = em.e.L;
            i1 i1Var = i1.f49764b;
            f50490c = new a("HMacSHA1", new km.a(qVar, i1Var));
            f50491d = new a("HMacSHA224", new km.a(em.e.M, i1Var));
            f50492e = new a("HMacSHA256", new km.a(em.e.N, i1Var));
            f50493f = new a("HMacSHA384", new km.a(em.e.O, i1Var));
            f50494g = new a("HMacSHA512", new km.a(em.e.P, i1Var));
        }

        private a(String str, km.a aVar) {
            this.f50495a = str;
            this.f50496b = aVar;
        }

        public km.a a() {
            return this.f50496b;
        }
    }

    byte[] b(int i10, km.a aVar, int i11);

    int d();

    c0 f(km.a aVar, km.a aVar2, byte[] bArr, byte[] bArr2);
}
