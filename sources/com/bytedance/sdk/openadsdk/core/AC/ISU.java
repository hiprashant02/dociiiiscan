package com.bytedance.sdk.openadsdk.core.AC;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;
/* loaded from: classes.dex */
public class ISU {
    private final AdEvents KN;
    protected VastProperties LbE;
    private final AdSession QlQ;
    protected String zJ;
    private boolean ISU = false;
    protected boolean Ry = false;
    protected int tU = 0;

    public ISU(AdSession adSession, AdEvents adEvents, View view) {
        this.QlQ = adSession;
        this.KN = adEvents;
        this.zJ = adSession.getAdSessionId();
        Ry(view);
    }

    public void LbE() {
        Ry(3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(float f10, boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void tU(int i10) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zJ() {
        Ry(4);
    }

    public void Ry(boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void tU() {
        Ry(1);
    }

    public void Ry(boolean z10, float f10) {
    }

    void Ry(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.QlQ) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void Ry(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.QlQ;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean Ry() {
        return this.Ry;
    }

    public void Ry(int i10) {
        int i11;
        int i12;
        if (this.QlQ == null || this.KN == null) {
            return;
        }
        boolean z10 = false;
        if (QlQ.zJ()) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4 && (i12 = this.tU) != 0 && i12 != 4) {
                            this.QlQ.finish();
                            this.Ry = false;
                            z10 = true;
                        }
                    } else if (!this.ISU && ((i11 = this.tU) == 1 || i11 == 2)) {
                        this.KN.impressionOccurred();
                        this.ISU = true;
                        z10 = true;
                    }
                } else if (this.tU == 0) {
                    this.QlQ.start();
                    if (this.LbE == null) {
                        this.LbE = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                    }
                    this.KN.loaded(this.LbE);
                    this.Ry = true;
                    this.LbE = null;
                    z10 = true;
                }
            } else if (this.tU == 0) {
                this.QlQ.start();
                this.KN.loaded();
                this.Ry = true;
                z10 = true;
            }
        }
        if (z10) {
            this.tU = i10;
        }
    }

    public void Ry(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            Ry((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}
