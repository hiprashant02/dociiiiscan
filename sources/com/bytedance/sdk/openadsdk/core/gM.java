package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class gM {
    private static int LbE(View view, int i10) {
        if (i10 == 3) {
            return uV.LbE(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    private static boolean Ry(View view, int i10) {
        float Ry = Ry(view);
        return Ry > 0.0f && Ry >= ((float) i10) / 100.0f;
    }

    private static boolean tU(View view) {
        return view != null && view.isShown();
    }

    private static int zJ(View view, int i10) {
        if (i10 == 3) {
            return (int) (uV.zJ(view.getContext().getApplicationContext()) * 0.7d);
        }
        return 20;
    }

    public static float Ry(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    Rect rect = new Rect();
                    if (view.getGlobalVisibleRect(rect)) {
                        long height = rect.height() * rect.width();
                        long height2 = view.getHeight() * view.getWidth();
                        if (height2 <= 0) {
                            return -1.0f;
                        }
                        return ((float) height) / ((float) height2);
                    }
                    return -1.0f;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    private static boolean tU(View view, int i10) {
        return view.getWidth() >= zJ(view, i10) && view.getHeight() >= LbE(view, i10);
    }

    private static int tU(View view, int i10, int i11) {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (tU(view)) {
            if (tU(view, i11)) {
                return !Ry(view, i10) ? 3 : 0;
            }
            return 6;
        }
        return 1;
    }

    public static boolean Ry(View view, int i10, int i11) {
        if (i11 == 1) {
            while (view != null) {
                try {
                    if (view.getVisibility() == 0) {
                        if ((view instanceof com.bytedance.sdk.openadsdk.core.jC.vv) || (view instanceof com.bytedance.sdk.openadsdk.core.zJ.zJ)) {
                            break;
                        }
                        view = (View) view.getParent();
                    } else {
                        return false;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return tU(view, i10, i11) == 0;
    }
}
