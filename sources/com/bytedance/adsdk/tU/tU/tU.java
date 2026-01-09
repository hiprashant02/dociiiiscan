package com.bytedance.adsdk.tU.tU;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.tU.BOt;
import com.bytedance.adsdk.tU.KN.KN;
import com.bytedance.adsdk.tU.LbE;
import java.io.IOException;
import java.util.Map;
/* loaded from: classes.dex */
public class tU {
    private static final Object Ry = new Object();
    private LbE LbE;
    private final Map<String, BOt> QlQ;
    private final Context tU;
    private final String zJ;

    public tU(Drawable.Callback callback, String str, LbE lbE, Map<String, BOt> map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.zJ = str + '/';
        } else {
            this.zJ = str;
        }
        this.QlQ = map;
        Ry(lbE);
        if (!(callback instanceof View)) {
            this.tU = null;
        } else {
            this.tU = ((View) callback).getContext().getApplicationContext();
        }
    }

    private Bitmap tU(String str, Bitmap bitmap) {
        synchronized (Ry) {
        }
        return bitmap;
    }

    public void Ry(LbE lbE) {
        this.LbE = lbE;
    }

    public Bitmap Ry(String str, Bitmap bitmap) {
        if (bitmap == null) {
            BOt bOt = this.QlQ.get(str);
            Bitmap jOT = bOt.jOT();
            bOt.Ry(null);
            return jOT;
        }
        return this.QlQ.get(str).jOT();
    }

    public Bitmap Ry(String str) {
        BOt bOt = this.QlQ.get(str);
        if (bOt == null) {
            return null;
        }
        Bitmap jOT = bOt.jOT();
        if (jOT != null) {
            return jOT;
        }
        LbE lbE = this.LbE;
        if (lbE != null) {
            return lbE.Ry(bOt);
        }
        Context context = this.tU;
        if (context == null) {
            return null;
        }
        String QM = bOt.QM();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (QM.startsWith("data:") && QM.indexOf("base64,") > 0) {
            try {
                byte[] decode = Base64.decode(QM.substring(QM.indexOf(44) + 1), 0);
                return tU(str, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        try {
            if (!TextUtils.isEmpty(this.zJ)) {
                AssetManager assets = context.getAssets();
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(assets.open(this.zJ + QM), null, options);
                    if (decodeStream == null) {
                        return null;
                    }
                    return tU(str, KN.Ry(decodeStream, bOt.Ry(), bOt.tU()));
                } catch (IllegalArgumentException unused2) {
                    return null;
                }
            }
            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
        } catch (IOException unused3) {
            return null;
        }
    }

    public boolean Ry(Context context) {
        return (context == null && this.tU == null) || this.tU.equals(context);
    }
}
