package zendesk.belvedere;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import zendesk.belvedere.b;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ImageStreamModel.java */
/* loaded from: classes5.dex */
public class j implements k {

    /* renamed from: a  reason: collision with root package name */
    private final n f55969a;

    /* renamed from: b  reason: collision with root package name */
    private final List<s> f55970b;

    /* renamed from: c  reason: collision with root package name */
    private final List<t> f55971c;

    /* renamed from: d  reason: collision with root package name */
    private final List<t> f55972d;

    /* renamed from: e  reason: collision with root package name */
    private final long f55973e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f55974f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Context context, b.c cVar) {
        this.f55969a = new n(context);
        this.f55970b = cVar.e();
        this.f55971c = cVar.g();
        this.f55972d = cVar.a();
        this.f55973e = cVar.f();
        this.f55974f = cVar.i();
    }

    private s m(int i10) {
        for (s sVar : this.f55970b) {
            if (sVar.f() == i10) {
                return sVar;
            }
        }
        return null;
    }

    private List<t> n(List<t> list, List<t> list2) {
        HashSet hashSet = new HashSet(list.size());
        for (t tVar : list) {
            hashSet.add(tVar.j());
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        arrayList.addAll(list);
        for (int size = list2.size() - 1; size >= 0; size--) {
            t tVar2 = list2.get(size);
            if (!hashSet.contains(tVar2.j())) {
                arrayList.add(0, tVar2);
            }
        }
        return arrayList;
    }

    @Override // zendesk.belvedere.k
    public s a() {
        s l10 = l();
        if (l10 == null) {
            return null;
        }
        Intent a10 = l10.a();
        a10.setPackage("com.google.android.apps.photos");
        a10.setAction("android.intent.action.GET_CONTENT");
        return l10;
    }

    @Override // zendesk.belvedere.k
    public long b() {
        return this.f55973e;
    }

    @Override // zendesk.belvedere.k
    public boolean c() {
        if (l() != null) {
            return true;
        }
        return false;
    }

    @Override // zendesk.belvedere.k
    public boolean d() {
        if (h() != null) {
            return true;
        }
        return false;
    }

    @Override // zendesk.belvedere.k
    public List<t> e(t tVar) {
        this.f55971c.remove(tVar);
        return this.f55971c;
    }

    @Override // zendesk.belvedere.k
    public List<t> f() {
        return this.f55971c;
    }

    @Override // zendesk.belvedere.k
    public boolean g() {
        return this.f55974f;
    }

    @Override // zendesk.belvedere.k
    public s h() {
        return m(2);
    }

    @Override // zendesk.belvedere.k
    public List<t> i(t tVar) {
        this.f55971c.add(tVar);
        return this.f55971c;
    }

    @Override // zendesk.belvedere.k
    public boolean j() {
        if (l() != null && this.f55969a.a("com.google.android.apps.photos")) {
            return true;
        }
        return false;
    }

    @Override // zendesk.belvedere.k
    public List<t> k() {
        return n(this.f55969a.b(500), n(this.f55972d, this.f55971c));
    }

    @Override // zendesk.belvedere.k
    public s l() {
        return m(1);
    }
}
