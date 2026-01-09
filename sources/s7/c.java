package s7;

import com.cv.lufick.common.helper.r2;
import java.util.HashSet;
import java.util.Iterator;
import w7.i;
/* compiled from: ExportTextPool.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    private static int f52301c;

    /* renamed from: a  reason: collision with root package name */
    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f52302a;

    /* renamed from: b  reason: collision with root package name */
    private HashSet<y6.b> f52303b = new HashSet<>();

    public c() {
        r2.o("TEXTURE_POOL", "POOL CREATED : SIZE " + f52301c);
        f52301c = 0;
    }

    private synchronized y6.b d(int i10, int i11) {
        y6.b bVar;
        Iterator<y6.b> it2 = this.f52303b.iterator();
        if (it2.hasNext()) {
            bVar = it2.next();
            it2.remove();
            bVar.A(i10, i11);
        } else {
            bVar = null;
        }
        return bVar;
    }

    public synchronized void a(y6.b bVar) {
        if (bVar == null) {
            return;
        }
        this.f52303b.add(bVar);
    }

    public synchronized y6.b b(int i10, int i11) {
        y6.b d10;
        d10 = d(i10, i11);
        if (d10 == null) {
            d10 = new y6.b(i10, i11);
            d10.t(9729, 33071);
            f52301c++;
            r2.o("TEXTURE_POOL", "CREATING TEXTURE, TOTAL SIZE : " + f52301c);
        }
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar = this.f52302a;
        if (bVar != null && bVar.c() != null) {
            this.f52302a.c().m(new i(f52301c));
        }
        return d10;
    }

    public synchronized y6.b c(y6.b bVar, int i10, int i11) {
        if (bVar == null) {
            bVar = b(i10, i11);
        } else {
            bVar.A(i10, i11);
        }
        return bVar;
    }

    public synchronized void e() {
        Iterator<y6.b> it2 = this.f52303b.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            it2.next().d();
            i10++;
        }
        r2.o("TEXTURE_POOL", "RELEASED TEXTURE SIZE : " + i10);
    }

    public void f(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f52302a = bVar;
    }
}
