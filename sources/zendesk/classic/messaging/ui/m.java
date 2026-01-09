package zendesk.classic.messaging.ui;

import java.util.ArrayList;
import zendesk.classic.messaging.ui.InputBox;
/* compiled from: InputBoxConsumer.java */
/* loaded from: classes5.dex */
public class m implements InputBox.f {

    /* renamed from: a  reason: collision with root package name */
    private final hp.i f56500a;

    /* renamed from: b  reason: collision with root package name */
    private final zendesk.classic.messaging.e f56501b;

    /* renamed from: c  reason: collision with root package name */
    private final zendesk.belvedere.e f56502c;

    /* renamed from: d  reason: collision with root package name */
    private final zendesk.belvedere.a f56503d;

    /* renamed from: e  reason: collision with root package name */
    private final hp.d f56504e;

    /* renamed from: f  reason: collision with root package name */
    private final hp.f f56505f;

    public m(hp.i iVar, zendesk.classic.messaging.e eVar, zendesk.belvedere.e eVar2, zendesk.belvedere.a aVar, hp.d dVar, hp.f fVar) {
        this.f56500a = iVar;
        this.f56501b = eVar;
        this.f56502c = eVar2;
        this.f56503d = aVar;
        this.f56504e = dVar;
        this.f56505f = fVar;
    }

    @Override // zendesk.classic.messaging.ui.InputBox.f
    public boolean a(String str) {
        if (bj.g.b(str)) {
            this.f56500a.a(this.f56501b.l(str));
        }
        ArrayList arrayList = new ArrayList();
        for (zendesk.belvedere.t tVar : this.f56504e.c()) {
            arrayList.add(tVar.m());
        }
        if (!arrayList.isEmpty()) {
            this.f56503d.h(arrayList, "zendesk/messaging", this.f56505f);
            this.f56504e.b();
        }
        if (this.f56502c.v()) {
            this.f56502c.dismiss();
            return true;
        }
        return true;
    }
}
