package ti;

import java.io.Closeable;
import ti.a;
/* compiled from: ApplicationSession.java */
/* loaded from: classes5.dex */
public abstract class a<T extends a<T>> implements Closeable {
    public abstract si.b b();

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(c<T> cVar) {
        if (d(cVar)) {
            return;
        }
        throw new UnsupportedOperationException(cVar.a());
    }

    public boolean d(c<T> cVar) {
        return cVar.b(b());
    }
}
