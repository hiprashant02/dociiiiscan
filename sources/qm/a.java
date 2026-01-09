package qm;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.PrivateKey;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.q;
import org.bouncycastle.cms.CMSException;
/* loaded from: classes5.dex */
class a {

    /* renamed from: a  reason: collision with root package name */
    private static final Set f51172a;

    /* renamed from: b  reason: collision with root package name */
    private static final Set f51173b;

    /* renamed from: c  reason: collision with root package name */
    private static final Set f51174c;

    static {
        HashSet hashSet = new HashSet();
        f51172a = hashSet;
        HashSet hashSet2 = new HashSet();
        f51173b = hashSet2;
        HashSet hashSet3 = new HashSet();
        f51174c = hashSet3;
        hashSet.add(lm.g.X1);
        hashSet.add(gm.b.R);
        hashSet.add(gm.b.S);
        hashSet.add(gm.b.T);
        hashSet.add(gm.b.U);
        hashSet2.add(lm.g.W1);
        hashSet2.add(lm.g.U1);
        hashSet2.add(gm.b.N);
        hashSet2.add(gm.b.J);
        hashSet2.add(gm.b.O);
        hashSet2.add(gm.b.K);
        hashSet2.add(gm.b.P);
        hashSet2.add(gm.b.L);
        hashSet2.add(gm.b.Q);
        hashSet2.add(gm.b.M);
        hashSet3.add(sl.a.E);
        hashSet3.add(sl.a.f52633m);
        hashSet3.add(fm.a.f42650l);
        hashSet3.add(fm.a.f42651m);
        hashSet3.add(fm.a.f42645g);
        hashSet3.add(fm.a.f42646h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PrivateKey a(PrivateKey privateKey) {
        if (privateKey instanceof dn.b) {
            return a(((dn.b) privateKey).a());
        }
        return privateKey;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(q qVar) {
        return f51174c.contains(qVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(AlgorithmParameters algorithmParameters, ol.c cVar) {
        try {
            dn.a.a(algorithmParameters, cVar);
        } catch (IOException e10) {
            throw new CMSException("error encoding algorithm parameters.", e10);
        }
    }
}
