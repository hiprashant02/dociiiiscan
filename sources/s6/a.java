package s6;

import com.box.androidsdk.content.models.BoxFolder;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.model.e;
import com.cv.lufick.common.model.f;
import com.cv.lufick.common.model.q;
import n6.g;
/* compiled from: CurrentTagHolder.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static f f52285a = f.f13847d;

    private static void a(long j10, String str) {
        try {
            f fVar = f52285a;
            if (fVar != null && fVar.b()) {
                g.c(f52285a.f13850a, j10, str);
                r2.j("TAG: added to tag:" + str + ": document ID:" + j10, 2);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void b(com.cv.lufick.common.misc.a aVar) {
        try {
            if (aVar instanceof e) {
                long o10 = ((e) aVar).o();
                long i10 = ((e) aVar).i();
                if (o10 == 0) {
                    a(i10, "bucket");
                }
            } else if (aVar instanceof q) {
                long g10 = ((q) aVar).g();
                long A = ((q) aVar).A();
                if (g10 == 0) {
                    a(A, BoxFolder.TYPE);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
