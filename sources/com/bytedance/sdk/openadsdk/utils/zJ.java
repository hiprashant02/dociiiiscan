package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes.dex */
public class zJ {

    /* loaded from: classes.dex */
    private static class Ry implements View.OnLayoutChangeListener {
        private final Drawable Ry;
        private int tU;
        private int zJ;

        public Ry(Drawable drawable) {
            this.Ry = drawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18 = i12 - i10;
            int i19 = i13 - i11;
            if (i18 == this.tU && i19 == this.zJ) {
                return;
            }
            this.tU = i18;
            this.zJ = i19;
            this.Ry.setBounds(0, 0, i18, i19);
        }
    }

    public static void Ry(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (viewGroup == null || vvVar == null || TextUtils.isEmpty(vvVar.mUB())) {
            return;
        }
        try {
            int i10 = fzd.mG;
            if (viewGroup.getTag(i10) != null) {
                return;
            }
            viewGroup.setTag(i10, Integer.valueOf(i10));
            Drawable Ry2 = Ry(viewGroup.getResources(), vvVar);
            if (Ry2 == null) {
                return;
            }
            viewGroup.setForeground(Ry2);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("add overlay fail", th2.getMessage());
        }
    }

    public static void Ry(Activity activity, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (activity == null || vvVar == null || TextUtils.isEmpty(vvVar.mUB())) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i10 = fzd.mG;
            if (decorView.getTag(i10) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(i10, Integer.valueOf(i10));
            Drawable Ry2 = Ry(activity.getResources(), vvVar);
            if (Ry2 == null) {
                return;
            }
            activity.getWindow().getDecorView().setForeground(Ry2);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("add overlay fail", th2.getMessage());
        }
    }

    private static Drawable Ry(Resources resources, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        try {
            String mUB = vvVar.mUB();
            if (TextUtils.isEmpty(mUB)) {
                return null;
            }
            byte[] decode = Base64.decode(mUB, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(decode, 0, decode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }
}
