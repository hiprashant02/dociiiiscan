package l2;

import androidx.work.m;
import androidx.work.n;
import kotlin.jvm.internal.r;
/* compiled from: ConstraintTrackingWorker.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f48228a;

    static {
        String i10 = n.i("ConstraintTrkngWrkr");
        r.f(i10, "tagWithPrefix(\"ConstraintTrkngWrkr\")");
        f48228a = i10;
    }

    public static final /* synthetic */ String a() {
        return f48228a;
    }

    public static final /* synthetic */ boolean b(androidx.work.impl.utils.futures.b bVar) {
        return d(bVar);
    }

    public static final /* synthetic */ boolean c(androidx.work.impl.utils.futures.b bVar) {
        return e(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(androidx.work.impl.utils.futures.b<m.a> bVar) {
        return bVar.o(m.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(androidx.work.impl.utils.futures.b<m.a> bVar) {
        return bVar.o(m.a.b());
    }
}
