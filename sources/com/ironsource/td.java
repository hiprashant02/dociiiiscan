package com.ironsource;

import android.app.Activity;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public interface td {

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final c f27759a;

        public a(c strategyType) {
            kotlin.jvm.internal.r.g(strategyType, "strategyType");
            this.f27759a = strategyType;
        }

        public static /* synthetic */ a a(a aVar, c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cVar = aVar.f27759a;
            }
            return aVar.a(cVar);
        }

        public final c b() {
            return this.f27759a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f27759a == ((a) obj).f27759a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f27759a.hashCode();
        }

        public String toString() {
            return "Config(strategyType=" + this.f27759a + ')';
        }

        public final a a(c strategyType) {
            kotlin.jvm.internal.r.g(strategyType, "strategyType");
            return new a(strategyType);
        }

        public final c a() {
            return this.f27759a;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* loaded from: classes4.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f27760a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.MANUAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.PROGRESSIVE_ON_SHOW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f27760a = iArr;
            }
        }

        public final td a(o1 adTools, a config, qd fullscreenAdUnitFactory, sd fullscreenAdUnitListener, ud listener) {
            kotlin.jvm.internal.r.g(adTools, "adTools");
            kotlin.jvm.internal.r.g(config, "config");
            kotlin.jvm.internal.r.g(fullscreenAdUnitFactory, "fullscreenAdUnitFactory");
            kotlin.jvm.internal.r.g(fullscreenAdUnitListener, "fullscreenAdUnitListener");
            kotlin.jvm.internal.r.g(listener, "listener");
            int i10 = a.f27760a[config.b().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return new vd(adTools, fullscreenAdUnitFactory, fullscreenAdUnitListener, listener);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new ce(adTools, config, fullscreenAdUnitFactory, fullscreenAdUnitListener, listener);
        }
    }

    /* loaded from: classes4.dex */
    public enum c {
        MANUAL("Manual"),
        PROGRESSIVE_ON_SHOW("ProgressiveOnShow");
        

        /* renamed from: a  reason: collision with root package name */
        private final String f27764a;

        c(String str) {
            this.f27764a = str;
        }

        public final String b() {
            return this.f27764a;
        }
    }

    void a(Activity activity);

    void loadAd();
}
