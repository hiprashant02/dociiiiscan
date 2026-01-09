package d0;

import androidx.camera.core.impl.SessionConfig;
import java.util.Comparator;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f41266a;

    public /* synthetic */ e(f fVar) {
        this.f41266a = fVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int c10;
        c10 = this.f41266a.c((SessionConfig.f) obj, (SessionConfig.f) obj2);
        return c10;
    }
}
