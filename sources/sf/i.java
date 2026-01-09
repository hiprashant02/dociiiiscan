package sf;

import com.lowagie.text.pdf.d1;
import java.util.List;
import java.util.function.Consumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class i implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f52425a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f52426b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d1 f52427c;

    public /* synthetic */ i(m mVar, List list, d1 d1Var) {
        this.f52425a = mVar;
        this.f52426b = list;
        this.f52427c = d1Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f52425a.s(this.f52426b, this.f52427c, (a) obj);
    }
}
