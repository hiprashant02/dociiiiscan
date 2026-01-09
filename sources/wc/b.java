package wc;

import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import io.grpc.p0;
/* compiled from: FirebaseClientGrpcMetadataProvider.java */
/* loaded from: classes2.dex */
public class b implements k {

    /* renamed from: d  reason: collision with root package name */
    private static final p0.g<String> f54196d;

    /* renamed from: e  reason: collision with root package name */
    private static final p0.g<String> f54197e;

    /* renamed from: f  reason: collision with root package name */
    private static final p0.g<String> f54198f;

    /* renamed from: a  reason: collision with root package name */
    private final ad.b<HeartBeatInfo> f54199a;

    /* renamed from: b  reason: collision with root package name */
    private final ad.b<id.i> f54200b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.firebase.k f54201c;

    static {
        p0.d<String> dVar = p0.f46499e;
        f54196d = p0.g.e("x-firebase-client-log-type", dVar);
        f54197e = p0.g.e("x-firebase-client", dVar);
        f54198f = p0.g.e("x-firebase-gmpid", dVar);
    }

    public b(ad.b<id.i> bVar, ad.b<HeartBeatInfo> bVar2, com.google.firebase.k kVar) {
        this.f54200b = bVar;
        this.f54199a = bVar2;
        this.f54201c = kVar;
    }

    private void b(p0 p0Var) {
        com.google.firebase.k kVar = this.f54201c;
        if (kVar == null) {
            return;
        }
        String c10 = kVar.c();
        if (c10.length() != 0) {
            p0Var.p(f54198f, c10);
        }
    }

    @Override // wc.k
    public void a(p0 p0Var) {
        if (this.f54199a.get() != null && this.f54200b.get() != null) {
            int code = this.f54199a.get().b("fire-fst").getCode();
            if (code != 0) {
                p0Var.p(f54196d, Integer.toString(code));
            }
            p0Var.p(f54197e, this.f54200b.get().getUserAgent());
            b(p0Var);
        }
    }
}
