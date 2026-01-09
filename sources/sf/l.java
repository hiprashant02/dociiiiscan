package sf;

import java.util.List;
import java.util.function.Consumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class l implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f52428a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f52429b;

    public /* synthetic */ l(List list, b bVar) {
        this.f52428a = list;
        this.f52429b = bVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str = (String) obj;
        this.f52428a.add(this.f52429b);
    }
}
