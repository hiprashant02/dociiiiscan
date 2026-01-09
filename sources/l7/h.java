package l7;

import android.animation.Animator;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
/* compiled from: SetHardwareAnimatedViews.java */
/* loaded from: classes2.dex */
public class h implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<View, Integer> f48365a;

    public h(View view, View... viewArr) {
        HashMap<View, Integer> hashMap = new HashMap<>();
        this.f48365a = hashMap;
        hashMap.put(view, Integer.valueOf(view.getLayerType()));
        for (View view2 : viewArr) {
            this.f48365a.put(view2, Integer.valueOf(view2.getLayerType()));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        for (Map.Entry<View, Integer> entry : this.f48365a.entrySet()) {
            entry.getKey().setLayerType(entry.getValue().intValue(), null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        for (Map.Entry<View, Integer> entry : this.f48365a.entrySet()) {
            View key = entry.getKey();
            entry.setValue(Integer.valueOf(key.getLayerType()));
            key.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
