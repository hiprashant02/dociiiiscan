package y7;

import com.cv.lufick.editor.docscannereditor.view.CameraPolygonView;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraPolygonView f55171a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f55172b;

    public /* synthetic */ b(CameraPolygonView cameraPolygonView, Map map) {
        this.f55171a = cameraPolygonView;
        this.f55172b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraPolygonView.a(this.f55171a, this.f55172b);
    }
}
