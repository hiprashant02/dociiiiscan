package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.LbE, com.bytedance.sdk.component.adexpress.theme.Ry {
    private String bgColor;
    private Map<Integer, String> bgMaterialCenterCalcColor;
    private QlQ dynamicBaseWidget;
    private int logoUnionHeight;
    private Context mContext;
    private com.bytedance.sdk.component.adexpress.dynamic.KN.Ry mDynamicClickListener;
    boolean mIsMute;
    private ThemeStatusBroadcastReceiver mReceiver;
    private com.bytedance.sdk.component.adexpress.tU.jOT mRenderListener;
    private com.bytedance.sdk.component.adexpress.tU.yN mRenderRequest;
    private ViewGroup mTimeOut;
    private com.bytedance.sdk.component.adexpress.dynamic.tU muteListener;
    protected final com.bytedance.sdk.component.adexpress.tU.fzd renderResult;
    private int scoreCountWithIcon;
    private List<com.bytedance.sdk.component.adexpress.dynamic.zJ> timeOutListener;
    private int timedown;
    private com.bytedance.sdk.component.adexpress.dynamic.QlQ videoListener;
    public View videoView;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z10, com.bytedance.sdk.component.adexpress.tU.yN yNVar, com.bytedance.sdk.component.adexpress.dynamic.KN.Ry ry) {
        super(context);
        this.mTimeOut = null;
        this.timedown = 0;
        this.timeOutListener = new ArrayList();
        this.logoUnionHeight = 0;
        this.scoreCountWithIcon = 0;
        this.mContext = context;
        com.bytedance.sdk.component.adexpress.tU.fzd fzdVar = new com.bytedance.sdk.component.adexpress.tU.fzd();
        this.renderResult = fzdVar;
        fzdVar.Ry(2);
        this.mDynamicClickListener = ry;
        ry.Ry(this);
        this.mReceiver = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.Ry(this);
        this.mIsMute = z10;
        this.mRenderRequest = yNVar;
    }

    private void checkCanOpenLandingPage(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        com.bytedance.sdk.component.adexpress.dynamic.LbE.KN QlQ;
        com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ BOt = jCVar.BOt();
        if (BOt == null || (QlQ = BOt.QlQ()) == null) {
            return;
        }
        this.renderResult.tU(QlQ.Dct());
    }

    private boolean checkSizeValid() {
        QlQ qlQ = this.dynamicBaseWidget;
        if (qlQ.QlQ > 0.0f && qlQ.KN > 0.0f) {
            return true;
        }
        return false;
    }

    private void setClipChildren(ViewGroup viewGroup, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        ViewGroup viewGroup2;
        if (viewGroup != null && (viewGroup2 = (ViewGroup) viewGroup.getParent()) != null && jCVar.qv()) {
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            if (viewGroup3 != null) {
                viewGroup3.setClipChildren(false);
                viewGroup3.setClipToPadding(false);
            }
        }
    }

    public void beginHideFromVisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 4);
    }

    public void beginShowFromInvisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 0);
    }

    public void callBackRenderFail(int i10, String str) {
        this.renderResult.Ry(false);
        this.renderResult.tU(i10);
        this.renderResult.Ry(str);
        this.mRenderListener.Ry(this.renderResult);
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.bgMaterialCenterCalcColor;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.KN.Ry getDynamicClickListener() {
        return this.mDynamicClickListener;
    }

    public int getLogoUnionHeight() {
        return this.logoUnionHeight;
    }

    public com.bytedance.sdk.component.adexpress.tU.jOT getRenderListener() {
        return this.mRenderListener;
    }

    public com.bytedance.sdk.component.adexpress.tU.yN getRenderRequest() {
        return this.mRenderRequest;
    }

    public int getScoreCountWithIcon() {
        return this.scoreCountWithIcon;
    }

    public ViewGroup getTimeOut() {
        return this.mTimeOut;
    }

    public List<com.bytedance.sdk.component.adexpress.dynamic.zJ> getTimeOutListener() {
        return this.timeOutListener;
    }

    public int getTimedown() {
        return this.timedown;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.Ry
    public void onThemeChanged(int i10) {
        QlQ qlQ = this.dynamicBaseWidget;
        if (qlQ == null) {
            return;
        }
        qlQ.Ry(i10);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void onvideoComplate() {
        try {
            this.videoListener.Ry();
        } catch (Exception unused) {
        }
    }

    public void render(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar, int i10) {
        this.dynamicBaseWidget = renderDynamicView(jCVar, this, i10);
        this.renderResult.Ry(true);
        this.renderResult.Ry(this.dynamicBaseWidget.QlQ);
        this.renderResult.tU(this.dynamicBaseWidget.KN);
        this.renderResult.Ry(this.videoView);
        this.mRenderListener.Ry(this.renderResult);
    }

    public QlQ renderDynamicView(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar, ViewGroup viewGroup, int i10) {
        int i11;
        if (jCVar == null) {
            return null;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> jOT = jCVar.jOT();
        QlQ Ry = com.bytedance.sdk.component.adexpress.dynamic.Ry.tU.Ry(this.mContext, this, jCVar);
        if (Ry instanceof gM) {
            if (i10 == 3) {
                i11 = 128;
            } else {
                i11 = 118;
            }
            callBackRenderFail(i11, "unknow widget");
            return null;
        }
        checkCanOpenLandingPage(jCVar);
        Ry.zJ();
        if (viewGroup != null) {
            viewGroup.addView(Ry);
            setClipChildren(viewGroup, jCVar);
        }
        if (jOT == null || jOT.size() <= 0) {
            return null;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar2 : jOT) {
            renderDynamicView(jCVar2, Ry, i10);
        }
        return Ry;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.bgMaterialCenterCalcColor = map;
    }

    public void setDislikeView(View view) {
        this.mDynamicClickListener.tU(view);
    }

    public void setLogoUnionHeight(int i10) {
        this.logoUnionHeight = i10;
    }

    public void setMuteListener(com.bytedance.sdk.component.adexpress.dynamic.tU tUVar) {
        this.muteListener = tUVar;
    }

    public void setRenderListener(com.bytedance.sdk.component.adexpress.tU.jOT jot) {
        this.mRenderListener = jot;
        this.mDynamicClickListener.Ry(jot);
    }

    public void setScoreCountWithIcon(int i10) {
        this.scoreCountWithIcon = i10;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void setSoundMute(boolean z10) {
        com.bytedance.sdk.component.adexpress.dynamic.tU tUVar = this.muteListener;
        if (tUVar != null) {
            tUVar.setSoundMute(z10);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void setTime(CharSequence charSequence, int i10, int i11, boolean z10) {
        for (int i12 = 0; i12 < this.timeOutListener.size(); i12++) {
            if (this.timeOutListener.get(i12) != null) {
                com.bytedance.sdk.component.adexpress.dynamic.zJ zJVar = this.timeOutListener.get(i12);
                boolean z11 = true;
                if (i10 != 1) {
                    z11 = false;
                }
                zJVar.Ry(charSequence, z11, i11, z10);
            }
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.mTimeOut = viewGroup;
    }

    public void setTimeOutListener(com.bytedance.sdk.component.adexpress.dynamic.zJ zJVar) {
        this.timeOutListener.add(zJVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void setTimeUpdate(int i10) {
        this.videoListener.setTimeUpdate(i10);
    }

    public void setTimedown(int i10) {
        this.timedown = i10;
    }

    public void setVideoListener(com.bytedance.sdk.component.adexpress.dynamic.QlQ qlQ) {
        this.videoListener = qlQ;
    }

    public void updateRenderInfoForVideo(double d10, double d11, double d12, double d13, float f10) {
        this.renderResult.zJ(d10);
        this.renderResult.LbE(d11);
        this.renderResult.QlQ(d12);
        this.renderResult.KN(d13);
        this.renderResult.Ry(f10);
        this.renderResult.tU(f10);
        this.renderResult.zJ(f10);
        this.renderResult.LbE(f10);
    }

    public void beginShowFromInvisible(QlQ qlQ, int i10) {
        if (qlQ == null) {
            return;
        }
        if (qlQ.getBeginInvisibleAndShow()) {
            qlQ.setVisibility(i10);
            View view = qlQ.f10720kj;
            if (view != null) {
                view.setVisibility(i10);
            }
        }
        int childCount = qlQ.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            if (qlQ.getChildAt(i11) instanceof QlQ) {
                beginShowFromInvisible((QlQ) qlQ.getChildAt(i11), i10);
            }
        }
    }
}
