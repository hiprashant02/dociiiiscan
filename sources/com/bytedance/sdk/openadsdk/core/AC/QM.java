package com.bytedance.sdk.openadsdk.core.AC;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
/* loaded from: classes.dex */
public class QM extends ISU {
    private boolean KN;
    private final MediaEvents QlQ;

    public QM(AdSession adSession, AdEvents adEvents, View view, MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.QlQ = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.AC.ISU
    public void Ry(boolean z10, float f10) {
        if (z10) {
            this.LbE = VastProperties.createVastPropertiesForSkippableMedia(f10, true, Position.STANDALONE);
        } else {
            this.LbE = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        Ry(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.AC.ISU
    public void tU(int i10) {
        float f10;
        if (!Ry()) {
            return;
        }
        switch (i10) {
            case 0:
                this.QlQ.pause();
                return;
            case 1:
                this.QlQ.resume();
                return;
            case 2:
            case 14:
                this.QlQ.skipped();
                return;
            case 3:
            default:
                return;
            case 4:
                this.QlQ.bufferStart();
                return;
            case 5:
                this.QlQ.bufferFinish();
                return;
            case 6:
                this.QlQ.firstQuartile();
                return;
            case 7:
                this.QlQ.midpoint();
                return;
            case 8:
                this.QlQ.thirdQuartile();
                return;
            case 9:
                this.QlQ.complete();
                return;
            case 10:
                this.QlQ.playerStateChange(PlayerState.FULLSCREEN);
                return;
            case 11:
                this.QlQ.playerStateChange(PlayerState.NORMAL);
                return;
            case 12:
                MediaEvents mediaEvents = this.QlQ;
                if (this.KN) {
                    f10 = 0.0f;
                } else {
                    f10 = 1.0f;
                }
                mediaEvents.volumeChange(f10);
                return;
            case 13:
                this.QlQ.adUserInteraction(InteractionType.CLICK);
                return;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.AC.ISU
    public void Ry(float f10, boolean z10) {
        if (Ry()) {
            this.QlQ.start(f10, z10 ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.AC.ISU
    public void Ry(boolean z10) {
        this.KN = z10;
        tU(12);
    }
}
