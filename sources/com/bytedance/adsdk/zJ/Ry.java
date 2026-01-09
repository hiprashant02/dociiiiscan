package com.bytedance.adsdk.zJ;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.tU.BOt;
import com.bytedance.adsdk.tU.KN;
import com.bytedance.adsdk.tU.LbE;
import com.bytedance.adsdk.ugeno.ISU.jC;
import com.bytedance.adsdk.ugeno.Ry;
import com.bytedance.adsdk.ugeno.tU.zJ;
import com.bytedance.adsdk.ugeno.zJ.tU;
import java.util.HashMap;
/* loaded from: classes.dex */
public class Ry extends zJ<KN> {
    private float JjF;
    protected ImageView.ScaleType LbE;
    private int OT;
    private boolean PH;
    @Deprecated
    private boolean RBl;
    protected String Ry;
    private boolean Sp;

    /* renamed from: ib  reason: collision with root package name */
    private String f10658ib;
    protected HashMap<String, Bitmap> tU;
    private float vIB;
    protected ImageView.ScaleType zJ;

    /* renamed from: com.bytedance.adsdk.zJ.Ry$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements LbE {
        AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.tU.LbE
        public Bitmap Ry(final BOt bOt) {
            final String str;
            if (bOt == null) {
                return null;
            }
            String BOt = bOt.BOt();
            String QM = bOt.QM();
            if (!TextUtils.isEmpty(BOt) && TextUtils.isEmpty(QM)) {
                str = tU.Ry(BOt, ((zJ) Ry.this).ISU);
            } else if (!TextUtils.isEmpty(QM) && TextUtils.isEmpty(BOt)) {
                str = tU.Ry(QM, ((zJ) Ry.this).ISU);
            } else if (!TextUtils.isEmpty(QM) && !TextUtils.isEmpty(BOt)) {
                str = tU.Ry(BOt, ((zJ) Ry.this).ISU) + tU.Ry(QM, ((zJ) Ry.this).ISU);
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Bitmap bitmap = Ry.this.tU.get(str);
            if (bitmap != null) {
                return bitmap;
            }
            com.bytedance.adsdk.ugeno.LbE.Ry().tU().Ry(((zJ) Ry.this).AC, str, new Ry.InterfaceC0178Ry() { // from class: com.bytedance.adsdk.zJ.Ry.1.1
                @Override // com.bytedance.adsdk.ugeno.Ry.InterfaceC0178Ry
                public void Ry(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, bOt.Ry(), bOt.tU(), false);
                        Ry.this.tU.put(str, createScaledBitmap);
                        jC.Ry(new Runnable() { // from class: com.bytedance.adsdk.zJ.Ry.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((KN) ((zJ) Ry.this).jC).Ry(bOt.jC(), createScaledBitmap);
                            }
                        });
                    }
                }
            });
            return Ry.this.tU.get(str);
        }
    }

    public Ry(Context context) {
        super(context);
        this.f10658ib = "images";
        this.vIB = 1.0f;
        this.zJ = ImageView.ScaleType.FIT_CENTER;
        this.LbE = ImageView.ScaleType.FIT_XY;
        this.tU = new HashMap<>();
    }

    private String ISU(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("local")) {
            return "";
        }
        if (str.contains("shake_phone")) {
            return "lottie_json/shake_phone.json";
        }
        if (!str.contains("swipe_right")) {
            return "";
        }
        return "lottie_json/swipe_right.json";
    }

    private ImageView.ScaleType QM(String str) {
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
            case 101393:
                if (str.equals("fit")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 4:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_CENTER;
            case 2:
                return ImageView.ScaleType.CENTER_CROP;
            case 3:
                return ImageView.ScaleType.FIT_XY;
            default:
                return scaleType;
        }
    }

    private ImageView.ScaleType jC(String str) {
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
            case 97441490:
                if (str.equals("fitXY")) {
                    c10 = 4;
                    break;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    c10 = 6;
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
                return ImageView.ScaleType.FIT_XY;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    /* renamed from: Ry */
    public KN LbE() {
        KN kn2 = new KN(this.QlQ);
        kn2.Ry(this);
        return kn2;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
        ((KN) this.jC).setProgress(this.JjF);
        if (this.vIB <= 0.0f) {
            this.vIB = 1.0f;
        }
        ((KN) this.jC).setSpeed(this.vIB);
        if (this.Ry.startsWith("local")) {
            ((KN) this.jC).setAnimation(ISU(this.Ry));
            ((KN) this.jC).setImageAssetsFolder(this.f10658ib);
        } else {
            ((KN) this.jC).setAnimationFromUrl(this.Ry);
        }
        ((KN) this.jC).setImageAssetDelegate(new AnonymousClass1());
        if (bi()) {
            ((KN) this.jC).setScaleType(this.LbE);
        } else {
            ((KN) this.jC).setScaleType(this.zJ);
        }
        if (bi()) {
            ((KN) this.jC).setRepeatCount(this.OT);
        } else {
            ((KN) this.jC).Ry(this.RBl);
        }
        zJ();
    }

    protected void zJ() {
        ((KN) this.jC).Ry();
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
            case -1001078227:
                if (str.equals("progress")) {
                    c10 = 2;
                    break;
                }
                break;
            case -878289888:
                if (str.equals("imagePath")) {
                    c10 = 3;
                    break;
                }
                break;
            case -291235277:
                if (str.equals("autoReverse")) {
                    c10 = 4;
                    break;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    c10 = 5;
                    break;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    c10 = 6;
                    break;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    c10 = 7;
                    break;
                }
                break;
            case 1438608771:
                if (str.equals("autoPlay")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    c10 = '\t';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.LbE = QM(str2);
                return;
            case 1:
                this.zJ = jC(str2);
                return;
            case 2:
                this.JjF = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 3:
                this.f10658ib = str2;
                return;
            case 4:
                this.PH = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, false);
                return;
            case 5:
                this.Ry = str2;
                return;
            case 6:
                if (bi()) {
                    this.OT = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0);
                    return;
                } else {
                    this.RBl = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, false);
                    return;
                }
            case 7:
                this.vIB = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 1.0f);
                return;
            case '\b':
                this.Sp = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, false);
                return;
            case '\t':
                this.Sp = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, true);
                return;
            default:
                return;
        }
    }
}
