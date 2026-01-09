package androidx.activity;

import android.view.View;
import kotlin.jvm.internal.r;
/* compiled from: ViewTreeOnBackPressedDispatcherOwner.kt */
/* loaded from: classes.dex */
public final class q {
    public static final void a(View view, p onBackPressedDispatcherOwner) {
        r.g(view, "<this>");
        r.g(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(R$id.view_tree_on_back_pressed_dispatcher_owner, onBackPressedDispatcherOwner);
    }
}
