package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
@Keep
/* loaded from: classes4.dex */
public final class TimeoutConfigurations$PreloadConfig {
    private TimeoutConfigurations$AdPreloadConfig audio;
    private TimeoutConfigurations$AdPreloadConfig banner;

    /* renamed from: int  reason: not valid java name */
    private TimeoutConfigurations$AdPreloadConfig f6int;

    /* renamed from: native  reason: not valid java name */
    private TimeoutConfigurations$AdPreloadConfig f7native;

    public TimeoutConfigurations$PreloadConfig() {
        Ec.Companion.getClass();
        this.banner = new TimeoutConfigurations$AdPreloadConfig(Ec.K(), Ec.J(), Ec.H(), Ec.L(), Ec.I());
        this.f6int = new TimeoutConfigurations$AdPreloadConfig(Ec.O(), Ec.N(), Ec.Q(), Ec.P(), Ec.M());
        this.f7native = new TimeoutConfigurations$AdPreloadConfig(Ec.T(), Ec.S(), Ec.V(), Ec.U(), Ec.R());
        this.audio = new TimeoutConfigurations$AdPreloadConfig(Ec.E(), Ec.D(), Ec.G(), Ec.F(), Ec.C());
    }

    public final TimeoutConfigurations$AdPreloadConfig getAudio() {
        return this.audio;
    }

    public final TimeoutConfigurations$AdPreloadConfig getBanner() {
        return this.banner;
    }

    public final TimeoutConfigurations$AdPreloadConfig getInterstitial() {
        return this.f6int;
    }

    public final TimeoutConfigurations$AdPreloadConfig getNative() {
        return this.f7native;
    }

    public final boolean isValid() {
        if (this.banner.isValid() && this.f6int.isValid() && this.f7native.isValid() && this.audio.isValid()) {
            return true;
        }
        return false;
    }
}
