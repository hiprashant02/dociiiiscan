package com.bytedance.adsdk.ugeno.QM.Ry;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxOrder;
import com.bytedance.adsdk.ugeno.ISU.LbE;
import com.bytedance.adsdk.ugeno.ISU.Ry;
import com.bytedance.adsdk.ugeno.ISU.jC;
import com.bytedance.adsdk.ugeno.QM.KN.tU;
import com.bytedance.adsdk.ugeno.Ry;
import com.bytedance.adsdk.ugeno.tU.zJ;
/* loaded from: classes.dex */
public class Ry extends tU {
    private int JjF;
    private String LbE;
    private int OT;
    private String PH;
    private String RBl;
    private Ry.C0172Ry Sp;

    /* renamed from: ib  reason: collision with root package name */
    private String f10613ib;
    private boolean vIB;
    private boolean xcC;

    public Ry(Context context) {
        super(context);
        this.f10613ib = "row";
    }

    private void zJ() {
        if (TextUtils.isEmpty(this.LbE)) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setCompoundDrawables(null, null, null, null);
        if (this.LbE.startsWith("local://")) {
            try {
                String replace = this.LbE.replace("local://", "");
                Context context = this.QlQ;
                tU(jC.Ry(context, LbE.Ry(context, replace)));
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        com.bytedance.adsdk.ugeno.LbE.Ry().tU().Ry(this.AC, this.LbE, new Ry.InterfaceC0178Ry() { // from class: com.bytedance.adsdk.ugeno.QM.Ry.Ry.1
            @Override // com.bytedance.adsdk.ugeno.Ry.InterfaceC0178Ry
            public void Ry(final Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                jC.Ry(new Runnable() { // from class: com.bytedance.adsdk.ugeno.QM.Ry.Ry.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Ry.this.tU(new BitmapDrawable(((zJ) Ry.this).QlQ.getResources(), bitmap));
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void MC() {
        super.MC();
        if (this.vIB) {
            ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setTextColor(this.JjF);
        }
        if (this.xcC) {
            if (this.bB) {
                Ry(this.Sp);
            } else {
                LbE(this.OT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void cm() {
        super.cm();
        if (this.vIB) {
            ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setTextColor(((tU) this).tU);
        }
        if (this.xcC) {
            if (this.bB) {
                Ry(this.np);
            } else {
                LbE(this.f10651wb);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.QM.KN.tU, com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
        zJ();
        ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.QM.KN.tU, com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        super.Ry(str, str2);
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -962590849:
                if (str.equals(BoxOrder.FIELD_DIRECTION)) {
                    c10 = 0;
                    break;
                }
                break;
            case -808924190:
                if (str.equals("highlightTextColor")) {
                    c10 = 1;
                    break;
                }
                break;
            case -104120541:
                if (str.equals("highlightedTextColor")) {
                    c10 = 2;
                    break;
                }
                break;
            case 100313435:
                if (str.equals("image")) {
                    c10 = 3;
                    break;
                }
                break;
            case 496106759:
                if (str.equals("highlightImage")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1126933377:
                if (str.equals("highlightBackgroundColor")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1132404089:
                if (str.equals("highlightBackgroundImage")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.f10613ib = str2;
                return;
            case 1:
            case 2:
                this.JjF = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
                this.vIB = true;
                return;
            case 3:
                this.LbE = str2;
                return;
            case 4:
                this.PH = str2;
                return;
            case 5:
                if (com.bytedance.adsdk.ugeno.ISU.Ry.zJ(str2)) {
                    this.bB = true;
                    this.Sp = com.bytedance.adsdk.ugeno.ISU.Ry.tU(str2);
                } else {
                    this.OT = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
                    this.bB = false;
                }
                this.xcC = true;
                return;
            case 6:
                this.RBl = str2;
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void tU(Drawable drawable) {
        char c10;
        if (drawable == null) {
            return;
        }
        String str = this.f10613ib;
        switch (str.hashCode()) {
            case -1781065991:
                if (str.equals("column_reverse")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case -1354837162:
                if (str.equals("column")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 113114:
                if (str.equals("row")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        if (c10 == 0) {
            ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else if (c10 == 1) {
            ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        } else if (c10 != 2) {
            ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            ((com.bytedance.adsdk.ugeno.QM.KN.Ry) this.jC).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        }
    }
}
