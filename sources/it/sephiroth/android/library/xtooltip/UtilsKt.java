package it.sephiroth.android.library.xtooltip;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import jk.l;
import kotlin.jvm.internal.r;
import xj.e0;
/* compiled from: Utils.kt */
/* loaded from: classes5.dex */
public final class UtilsKt {
    public static final View addOnAttachStateChangeListener(View receiver$0, l<? super AttachStateChangeListener, e0> func) {
        r.h(receiver$0, "receiver$0");
        r.h(func, "func");
        AttachStateChangeListener attachStateChangeListener = new AttachStateChangeListener();
        func.invoke(attachStateChangeListener);
        receiver$0.addOnAttachStateChangeListener(attachStateChangeListener);
        return receiver$0;
    }

    public static final boolean rectContainsWithTolerance(Rect receiver$0, Rect childRect, int i10) {
        r.h(receiver$0, "receiver$0");
        r.h(childRect, "childRect");
        return receiver$0.contains(childRect.left + i10, childRect.top + i10, childRect.right - i10, childRect.bottom - i10);
    }

    public static final ViewPropertyAnimator setListener(ViewPropertyAnimator receiver$0, l<? super ViewPropertyAnimatorListener, e0> func) {
        r.h(receiver$0, "receiver$0");
        r.h(func, "func");
        ViewPropertyAnimatorListener viewPropertyAnimatorListener = new ViewPropertyAnimatorListener();
        func.invoke(viewPropertyAnimatorListener);
        receiver$0.setListener(viewPropertyAnimatorListener);
        return receiver$0;
    }

    public static final Animation setListener(Animation receiver$0, l<? super AnimationListener, e0> func) {
        r.h(receiver$0, "receiver$0");
        r.h(func, "func");
        AnimationListener animationListener = new AnimationListener();
        func.invoke(animationListener);
        receiver$0.setAnimationListener(animationListener);
        return receiver$0;
    }
}
