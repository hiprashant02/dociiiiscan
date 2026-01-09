package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.tU.Ry;
import com.bytedance.sdk.openadsdk.core.yN.tU.KN;
import com.bytedance.sdk.openadsdk.utils.zJ;
/* loaded from: classes.dex */
public class PAGVideoMediaView extends PAGMediaView implements Ry.InterfaceC0248Ry {
    private vv LbE;
    private KN tU;
    private final com.bytedance.sdk.openadsdk.Ry.tU.Ry zJ;

    public PAGVideoMediaView(Context context, View view, com.bytedance.sdk.openadsdk.Ry.tU.Ry ry) {
        super(context);
        Ry(view);
        this.zJ = ry;
    }

    private void Ry(View view) {
        if (view instanceof KN) {
            KN kn2 = (KN) view;
            this.tU = kn2;
            addView(kn2, -1, -1);
        }
    }

    private boolean tU() {
        KN kn2 = this.tU;
        if (kn2 != null) {
            return kn2.AC();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void close() {
        KN kn2 = this.tU;
        if (kn2 != null) {
            kn2.kj();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tU.Ry.InterfaceC0248Ry
    public long getVideoProgress() {
        KN kn2 = this.tU;
        if (kn2 != null && kn2.getNativeVideoController() != null) {
            return this.tU.getNativeVideoController().QlQ();
        }
        return 0L;
    }

    public void handleInterruptVideo() {
        if (!tU()) {
            Ry();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        zJ.Ry(this, this.LbE);
    }

    public void setMaterialMeta(vv vvVar) {
        this.LbE = vvVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof Ry) {
            ((Ry) onClickListener).Ry((Ry.InterfaceC0248Ry) this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void setVideoAdListener(final PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.Ry.tU.Ry ry = this.zJ;
        if (ry == null) {
            return;
        }
        ry.Ry(new PAGVideoAdListener() { // from class: com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView.1
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdComplete() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPaused() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPlay() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoError() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }
        });
    }

    private void Ry() {
        KN kn2 = this.tU;
        if (kn2 != null) {
            kn2.fzd();
        }
    }
}
