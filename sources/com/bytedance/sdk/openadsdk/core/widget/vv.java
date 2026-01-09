package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class vv {
    private c4.b ISU;
    private boolean KN = false;
    private com.bytedance.sdk.openadsdk.core.yN.tU.Ry LbE;
    private tU QlQ;
    private View Ry;
    private ViewGroup jC;
    private TextView tU;
    private Context zJ;

    /* loaded from: classes.dex */
    public enum Ry {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    /* loaded from: classes.dex */
    public interface tU {
        boolean BOt();

        void jOT();
    }

    private void LbE() {
        View view = this.Ry;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ() {
        if (this.zJ == null) {
            return;
        }
        LbE();
    }

    private void tU() {
        this.ISU = null;
    }

    public void Ry(Context context, ViewGroup viewGroup) {
        if (context == null || !(viewGroup instanceof ViewGroup)) {
            return;
        }
        this.jC = viewGroup;
        this.zJ = com.bytedance.sdk.openadsdk.core.FtF.Ry().getApplicationContext();
    }

    private void Ry(Context context, View view, boolean z10) {
        ViewGroup.LayoutParams Ry2;
        if (context == null || view == null || this.Ry != null || (Ry2 = Ry(this.jC)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.yN.kj kjVar = new com.bytedance.sdk.openadsdk.yN.kj(context);
        this.Ry = kjVar;
        kjVar.setLayoutParams(Ry2);
        this.jC.addView(this.Ry);
        this.tU = (TextView) this.Ry.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.LqB);
        View findViewById = this.Ry.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.qOv);
        if (z10) {
            findViewById.setClickable(true);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.vv.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    vv.this.zJ();
                    if (vv.this.LbE != null) {
                        vv.this.LbE.Ry(Ry.START_VIDEO, (String) null);
                    }
                }
            });
            return;
        }
        findViewById.setOnClickListener(null);
        findViewById.setClickable(false);
    }

    private ViewGroup.LayoutParams Ry(ViewGroup viewGroup) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return null;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.yN.tU.Ry ry, tU tUVar) {
        this.QlQ = tUVar;
        this.LbE = ry;
    }

    public boolean Ry(int i10, c4.b bVar, boolean z10) {
        Context context = this.zJ;
        if (context == null || bVar == null) {
            return true;
        }
        Ry(context, this.jC, z10);
        this.ISU = bVar;
        if (i10 == 1 || i10 == 2) {
            return Ry(i10);
        }
        return true;
    }

    private boolean Ry(int i10) {
        tU tUVar;
        if (Ry() || this.KN) {
            return true;
        }
        if (this.LbE != null && (tUVar = this.QlQ) != null) {
            if (tUVar.BOt()) {
                this.LbE.QlQ(null, null);
            }
            this.LbE.Ry(Ry.PAUSE_VIDEO, (String) null);
        }
        Ry(this.ISU, true);
        return false;
    }

    public void Ry(boolean z10) {
        if (z10) {
            tU();
        }
        LbE();
    }

    public boolean Ry() {
        View view = this.Ry;
        return view != null && view.getVisibility() == 0;
    }

    private void Ry(c4.b bVar, boolean z10) {
        View view;
        String str;
        View view2;
        if (bVar == null || (view = this.Ry) == null || this.zJ == null || view.getVisibility() == 0) {
            return;
        }
        tU tUVar = this.QlQ;
        if (tUVar != null) {
            tUVar.jOT();
        }
        double ceil = Math.ceil((bVar.p() * 1.0d) / 1048576.0d);
        if (z10) {
            str = String.format(com.bytedance.sdk.component.utils.vv.Ry(this.zJ, "tt_video_without_wifi_tips"), Float.valueOf(Double.valueOf(ceil).floatValue()));
        } else {
            str = com.bytedance.sdk.component.utils.vv.Ry(this.zJ, "tt_video_without_wifi_tips") + com.bytedance.sdk.component.utils.vv.Ry(this.zJ, "tt_video_bytesize");
        }
        uV.Ry(this.Ry, 0);
        uV.Ry(this.tU, str);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (!uV.LbE(this.Ry) || (view2 = this.Ry) == null) {
            return;
        }
        view2.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
    }
}
