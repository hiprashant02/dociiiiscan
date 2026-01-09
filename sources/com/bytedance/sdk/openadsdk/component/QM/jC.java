package com.bytedance.sdk.openadsdk.component.QM;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class jC {
    private static boolean Ry;
    private static Drawable tU;
    private TextView LbE;
    private FtF zJ;

    public static Drawable zJ() {
        return tU;
    }

    public void Ry(zJ zJVar, vv vvVar, float f10, float f11, boolean z10) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (zJVar != null) {
            this.zJ = zJVar.getHostAppIcon();
            this.LbE = zJVar.getHostAppName();
            View userInfo = zJVar.getUserInfo();
            if (zJVar instanceof LbE) {
                FtF ftF = this.zJ;
                if (ftF != null && (layoutParams2 = ftF.getLayoutParams()) != null) {
                    if (vvVar.il() == 1) {
                        int zJ = uV.zJ(this.zJ.getContext(), 40.0f);
                        layoutParams2.width = zJ;
                        layoutParams2.height = zJ;
                    } else {
                        int zJ2 = uV.zJ(this.zJ.getContext(), 30.0f);
                        layoutParams2.width = zJ2;
                        layoutParams2.height = zJ2;
                    }
                    this.zJ.setLayoutParams(layoutParams2);
                }
                if (this.LbE != null) {
                    if (vvVar.il() == 1) {
                        this.LbE.setTextSize(30.0f);
                    } else {
                        this.LbE.setTextSize(24.0f);
                    }
                }
                if (userInfo != null && (layoutParams = userInfo.getLayoutParams()) != null) {
                    if (vvVar.il() == 1) {
                        layoutParams.height = uV.zJ(userInfo.getContext(), 107.0f);
                    } else {
                        layoutParams.height = uV.zJ(userInfo.getContext(), 60.0f);
                    }
                    userInfo.setLayoutParams(layoutParams);
                }
            }
            if (userInfo != null) {
                userInfo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.QM.jC.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
        }
    }

    public void tU() {
        if (!Ry) {
            try {
                int ISU = QM.tU().ISU();
                if (ISU != 0) {
                    tU = com.bytedance.sdk.openadsdk.core.FtF.Ry().getResources().getDrawable(ISU);
                }
                Ry = true;
            } catch (Throwable unused) {
                Ry = true;
            }
        }
    }

    public void Ry() {
        String KN = QM.tU().KN();
        if (TextUtils.isEmpty(KN)) {
            this.LbE.setVisibility(8);
        } else {
            this.LbE.setText(KN);
        }
        tU();
        try {
            Drawable drawable = tU;
            if (drawable == null) {
                this.zJ.setVisibility(8);
                return;
            }
            this.zJ.setImageDrawable(drawable);
            if (this.LbE.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.zJ.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.zJ.setLayoutParams(marginLayoutParams);
            }
        } catch (Throwable unused) {
            this.zJ.setVisibility(8);
        }
    }
}
