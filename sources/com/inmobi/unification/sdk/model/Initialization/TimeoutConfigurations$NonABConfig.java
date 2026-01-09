package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
@Keep
/* loaded from: classes4.dex */
public final class TimeoutConfigurations$NonABConfig {
    private TimeoutConfigurations$AdNonABConfig audio;
    private TimeoutConfigurations$AdNonABConfig banner;

    /* renamed from: int  reason: not valid java name */
    private TimeoutConfigurations$AdNonABConfig f4int;

    /* renamed from: native  reason: not valid java name */
    private TimeoutConfigurations$AdNonABConfig f5native;

    public TimeoutConfigurations$NonABConfig() {
        Ec.Companion.getClass();
        this.banner = new TimeoutConfigurations$AdNonABConfig(Ec.t(), Ec.r(), Ec.s(), Ec.q());
        this.f4int = new TimeoutConfigurations$AdNonABConfig(Ec.x(), Ec.v(), Ec.w(), Ec.u());
        this.f5native = new TimeoutConfigurations$AdNonABConfig(Ec.B(), Ec.z(), Ec.A(), Ec.y());
        this.audio = new TimeoutConfigurations$AdNonABConfig(Ec.p(), Ec.n(), Ec.o(), Ec.m());
    }

    public final TimeoutConfigurations$AdNonABConfig getAudio() {
        return this.audio;
    }

    public final TimeoutConfigurations$AdNonABConfig getBanner() {
        return this.banner;
    }

    public final TimeoutConfigurations$AdNonABConfig getInterstitial() {
        return this.f4int;
    }

    public final TimeoutConfigurations$AdNonABConfig getNative() {
        return this.f5native;
    }

    public final boolean isValid() {
        if (this.banner.isValid() && this.f4int.isValid() && this.f5native.isValid() && this.audio.isValid()) {
            return true;
        }
        return false;
    }
}
