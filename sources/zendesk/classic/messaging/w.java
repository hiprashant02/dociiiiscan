package zendesk.classic.messaging;

import android.content.res.Resources;
import java.util.List;
/* compiled from: MessagingModel_Factory.java */
/* loaded from: classes5.dex */
public final class w implements dagger.internal.b<v> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Resources> f56637a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<List<c>> f56638b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<o> f56639c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<p> f56640d;

    public w(vj.a<Resources> aVar, vj.a<List<c>> aVar2, vj.a<o> aVar3, vj.a<p> aVar4) {
        this.f56637a = aVar;
        this.f56638b = aVar2;
        this.f56639c = aVar3;
        this.f56640d = aVar4;
    }

    public static w a(vj.a<Resources> aVar, vj.a<List<c>> aVar2, vj.a<o> aVar3, vj.a<p> aVar4) {
        return new w(aVar, aVar2, aVar3, aVar4);
    }

    public static v c(Resources resources, List<c> list, o oVar, Object obj) {
        return new v(resources, list, oVar, (p) obj);
    }

    @Override // vj.a
    /* renamed from: b */
    public v get() {
        return c(this.f56637a.get(), this.f56638b.get(), this.f56639c.get(), this.f56640d.get());
    }
}
