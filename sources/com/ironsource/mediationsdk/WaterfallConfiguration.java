package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o9;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class WaterfallConfiguration {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    private final Double f25375a;

    /* renamed from: b  reason: collision with root package name */
    private final Double f25376b;

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final WaterfallConfigurationBuilder builder() {
            return new WaterfallConfigurationBuilder();
        }

        public final WaterfallConfiguration empty() {
            return builder().build();
        }
    }

    /* loaded from: classes4.dex */
    public static final class WaterfallConfigurationBuilder {

        /* renamed from: a  reason: collision with root package name */
        private Double f25377a;

        /* renamed from: b  reason: collision with root package name */
        private Double f25378b;

        public final WaterfallConfiguration build() {
            return new WaterfallConfiguration(this, null);
        }

        public final Double getCeiling$mediationsdk_release() {
            return this.f25378b;
        }

        public final Double getFloor$mediationsdk_release() {
            return this.f25377a;
        }

        public final WaterfallConfigurationBuilder setCeiling(double d10) {
            this.f25378b = Double.valueOf(d10);
            return this;
        }

        public final void setCeiling$mediationsdk_release(Double d10) {
            this.f25378b = d10;
        }

        public final WaterfallConfigurationBuilder setFloor(double d10) {
            this.f25377a = Double.valueOf(d10);
            return this;
        }

        public final void setFloor$mediationsdk_release(Double d10) {
            this.f25377a = d10;
        }
    }

    private WaterfallConfiguration(WaterfallConfigurationBuilder waterfallConfigurationBuilder) {
        this.f25375a = waterfallConfigurationBuilder.getFloor$mediationsdk_release();
        this.f25376b = waterfallConfigurationBuilder.getCeiling$mediationsdk_release();
    }

    public static final WaterfallConfigurationBuilder builder() {
        return Companion.builder();
    }

    public static final WaterfallConfiguration empty() {
        return Companion.empty();
    }

    public final Double getCeiling() {
        return this.f25376b;
    }

    public final Double getFloor() {
        return this.f25375a;
    }

    public final String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ceiling", this.f25376b);
            jSONObject.put("floor", this.f25375a);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.getMessage());
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.r.f(jSONObject2, "json.toString()");
        return jSONObject2;
    }

    public String toString() {
        return "WaterfallConfiguration" + toJsonString();
    }

    public /* synthetic */ WaterfallConfiguration(WaterfallConfigurationBuilder waterfallConfigurationBuilder, kotlin.jvm.internal.j jVar) {
        this(waterfallConfigurationBuilder);
    }
}
