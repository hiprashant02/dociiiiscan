package com.bytedance.sdk.openadsdk.component.QM;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pjf;
/* loaded from: classes.dex */
public abstract class zJ extends com.bytedance.sdk.openadsdk.core.QlQ.ISU {
    com.bytedance.sdk.openadsdk.core.widget.zJ AC;
    com.bytedance.sdk.openadsdk.core.QlQ.jC BOt;
    com.bytedance.sdk.openadsdk.core.QlQ.jC ISU;
    FtF KN;
    PAGLogoView LbE;
    FtF QM;
    com.bytedance.sdk.openadsdk.core.QlQ.jC QlQ;
    com.bytedance.sdk.openadsdk.core.QlQ.LbE Ry;
    final ISU jC;
    com.bytedance.sdk.openadsdk.core.QlQ.jC jOT;
    com.bytedance.sdk.openadsdk.core.QlQ.zJ tU;
    com.bytedance.sdk.openadsdk.core.QlQ.LbE zJ;

    public zJ(Context context) {
        super(context);
        this.jC = new ISU(context);
    }

    public abstract com.bytedance.sdk.openadsdk.core.QlQ.LbE getAdIconView();

    public PAGLogoView getAdLogo() {
        return this.LbE;
    }

    public abstract com.bytedance.sdk.openadsdk.core.QlQ.jC getAdTitleTextView();

    public com.bytedance.sdk.openadsdk.core.QlQ.LbE getBackImage() {
        return this.Ry;
    }

    public com.bytedance.sdk.openadsdk.core.QlQ.jC getClickButton() {
        return this.QlQ;
    }

    public com.bytedance.sdk.openadsdk.core.QlQ.jC getContent() {
        return this.jOT;
    }

    public com.bytedance.sdk.openadsdk.core.widget.zJ getDspAdChoice() {
        return this.AC;
    }

    public FtF getHostAppIcon() {
        return this.KN;
    }

    public com.bytedance.sdk.openadsdk.core.QlQ.jC getHostAppName() {
        return this.ISU;
    }

    public FtF getIconOnlyView() {
        return this.QM;
    }

    public com.bytedance.sdk.openadsdk.core.QlQ.LbE getImageView() {
        return this.zJ;
    }

    public com.bytedance.sdk.openadsdk.core.QlQ.QlQ getOverlayLayout() {
        return null;
    }

    public abstract pjf getScoreBar();

    public com.bytedance.sdk.openadsdk.core.QlQ.jC getTitle() {
        return this.BOt;
    }

    public View getTopDisLike() {
        ISU isu = this.jC;
        if (isu != null) {
            return isu.getTopDislike();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.QlQ.LbE getTopSkip() {
        ISU isu = this.jC;
        if (isu != null) {
            return isu.getTopSkip();
        }
        return null;
    }

    public abstract View getUserInfo();

    public com.bytedance.sdk.openadsdk.core.QlQ.zJ getVideoContainer() {
        return this.tU;
    }
}
