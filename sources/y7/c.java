package y7;

import com.cv.lufick.editor.docscannereditor.view.PolygonView;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PolygonView f55173a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f55174b;

    public /* synthetic */ c(PolygonView polygonView, Map map) {
        this.f55173a = polygonView;
        this.f55174b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PolygonView.a(this.f55173a, this.f55174b);
    }
}
