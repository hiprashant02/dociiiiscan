package zendesk.classic.messaging.ui;
/* compiled from: MessagingCellFactory_Factory.java */
/* loaded from: classes5.dex */
public final class r implements dagger.internal.b<q> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<MessagingCellPropsFactory> f56540a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<ip.a> f56541b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<hp.i> f56542c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<zendesk.classic.messaging.e> f56543d;

    /* renamed from: e  reason: collision with root package name */
    private final vj.a<d> f56544e;

    /* renamed from: f  reason: collision with root package name */
    private final vj.a<b> f56545f;

    /* renamed from: g  reason: collision with root package name */
    private final vj.a<Boolean> f56546g;

    public r(vj.a<MessagingCellPropsFactory> aVar, vj.a<ip.a> aVar2, vj.a<hp.i> aVar3, vj.a<zendesk.classic.messaging.e> aVar4, vj.a<d> aVar5, vj.a<b> aVar6, vj.a<Boolean> aVar7) {
        this.f56540a = aVar;
        this.f56541b = aVar2;
        this.f56542c = aVar3;
        this.f56543d = aVar4;
        this.f56544e = aVar5;
        this.f56545f = aVar6;
        this.f56546g = aVar7;
    }

    public static r a(vj.a<MessagingCellPropsFactory> aVar, vj.a<ip.a> aVar2, vj.a<hp.i> aVar3, vj.a<zendesk.classic.messaging.e> aVar4, vj.a<d> aVar5, vj.a<b> aVar6, vj.a<Boolean> aVar7) {
        return new r(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static q c(MessagingCellPropsFactory messagingCellPropsFactory, ip.a aVar, hp.i iVar, zendesk.classic.messaging.e eVar, Object obj, Object obj2, boolean z10) {
        return new q(messagingCellPropsFactory, aVar, iVar, eVar, (d) obj, (b) obj2, z10);
    }

    @Override // vj.a
    /* renamed from: b */
    public q get() {
        return c(this.f56540a.get(), this.f56541b.get(), this.f56542c.get(), this.f56543d.get(), this.f56544e.get(), this.f56545f.get(), this.f56546g.get().booleanValue());
    }
}
