package zendesk.belvedere;

import android.util.SparseArray;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
/* compiled from: IntentRegistry.java */
/* loaded from: classes5.dex */
class p {

    /* renamed from: a  reason: collision with root package name */
    private SparseArray<t> f56012a = new SparseArray<>();

    private int c() {
        for (int i10 = IronSourceConstants.RV_OPERATIONAL_LOAD_AD; i10 < 1650; i10++) {
            if (this.f56012a.get(i10) == null) {
                return i10;
            }
        }
        r.a("Belvedere", "No slot free. Clearing registry.");
        this.f56012a.clear();
        return c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i10) {
        synchronized (this) {
            this.f56012a.remove(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t b(int i10) {
        t tVar;
        synchronized (this) {
            tVar = this.f56012a.get(i10);
        }
        return tVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        int c10;
        synchronized (this) {
            c10 = c();
            this.f56012a.put(c10, t.e());
        }
        return c10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(int i10, t tVar) {
        synchronized (this) {
            this.f56012a.put(i10, tVar);
        }
    }
}
