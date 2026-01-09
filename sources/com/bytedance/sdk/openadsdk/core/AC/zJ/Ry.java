package com.bytedance.sdk.openadsdk.core.AC.zJ;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class Ry {
    public static final Set<String> Ry = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.AC.zJ.Ry.1
        {
            add("image/jpeg");
            add("image/png");
            add("image/bmp");
            add("image/gif");
            add("image/jpg");
        }
    };
    public static Set<String> tU = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.AC.zJ.Ry.2
        {
            add("application/x-javascript");
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.core.AC.zJ.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0230Ry {
        NONE,
        IMAGE,
        JAVASCRIPT
    }

    /* loaded from: classes.dex */
    public enum tU {
        HTML_RESOURCE,
        STATIC_RESOURCE,
        IFRAME_RESOURCE
    }

    public static Point Ry(Context context, int i10, int i11, tU tUVar) {
        if (context == null) {
            context = FtF.Ry();
        }
        Point point = new Point(i10, i11);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int zJ = uV.zJ(context, i10);
        int zJ2 = uV.zJ(context, i11);
        if (zJ <= width && zJ2 <= height) {
            return point;
        }
        Point point2 = new Point();
        if (tU.HTML_RESOURCE == tUVar) {
            point2.x = Math.min(width, zJ);
            point2.y = Math.min(height, zJ2);
        } else {
            float f10 = zJ;
            float f11 = f10 / width;
            float f12 = zJ2;
            float f13 = f12 / height;
            if (f11 >= f13) {
                point2.x = width;
                point2.y = (int) (f12 / f11);
            } else {
                point2.x = (int) (f10 / f13);
                point2.y = height;
            }
        }
        int i12 = point2.x;
        if (i12 >= 0 && point2.y >= 0) {
            point2.x = uV.LbE(context, i12);
            point2.y = uV.LbE(context, point2.y);
            return point2;
        }
        return point;
    }
}
