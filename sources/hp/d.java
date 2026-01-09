package hp;

import java.util.ArrayList;
import java.util.List;
import zendesk.belvedere.t;
/* compiled from: BelvedereMediaHolder.java */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private List<t> f44695a = new ArrayList();

    public void a(List<t> list) {
        this.f44695a.addAll(0, new ArrayList(list));
    }

    public void b() {
        this.f44695a.clear();
    }

    public List<t> c() {
        return new ArrayList(this.f44695a);
    }

    public int d() {
        return this.f44695a.size();
    }

    public void e(List<t> list) {
        this.f44695a.removeAll(new ArrayList(list));
    }
}
