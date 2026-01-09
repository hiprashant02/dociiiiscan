package zendesk.classic.messaging.ui;

import android.view.View;
import zendesk.classic.messaging.ui.c0;
/* compiled from: MessagingCell.java */
/* loaded from: classes5.dex */
class p<T, V extends View & c0<T>> {

    /* renamed from: a  reason: collision with root package name */
    private final String f56512a;

    /* renamed from: b  reason: collision with root package name */
    private final T f56513b;

    /* renamed from: c  reason: collision with root package name */
    private final int f56514c;

    /* renamed from: d  reason: collision with root package name */
    private final Class<V> f56515d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(String str, T t10, int i10, Class<V> cls) {
        this.f56512a = str;
        this.f56513b = t10;
        this.f56514c = i10;
        this.f56515d = cls;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(p pVar) {
        if (c().equals(pVar.c()) && pVar.f56513b.equals(this.f56513b)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(V v10) {
        ((c0) v10).update(this.f56513b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c() {
        return this.f56512a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.f56514c;
    }

    public Class<V> e() {
        return this.f56515d;
    }
}
