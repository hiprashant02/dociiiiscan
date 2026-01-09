package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.util.List;
/* loaded from: classes.dex */
public class NpP {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class Ry implements ViewTreeObserver.OnGlobalLayoutListener {
        View Ry = null;
        final /* synthetic */ ViewGroup tU;

        Ry(ViewGroup viewGroup) {
            this.tU = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                tU tUVar = (tU) this.tU.getTag(520093765);
                if (this.Ry != null) {
                    Rect rect = new Rect();
                    this.Ry.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    this.tU.getGlobalVisibleRect(rect2);
                    if (rect.contains(rect2)) {
                        if (tUVar != null) {
                            tUVar.Ry(this.tU, false);
                        }
                        this.tU.setTag(520093763, Boolean.FALSE);
                        return;
                    }
                    if (tUVar != null) {
                        tUVar.Ry(this.tU, true);
                    }
                    this.tU.setTag(520093763, Boolean.TRUE);
                    return;
                }
                ViewGroup viewGroup = this.tU;
                NpP.tU(viewGroup, tUVar, (Integer) viewGroup.getTag(520093766));
            } catch (Exception e10) {
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.tU.getTag(520093765), "ViewUtils", e10);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface tU {
        void Ry();

        void Ry(View view, boolean z10);

        void Ry(boolean z10);

        void tU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(View view, tU tUVar, Integer num) {
        if (tUVar == null) {
            return;
        }
        if (num == null) {
            num = 0;
        }
        tUVar.Ry(view, Ry(view, num.intValue()));
    }

    public static void Ry(final ViewGroup viewGroup, boolean z10, int i10, tU tUVar, List<ViewGroup> list) {
        viewGroup.setTag(520093765, tUVar);
        viewGroup.setTag(520093766, Integer.valueOf(i10));
        if (viewGroup.getTag(520093764) == Boolean.TRUE) {
            return;
        }
        final Ry ry = new Ry(viewGroup);
        if (list != null && list.size() > 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                list.get(i11).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.NpP.1
                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewAdded(View view, View view2) {
                        Ry.this.Ry = view2;
                    }

                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewRemoved(View view, View view2) {
                        Ry.this.Ry = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(ry);
        if (z10) {
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.utils.NpP.2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    try {
                        ViewGroup viewGroup2 = viewGroup;
                        NpP.tU(viewGroup2, (tU) viewGroup.getTag(520093765), (Integer) viewGroup2.getTag(520093766));
                    } catch (Exception e10) {
                        ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e10);
                    }
                }
            });
        }
        viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.NpP.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z11) {
                try {
                    tU tUVar2 = (tU) viewGroup.getTag(520093765);
                    if (tUVar2 != null) {
                        tUVar2.Ry(z11);
                        ViewGroup viewGroup2 = viewGroup;
                        NpP.tU(viewGroup2, tUVar2, (Integer) viewGroup2.getTag(520093766));
                    }
                } catch (Exception e10) {
                    ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e10);
                }
            }
        });
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.NpP.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                tU tUVar2 = (tU) viewGroup.getTag(520093765);
                if (tUVar2 != null) {
                    tUVar2.Ry();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                tU tUVar2 = (tU) viewGroup.getTag(520093765);
                if (tUVar2 != null) {
                    tUVar2.tU();
                }
            }
        });
        viewGroup.setTag(520093764, Boolean.TRUE);
    }

    private static boolean Ry(View view, int i10) {
        return com.bytedance.sdk.openadsdk.core.gM.Ry(view, 20, i10);
    }
}
