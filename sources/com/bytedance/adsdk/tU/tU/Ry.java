package com.bytedance.adsdk.tU.tU;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.tU.zJ;
import com.bytedance.adsdk.tU.zJ.ISU;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class Ry {
    private final AssetManager LbE;
    private zJ QlQ;
    private final ISU<String> Ry = new ISU<>();
    private final Map<ISU<String>, Typeface> tU = new HashMap();
    private final Map<String, Typeface> zJ = new HashMap();
    private String KN = ".ttf";

    public Ry(Drawable.Callback callback, zJ zJVar) {
        this.QlQ = zJVar;
        if (!(callback instanceof View)) {
            this.LbE = null;
        } else {
            this.LbE = ((View) callback).getContext().getAssets();
        }
    }

    private Typeface tU(com.bytedance.adsdk.tU.zJ.zJ zJVar) {
        Typeface typeface;
        String Ry = zJVar.Ry();
        Typeface typeface2 = this.zJ.get(Ry);
        if (typeface2 != null) {
            return typeface2;
        }
        String zJ = zJVar.zJ();
        String tU = zJVar.tU();
        zJ zJVar2 = this.QlQ;
        if (zJVar2 != null) {
            typeface = zJVar2.Ry(Ry, zJ, tU);
            if (typeface == null) {
                typeface = this.QlQ.Ry(Ry);
            }
        } else {
            typeface = null;
        }
        zJ zJVar3 = this.QlQ;
        if (zJVar3 != null && typeface == null) {
            String tU2 = zJVar3.tU(Ry, zJ, tU);
            if (tU2 == null) {
                tU2 = this.QlQ.tU(Ry);
            }
            if (tU2 != null) {
                try {
                    typeface = Typeface.createFromAsset(this.LbE, tU2);
                } catch (Throwable unused) {
                    typeface = Typeface.DEFAULT;
                }
            }
        }
        if (zJVar.LbE() != null) {
            return zJVar.LbE();
        }
        if (typeface == null) {
            try {
                typeface = Typeface.createFromAsset(this.LbE, "fonts/" + Ry + this.KN);
            } catch (Throwable unused2) {
                typeface = Typeface.DEFAULT;
            }
        }
        this.zJ.put(Ry, typeface);
        return typeface;
    }

    public void Ry(zJ zJVar) {
        this.QlQ = zJVar;
    }

    public void Ry(String str) {
        this.KN = str;
    }

    public Typeface Ry(com.bytedance.adsdk.tU.zJ.zJ zJVar) {
        this.Ry.Ry(zJVar.Ry(), zJVar.zJ());
        Typeface typeface = this.tU.get(this.Ry);
        if (typeface != null) {
            return typeface;
        }
        Typeface Ry = Ry(tU(zJVar), zJVar.zJ());
        this.tU.put(this.Ry, Ry);
        return Ry;
    }

    private Typeface Ry(Typeface typeface, String str) {
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        int i10 = (contains && contains2) ? 3 : contains ? 2 : contains2 ? 1 : 0;
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }
}
