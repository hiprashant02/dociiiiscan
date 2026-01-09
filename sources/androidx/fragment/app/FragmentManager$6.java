package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import java.util.Map;
/* loaded from: classes.dex */
class FragmentManager$6 implements androidx.lifecycle.i {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f5355a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Lifecycle f5356b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ w f5357c;

    @Override // androidx.lifecycle.i
    public void onStateChanged(androidx.lifecycle.l lVar, Lifecycle.Event event) {
        Map map;
        Map map2;
        if (event == Lifecycle.Event.ON_START) {
            map2 = this.f5357c.f5593k;
            if (((Bundle) map2.get(this.f5355a)) != null) {
                throw null;
            }
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f5356b.d(this);
            map = this.f5357c.f5594l;
            map.remove(this.f5355a);
        }
    }
}
