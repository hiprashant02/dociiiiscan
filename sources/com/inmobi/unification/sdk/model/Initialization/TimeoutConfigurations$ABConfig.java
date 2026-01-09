package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
@Keep
/* loaded from: classes4.dex */
public final class TimeoutConfigurations$ABConfig {
    private TimeoutConfigurations$AdABConfig audio;
    private TimeoutConfigurations$AdABConfig banner;

    /* renamed from: int  reason: not valid java name */
    private TimeoutConfigurations$AdABConfig f2int;

    /* renamed from: native  reason: not valid java name */
    private TimeoutConfigurations$AdABConfig f3native;

    public TimeoutConfigurations$ABConfig() {
        Ec.Companion.getClass();
        this.banner = new TimeoutConfigurations$AdABConfig(Ec.f(), Ec.e(), Ec.d());
        this.f2int = new TimeoutConfigurations$AdABConfig(Ec.i(), Ec.h(), Ec.g());
        this.f3native = new TimeoutConfigurations$AdABConfig(Ec.l(), Ec.k(), Ec.j());
        this.audio = new TimeoutConfigurations$AdABConfig(Ec.c(), Ec.b(), Ec.a());
    }

    public final TimeoutConfigurations$AdABConfig getAudio() {
        return this.audio;
    }

    public final TimeoutConfigurations$AdABConfig getBanner() {
        return this.banner;
    }

    public final TimeoutConfigurations$AdABConfig getInterstitial() {
        return this.f2int;
    }

    public final TimeoutConfigurations$AdABConfig getNative() {
        return this.f3native;
    }

    public final boolean isValid() {
        if (this.banner.isValid() && this.f2int.isValid() && this.f3native.isValid() && this.audio.isValid()) {
            return true;
        }
        return false;
    }
}
