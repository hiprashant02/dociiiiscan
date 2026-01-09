package kn;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import km.u;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.openssl.PEMException;
/* loaded from: classes5.dex */
public class e extends ro.d {

    /* renamed from: a  reason: collision with root package name */
    protected final Map f48009a;

    /* loaded from: classes5.dex */
    private class b implements kn.d {
        private b() {
        }

        @Override // kn.d
        public kn.c a(byte[] bArr) {
            try {
                w t10 = w.t(bArr);
                if (t10.size() == 6) {
                    org.bouncycastle.asn1.m s10 = org.bouncycastle.asn1.m.s(t10.v(1));
                    org.bouncycastle.asn1.m s11 = org.bouncycastle.asn1.m.s(t10.v(2));
                    org.bouncycastle.asn1.m s12 = org.bouncycastle.asn1.m.s(t10.v(3));
                    org.bouncycastle.asn1.m s13 = org.bouncycastle.asn1.m.s(t10.v(4));
                    org.bouncycastle.asn1.m s14 = org.bouncycastle.asn1.m.s(t10.v(5));
                    q qVar = lm.g.R1;
                    return new kn.c(new u(new km.a(qVar, new km.i(s10.v(), s11.v(), s12.v())), s13), new em.f(new km.a(qVar, new km.i(s10.v(), s11.v(), s12.v())), s14));
                }
                throw new PEMException("malformed sequence in DSA private key");
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("problem creating DSA private key: " + e11.toString(), e11);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class c implements ro.c {
        private c() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            try {
                t o10 = t.o(bVar.a());
                if (o10 instanceof q) {
                    return t.o(bVar.a());
                }
                if (o10 instanceof w) {
                    return lm.b.h(o10);
                }
                return null;
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("exception extracting EC named curve: " + e11.toString());
            }
        }
    }

    /* loaded from: classes5.dex */
    private class d implements kn.d {
        private d() {
        }

        @Override // kn.d
        public kn.c a(byte[] bArr) {
            try {
                gm.a h10 = gm.a.h(w.t(bArr));
                km.a aVar = new km.a(lm.g.f48600g1, h10.j());
                em.f fVar = new em.f(aVar, h10);
                if (h10.k() != null) {
                    return new kn.c(new u(aVar, h10.k().s()), fVar);
                }
                return new kn.c(null, fVar);
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("problem creating EC private key: " + e11.toString(), e11);
            }
        }
    }

    /* renamed from: kn.e$e  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private class C0614e implements ro.c {
        public C0614e() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            try {
                return new on.b(em.d.h(bVar.a()));
            } catch (Exception e10) {
                throw new PEMException("problem parsing ENCRYPTED PRIVATE KEY: " + e10.toString(), e10);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class f implements ro.c {

        /* renamed from: a  reason: collision with root package name */
        private final kn.d f48014a;

        public f(kn.d dVar) {
            this.f48014a = dVar;
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            boolean z10 = false;
            String str = null;
            for (ro.a aVar : bVar.b()) {
                if (aVar.b().equals("Proc-Type") && aVar.c().equals("4,ENCRYPTED")) {
                    z10 = true;
                } else if (aVar.b().equals("DEK-Info")) {
                    str = aVar.c();
                }
            }
            byte[] a10 = bVar.a();
            try {
                if (z10) {
                    StringTokenizer stringTokenizer = new StringTokenizer(str, SchemaConstants.SEPARATOR_COMMA);
                    return new kn.b(stringTokenizer.nextToken(), org.bouncycastle.util.encoders.b.a(stringTokenizer.nextToken()), a10, this.f48014a);
                }
                return this.f48014a.a(a10);
            } catch (IOException e10) {
                if (z10) {
                    throw new PEMException("exception decoding - please check password and data.", e10);
                }
                throw new PEMException(e10.getMessage(), e10);
            } catch (IllegalArgumentException e11) {
                if (z10) {
                    throw new PEMException("exception decoding - please check password and data.", e11);
                }
                throw new PEMException(e11.getMessage(), e11);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class g implements ro.c {
        private g() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            try {
                return new on.a(bVar.a());
            } catch (Exception e10) {
                throw new PEMException("problem parsing certrequest: " + e10.toString(), e10);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class h implements ro.c {
        private h() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            try {
                return rl.b.i(new org.bouncycastle.asn1.l(bVar.a()).t());
            } catch (Exception e10) {
                throw new PEMException("problem parsing PKCS7 object: " + e10.toString(), e10);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class i implements ro.c {
        public i() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            try {
                return em.f.i(bVar.a());
            } catch (Exception e10) {
                throw new PEMException("problem parsing PRIVATE KEY: " + e10.toString(), e10);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class j implements ro.c {
        public j() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            return u.i(bVar.a());
        }
    }

    /* loaded from: classes5.dex */
    private class k implements kn.d {
        private k() {
        }

        @Override // kn.d
        public kn.c a(byte[] bArr) {
            try {
                w t10 = w.t(bArr);
                if (t10.size() == 9) {
                    em.g k10 = em.g.k(t10);
                    em.h hVar = new em.h(k10.l(), k10.p());
                    km.a aVar = new km.a(em.e.f42196b, i1.f49764b);
                    return new kn.c(new u(aVar, hVar), new em.f(aVar, k10));
                }
                throw new PEMException("malformed sequence in RSA private key");
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("problem creating RSA private key: " + e11.toString(), e11);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class l implements ro.c {
        public l() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            try {
                return new u(new km.a(em.e.f42196b, i1.f49764b), em.h.h(bVar.a()));
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new PEMException("problem extracting key: " + e11.toString(), e11);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class m implements ro.c {
        private m() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            return new mm.b(bVar.a());
        }
    }

    /* loaded from: classes5.dex */
    private class n implements ro.c {
        private n() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            try {
                return new mm.c(bVar.a());
            } catch (Exception e10) {
                throw new PEMException("problem parsing cert: " + e10.toString(), e10);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class o implements ro.c {
        private o() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            try {
                return new mm.d(bVar.a());
            } catch (Exception e10) {
                throw new PEMException("problem parsing cert: " + e10.toString(), e10);
            }
        }
    }

    /* loaded from: classes5.dex */
    private class p implements ro.c {
        private p() {
        }

        @Override // ro.c
        public Object a(ro.b bVar) {
            try {
                return new kn.f(bVar.a());
            } catch (Exception e10) {
                throw new PEMException("problem parsing cert: " + e10.toString(), e10);
            }
        }
    }

    public e(Reader reader) {
        super(reader);
        HashMap hashMap = new HashMap();
        this.f48009a = hashMap;
        hashMap.put("CERTIFICATE REQUEST", new g());
        hashMap.put("NEW CERTIFICATE REQUEST", new g());
        hashMap.put("CERTIFICATE", new o());
        hashMap.put("TRUSTED CERTIFICATE", new p());
        hashMap.put("X509 CERTIFICATE", new o());
        hashMap.put("X509 CRL", new n());
        hashMap.put("PKCS7", new h());
        hashMap.put("CMS", new h());
        hashMap.put("ATTRIBUTE CERTIFICATE", new m());
        hashMap.put("EC PARAMETERS", new c());
        hashMap.put("PUBLIC KEY", new j());
        hashMap.put("RSA PUBLIC KEY", new l());
        hashMap.put("RSA PRIVATE KEY", new f(new k()));
        hashMap.put("DSA PRIVATE KEY", new f(new b()));
        hashMap.put("EC PRIVATE KEY", new f(new d()));
        hashMap.put("ENCRYPTED PRIVATE KEY", new C0614e());
        hashMap.put("PRIVATE KEY", new i());
    }

    public Object readObject() {
        ro.b c10 = c();
        if (c10 != null) {
            String c11 = c10.c();
            Object obj = this.f48009a.get(c11);
            if (obj != null) {
                return ((ro.c) obj).a(c10);
            }
            throw new IOException("unrecognised object: " + c11);
        }
        return null;
    }
}
