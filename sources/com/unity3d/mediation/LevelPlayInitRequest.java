package com.unity3d.mediation;

import com.unity3d.mediation.LevelPlay;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class LevelPlayInitRequest {

    /* renamed from: a  reason: collision with root package name */
    private final String f40962a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40963b;

    /* renamed from: c  reason: collision with root package name */
    private final List<LevelPlay.AdFormat> f40964c;

    /* loaded from: classes4.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        private final String f40965a;

        /* renamed from: b  reason: collision with root package name */
        private String f40966b;

        /* renamed from: c  reason: collision with root package name */
        private List<? extends LevelPlay.AdFormat> f40967c;

        public Builder(String appKey) {
            r.g(appKey, "appKey");
            this.f40965a = appKey;
        }

        public final LevelPlayInitRequest build() {
            String str = this.f40965a;
            String str2 = this.f40966b;
            List<? extends LevelPlay.AdFormat> list = this.f40967c;
            if (list == null) {
                list = yj.r.j();
            }
            return new LevelPlayInitRequest(str, str2, list, null);
        }

        public final String getAppKey() {
            return this.f40965a;
        }

        public final Builder withLegacyAdFormats(List<? extends LevelPlay.AdFormat> legacyAdFormats) {
            r.g(legacyAdFormats, "legacyAdFormats");
            this.f40967c = legacyAdFormats;
            return this;
        }

        public final Builder withUserId(String userId) {
            r.g(userId, "userId");
            this.f40966b = userId;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LevelPlayInitRequest(String str, String str2, List<? extends LevelPlay.AdFormat> list) {
        this.f40962a = str;
        this.f40963b = str2;
        this.f40964c = list;
    }

    public final String getAppKey() {
        return this.f40962a;
    }

    public final List<LevelPlay.AdFormat> getLegacyAdFormats() {
        return this.f40964c;
    }

    public final String getUserId() {
        return this.f40963b;
    }

    public /* synthetic */ LevelPlayInitRequest(String str, String str2, List list, j jVar) {
        this(str, str2, list);
    }
}
