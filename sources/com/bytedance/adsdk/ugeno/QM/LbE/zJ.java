package com.bytedance.adsdk.ugeno.QM.LbE;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.ISU.jC;
import com.bytedance.adsdk.ugeno.LbE;
import com.bytedance.adsdk.ugeno.Ry;
import k3.b;
import k3.c;
/* loaded from: classes.dex */
public class zJ extends com.bytedance.adsdk.ugeno.tU.zJ<Ry> {
    private int LbE;
    private float PH;
    protected String Ry;

    /* renamed from: ib  reason: collision with root package name */
    private float f10611ib;
    protected ImageView.ScaleType tU;
    protected boolean zJ;

    public zJ(Context context) {
        super(context);
        this.tU = ImageView.ScaleType.FIT_XY;
        this.LbE = -1;
        this.f10611ib = -1.0f;
        this.PH = -1.0f;
    }

    private void nvZ() {
        if (this.f10611ib > 0.0f) {
            LbE.Ry().tU().Ry(this.AC, this.Ry, new Ry.InterfaceC0178Ry() { // from class: com.bytedance.adsdk.ugeno.QM.LbE.zJ.1
                @Override // com.bytedance.adsdk.ugeno.Ry.InterfaceC0178Ry
                public void Ry(Bitmap bitmap) {
                    int i10;
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap Ry = jC.Ry(((com.bytedance.adsdk.ugeno.tU.zJ) zJ.this).QlQ, bitmap, (int) zJ.this.f10611ib);
                    if (Ry != null) {
                        jC.Ry(new Runnable() { // from class: com.bytedance.adsdk.ugeno.QM.LbE.zJ.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((Ry) ((com.bytedance.adsdk.ugeno.tU.zJ) zJ.this).jC).setImageBitmap(Ry);
                            }
                        });
                    }
                    zJ zJVar = zJ.this;
                    if (zJVar.zJ || zJVar.PH > 0.0f) {
                        Context context = ((com.bytedance.adsdk.ugeno.tU.zJ) zJ.this).QlQ;
                        if (zJ.this.PH > 0.0f) {
                            i10 = (int) zJ.this.PH;
                        } else {
                            i10 = 10;
                        }
                        Bitmap Ry2 = jC.Ry(context, bitmap, i10);
                        if (Ry2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(((com.bytedance.adsdk.ugeno.tU.zJ) zJ.this).QlQ.getResources(), Ry2);
                            jC.Ry(new Runnable() { // from class: com.bytedance.adsdk.ugeno.QM.LbE.zJ.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((Ry) ((com.bytedance.adsdk.ugeno.tU.zJ) zJ.this).jC).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.Ry tU = LbE.Ry().tU();
        com.bytedance.adsdk.ugeno.core.jC jCVar = this.AC;
        String str = this.Ry;
        T t10 = this.jC;
        tU.Ry(jCVar, str, (ImageView) t10, ((Ry) t10).getWidth(), ((Ry) this.jC).getHeight());
        if (this.zJ || this.PH > 0.0f) {
            LbE.Ry().tU().Ry(this.AC, this.Ry, new Ry.InterfaceC0178Ry() { // from class: com.bytedance.adsdk.ugeno.QM.LbE.zJ.2
                @Override // com.bytedance.adsdk.ugeno.Ry.InterfaceC0178Ry
                public void Ry(Bitmap bitmap) {
                    int i10;
                    if (bitmap != null) {
                        Context context = ((com.bytedance.adsdk.ugeno.tU.zJ) zJ.this).QlQ;
                        if (zJ.this.PH > 0.0f) {
                            i10 = (int) zJ.this.PH;
                        } else {
                            i10 = 10;
                        }
                        final Bitmap Ry = jC.Ry(context, bitmap, i10);
                        jC.Ry(new Runnable() { // from class: com.bytedance.adsdk.ugeno.QM.LbE.zJ.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (Ry != null) {
                                    ((Ry) ((com.bytedance.adsdk.ugeno.tU.zJ) zJ.this).jC).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.tU.zJ) zJ.this).QlQ.getResources(), Ry));
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    private ImageView.ScaleType ISU(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    c10 = 1;
                    break;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    c10 = 2;
                    break;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    c10 = 3;
                    break;
                }
                break;
            case 101393:
                if (str.equals("fit")) {
                    c10 = 4;
                    break;
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    c10 = 5;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c10 = 6;
                    break;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    c10 = 7;
                    break;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    c10 = '\t';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            case '\b':
                return ImageView.ScaleType.FIT_CENTER;
            case 5:
            case '\t':
                return ImageView.ScaleType.CENTER_CROP;
            case 6:
            case 7:
                return ImageView.ScaleType.FIT_XY;
            default:
                return scaleType;
        }
    }

    private void zJ() {
        if (TextUtils.isEmpty(this.Ry)) {
            return;
        }
        ((Ry) this.jC).setImageDrawable(null);
        if (this.Ry.startsWith("local://")) {
            try {
                ((Ry) this.jC).setImageResource(com.bytedance.adsdk.ugeno.ISU.LbE.Ry(this.QlQ, this.Ry.replace("local://", "")));
            } catch (Throwable unused) {
            }
        } else if (this.Ry.startsWith("@")) {
            try {
                ((Ry) this.jC).setImageResource(Integer.parseInt(this.Ry.substring(1)));
            } catch (Exception unused2) {
            }
        } else {
            nvZ();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    /* renamed from: Ry */
    public Ry LbE() {
        Ry ry = new Ry(this.QlQ);
        ry.Ry(this);
        return ry;
    }

    public void jC(String str) {
        this.Ry = str;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
        zJ();
        ((Ry) this.jC).setScaleType(this.tU);
        ((Ry) this.jC).setBorderColor(this.ZRY);
        ((Ry) this.jC).setCornerRadius(this.nvZ);
        ((Ry) this.jC).setBorderWidth(this.Un);
        int i10 = this.LbE;
        if (i10 != -1) {
            ((Ry) this.jC).setColorFilter(i10);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ, com.bytedance.adsdk.ugeno.zJ
    public void jC() {
        super.jC();
        Drawable drawable = ((Ry) this.jC).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !b.a(drawable)) {
            return;
        }
        c.a(drawable).stop();
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.Ry(str, str2);
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1878130163:
                if (str.equals("scaleMode")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1877911644:
                if (str.equals("scaleType")) {
                    c10 = 1;
                    break;
                }
                break;
            case -878696350:
                if (str.equals("imageBlur")) {
                    c10 = 2;
                    break;
                }
                break;
            case -372324943:
                if (str.equals("isBgGaussianBlur")) {
                    c10 = 3;
                    break;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1327599912:
                if (str.equals("tintColor")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1675225991:
                if (str.equals("imageBgBlur")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
                this.tU = ISU(str2);
                return;
            case 2:
                this.f10611ib = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, -1.0f);
                return;
            case 3:
                this.zJ = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, false);
                return;
            case 4:
                this.Ry = str2;
                return;
            case 5:
                this.LbE = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
                return;
            case 6:
                this.PH = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, -1.0f);
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ, com.bytedance.adsdk.ugeno.zJ
    public void ISU() {
        super.ISU();
        ((Ry) this.jC).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.QM.LbE.zJ.3
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((Ry) ((com.bytedance.adsdk.ugeno.tU.zJ) zJ.this).jC).getDrawable();
                if (Build.VERSION.SDK_INT >= 28 && b.a(drawable)) {
                    c.a(drawable).start();
                }
            }
        });
    }
}
