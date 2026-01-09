package pm;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.cms.CMSException;
/* loaded from: classes5.dex */
class j {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f50475a;

    /* renamed from: b  reason: collision with root package name */
    private static final Set f50476b;

    /* renamed from: c  reason: collision with root package name */
    private static final Set f50477c;

    /* renamed from: d  reason: collision with root package name */
    private static final Set f50478d;

    static {
        HashSet hashSet = new HashSet();
        f50475a = hashSet;
        HashSet hashSet2 = new HashSet();
        f50476b = hashSet2;
        HashSet hashSet3 = new HashSet();
        f50477c = hashSet3;
        HashSet hashSet4 = new HashSet();
        f50478d = hashSet4;
        hashSet.add("DES");
        hashSet.add("DESEDE");
        hashSet.add(dm.a.f41526e.w());
        hashSet.add(em.e.E.w());
        hashSet.add(em.e.T1.w());
        hashSet2.add(lm.g.X1);
        hashSet2.add(gm.b.R);
        hashSet2.add(gm.b.S);
        hashSet2.add(gm.b.T);
        hashSet2.add(gm.b.U);
        hashSet3.add(lm.g.W1);
        hashSet3.add(lm.g.U1);
        hashSet3.add(gm.b.N);
        hashSet3.add(gm.b.J);
        hashSet3.add(gm.b.O);
        hashSet3.add(gm.b.K);
        hashSet3.add(gm.b.P);
        hashSet3.add(gm.b.L);
        hashSet3.add(gm.b.Q);
        hashSet3.add(gm.b.M);
        hashSet4.add(sl.a.E);
        hashSet4.add(fm.a.f42650l);
        hashSet4.add(fm.a.f42651m);
    }

    private static rl.b a(org.bouncycastle.asn1.l lVar) {
        try {
            rl.b i10 = rl.b.i(lVar.t());
            if (i10 != null) {
                return i10;
            }
            throw new CMSException("No content found.");
        } catch (IOException e10) {
            throw new CMSException("IOException reading content.", e10);
        } catch (ClassCastException e11) {
            throw new CMSException("Malformed content.", e11);
        } catch (IllegalArgumentException e12) {
            throw new CMSException("Malformed content.", e12);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static rl.b b(byte[] bArr) {
        return a(new org.bouncycastle.asn1.l(bArr));
    }

    public static byte[] c(InputStream inputStream) {
        return qo.a.c(inputStream);
    }
}
