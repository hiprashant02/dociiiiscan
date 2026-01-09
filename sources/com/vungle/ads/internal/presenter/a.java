package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import com.vungle.ads.internal.util.o;
import kotlin.jvm.internal.r;
/* compiled from: AdEventListener.kt */
/* loaded from: classes5.dex */
public class a {
    public static final C0487a Companion = new C0487a(null);
    private static final String TAG = "AdEventListener";
    private boolean adRewarded;
    private com.vungle.ads.internal.model.i placement;
    private final b playAdCallback;

    /* compiled from: AdEventListener.kt */
    /* renamed from: com.vungle.ads.internal.presenter.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0487a {
        private C0487a() {
        }

        public /* synthetic */ C0487a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public a(b bVar, com.vungle.ads.internal.model.i iVar) {
        this.playAdCallback = bVar;
        this.placement = iVar;
    }

    public final void onError(VungleError error, String str) {
        r.g(error, "error");
        b bVar = this.playAdCallback;
        if (bVar != null) {
            bVar.onFailure(error);
            o.a aVar = o.Companion;
            aVar.e(TAG, "AdEventListener#PlayAdCallback " + str, error);
        }
    }

    public final void onNext(String s10, String str, String str2) {
        b bVar;
        b bVar2;
        b bVar3;
        b bVar4;
        r.g(s10, "s");
        o.Companion.d(TAG, "s=" + s10 + ", value=" + str + ", id=" + str2);
        switch (s10.hashCode()) {
            case -1912374177:
                if (s10.equals(i.SUCCESSFUL_VIEW)) {
                    com.vungle.ads.internal.model.i iVar = this.placement;
                    boolean z10 = false;
                    if (iVar != null && iVar.isRewardedVideo()) {
                        z10 = true;
                    }
                    if (z10 && !this.adRewarded) {
                        this.adRewarded = true;
                        b bVar5 = this.playAdCallback;
                        if (bVar5 != null) {
                            bVar5.onAdRewarded(str2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case -1627831289:
                if (s10.equals("adViewed") && (bVar = this.playAdCallback) != null) {
                    bVar.onAdImpression(str2);
                    return;
                }
                return;
            case 100571:
                if (s10.equals("end") && (bVar2 = this.playAdCallback) != null) {
                    bVar2.onAdEnd(str2);
                    return;
                }
                return;
            case 3417674:
                if (s10.equals(i.OPEN)) {
                    if (r.b(str, "adClick")) {
                        b bVar6 = this.playAdCallback;
                        if (bVar6 != null) {
                            bVar6.onAdClick(str2);
                            return;
                        }
                        return;
                    } else if (r.b(str, "adLeftApplication") && (bVar3 = this.playAdCallback) != null) {
                        bVar3.onAdLeftApplication(str2);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 109757538:
                if (s10.equals("start") && (bVar4 = this.playAdCallback) != null) {
                    bVar4.onAdStart(str2);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
