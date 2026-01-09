package zendesk.classic.messaging;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
/* compiled from: MessagingConversationLog.java */
/* loaded from: classes5.dex */
class p {

    /* renamed from: d  reason: collision with root package name */
    private static final Comparator<hp.k> f56228d = new a();

    /* renamed from: a  reason: collision with root package name */
    private final t f56229a;

    /* renamed from: b  reason: collision with root package name */
    private final List<MessagingItem> f56230b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<d> f56231c = new ArrayList();

    /* compiled from: MessagingConversationLog.java */
    /* loaded from: classes5.dex */
    class a implements Comparator<hp.k> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(hp.k kVar, hp.k kVar2) {
            return kVar.a().compareTo(kVar2.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(t tVar) {
        this.f56229a = tVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(d dVar) {
        this.f56231c.add(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(List<MessagingItem> list) {
        this.f56230b.clear();
        if (bj.a.i(list)) {
            this.f56230b.addAll(list);
        }
    }
}
