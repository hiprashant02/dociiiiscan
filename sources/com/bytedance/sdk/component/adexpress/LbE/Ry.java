package com.bytedance.sdk.component.adexpress.LbE;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.bytedance.sdk.component.utils.AC;
/* loaded from: classes.dex */
public class Ry {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.renderscript.BaseObj] */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.renderscript.BaseObj, android.renderscript.ScriptIntrinsicBlur] */
    public static Bitmap Ry(Context context, Bitmap bitmap, int i10) {
        RenderScript renderScript;
        Allocation allocation;
        ?? r42;
        Allocation allocation2;
        com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ;
        try {
            int i11 = Build.VERSION.SDK_INT;
            if (com.bytedance.sdk.component.adexpress.LbE.tU() && i11 < 26) {
                try {
                    com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ2 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
                    if (zJ2 != null) {
                        zJ2.FtF();
                    }
                } catch (Throwable th2) {
                    AC.Ry("BlurUtils", "gaussianBlur destrot error: " + th2.getMessage());
                }
                return null;
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.2f), Math.round(bitmap.getHeight() * 0.2f), false);
            Bitmap createBitmap = Bitmap.createBitmap(createScaledBitmap);
            renderScript = RenderScript.create(context);
            if (renderScript == null) {
                try {
                    com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ3 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
                    if (zJ3 != null && zJ3.FtF() && renderScript != null) {
                        RenderScript.releaseAllContexts();
                    }
                } catch (Throwable th3) {
                    AC.Ry("BlurUtils", "gaussianBlur destrot error: " + th3.getMessage());
                }
                return null;
            }
            try {
                r42 = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
                try {
                    allocation = Allocation.createFromBitmap(renderScript, createScaledBitmap);
                    try {
                        allocation2 = Allocation.createFromBitmap(renderScript, createBitmap);
                        try {
                            r42.setRadius(i10);
                            r42.setInput(allocation);
                            r42.forEach(allocation2);
                            allocation2.copyTo(createBitmap);
                            try {
                                com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ4 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
                                if (zJ4 != null && zJ4.FtF()) {
                                    RenderScript.releaseAllContexts();
                                    if (allocation != null) {
                                        allocation.destroy();
                                    }
                                    allocation2.destroy();
                                    r42.destroy();
                                }
                            } catch (Throwable th4) {
                                AC.Ry("BlurUtils", "gaussianBlur destrot error: " + th4.getMessage());
                            }
                            return createBitmap;
                        } catch (Throwable th5) {
                            th = th5;
                            try {
                                AC.Ry("BlurUtils", "gaussianBlur error: " + th.getMessage());
                                try {
                                    zJ = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
                                    return zJ == null ? null : null;
                                } catch (Throwable th6) {
                                    AC.Ry("BlurUtils", "gaussianBlur destrot error: " + th6.getMessage());
                                    return null;
                                }
                            } catch (Throwable th7) {
                                try {
                                    com.bytedance.sdk.component.adexpress.Ry.Ry.zJ zJ5 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
                                    if (zJ5 != null && zJ5.FtF()) {
                                        if (renderScript != null) {
                                            RenderScript.releaseAllContexts();
                                        }
                                        if (allocation != null) {
                                            allocation.destroy();
                                        }
                                        if (allocation2 != null) {
                                            allocation2.destroy();
                                        }
                                        if (r42 != 0) {
                                            r42.destroy();
                                        }
                                    }
                                } catch (Throwable th8) {
                                    AC.Ry("BlurUtils", "gaussianBlur destrot error: " + th8.getMessage());
                                }
                                throw th7;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        allocation2 = null;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    allocation = null;
                    allocation2 = null;
                }
            } catch (Throwable th11) {
                th = th11;
                allocation = null;
                r42 = allocation;
                allocation2 = r42;
                AC.Ry("BlurUtils", "gaussianBlur error: " + th.getMessage());
                zJ = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ();
                if (zJ == null && zJ.FtF()) {
                    if (renderScript != null) {
                        RenderScript.releaseAllContexts();
                    }
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    if (allocation2 != null) {
                        allocation2.destroy();
                    }
                    if (r42 == 0) {
                        return null;
                    }
                    r42.destroy();
                    return null;
                }
            }
        } catch (Throwable th12) {
            th = th12;
            renderScript = null;
            allocation = null;
        }
    }
}
