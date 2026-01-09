package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.q7;
import java.util.List;
/* loaded from: classes4.dex */
public final class v7<Smash extends q7<?>> extends lw<Smash> {

    /* renamed from: h  reason: collision with root package name */
    private boolean f28051h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(int i10, boolean z10, List<? extends Smash> waterfall, boolean z11) {
        super(i10, z10, waterfall);
        kotlin.jvm.internal.r.g(waterfall, "waterfall");
        this.f28051h = z11;
    }

    @Override // com.ironsource.lw
    public void c(Smash smash) {
        String str;
        kotlin.jvm.internal.r.g(smash, "smash");
        if (!smash.w()) {
            IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.c() + " (non-bidder) is ready to load");
            smash.a(true);
            c().add(smash);
            return;
        }
        this.f28051h = true;
        if (d() == 0) {
            str = "Advanced Loading: Starting to load bidder " + smash.c() + ". No other instances will be loaded at the same time.";
            smash.a(true);
            c().add(smash);
        } else {
            str = "Advanced Loading: Won't start loading bidder " + smash.c() + " as a non bidder is being loaded";
        }
        IronLog.INTERNAL.verbose(smash.g().name() + " - " + str);
        IronSourceUtils.sendAutomationLog(str);
    }

    @Override // com.ironsource.lw
    public boolean e() {
        if (!super.e() && !this.f28051h) {
            return false;
        }
        return true;
    }

    public /* synthetic */ v7(int i10, boolean z10, List list, boolean z11, int i11, kotlin.jvm.internal.j jVar) {
        this(i10, z10, list, (i11 & 8) != 0 ? false : z11);
    }
}
