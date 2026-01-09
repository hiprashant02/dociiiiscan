package com.unity3d.ironsourceads;

import com.unity3d.ironsourceads.IronSourceAds;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class InitRequest {

    /* renamed from: a  reason: collision with root package name */
    private final String f40882a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IronSourceAds.AdFormat> f40883b;

    /* renamed from: c  reason: collision with root package name */
    private final LogLevel f40884c;

    /* loaded from: classes4.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        private final String f40885a;

        /* renamed from: b  reason: collision with root package name */
        private List<? extends IronSourceAds.AdFormat> f40886b;

        /* renamed from: c  reason: collision with root package name */
        private LogLevel f40887c;

        public Builder(String appKey) {
            r.g(appKey, "appKey");
            this.f40885a = appKey;
        }

        public final InitRequest build() {
            String str = this.f40885a;
            List<? extends IronSourceAds.AdFormat> list = this.f40886b;
            if (list == null) {
                list = yj.r.j();
            }
            LogLevel logLevel = this.f40887c;
            if (logLevel == null) {
                logLevel = LogLevel.NONE;
            }
            return new InitRequest(str, list, logLevel, null);
        }

        public final String getAppKey() {
            return this.f40885a;
        }

        public final Builder withLegacyAdFormats(List<? extends IronSourceAds.AdFormat> legacyAdFormats) {
            r.g(legacyAdFormats, "legacyAdFormats");
            this.f40886b = legacyAdFormats;
            return this;
        }

        public final Builder withLogLevel(LogLevel logLevel) {
            r.g(logLevel, "logLevel");
            this.f40887c = logLevel;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private InitRequest(String str, List<? extends IronSourceAds.AdFormat> list, LogLevel logLevel) {
        this.f40882a = str;
        this.f40883b = list;
        this.f40884c = logLevel;
    }

    public final String getAppKey() {
        return this.f40882a;
    }

    public final List<IronSourceAds.AdFormat> getLegacyAdFormats() {
        return this.f40883b;
    }

    public final LogLevel getLogLevel() {
        return this.f40884c;
    }

    public /* synthetic */ InitRequest(String str, List list, LogLevel logLevel, j jVar) {
        this(str, list, logLevel);
    }
}
