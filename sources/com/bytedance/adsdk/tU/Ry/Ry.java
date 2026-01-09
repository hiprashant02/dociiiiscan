package com.bytedance.adsdk.tU.Ry;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.bytedance.adsdk.tU.KN.QlQ;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class Ry extends Paint {
    public Ry() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i10) {
        if (Build.VERSION.SDK_INT < 29) {
            setColor((QlQ.Ry(i10, 0, (int) LoaderCallbackInterface.INIT_FAILED) << 24) | (getColor() & 16777215));
            return;
        }
        super.setAlpha(QlQ.Ry(i10, 0, (int) LoaderCallbackInterface.INIT_FAILED));
    }

    public Ry(int i10) {
        super(i10);
    }

    public Ry(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public Ry(int i10, PorterDuff.Mode mode) {
        super(i10);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
