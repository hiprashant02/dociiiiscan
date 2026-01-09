package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public interface q {

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f25653a;

        public a(String adFormat) {
            r.g(adFormat, "adFormat");
            this.f25653a = adFormat;
        }

        public final IronSourceError a(h loadParams) {
            boolean z10;
            r.g(loadParams, "loadParams");
            h.b bVar = (h.b) loadParams;
            if (bVar.f() == null) {
                return new IronSourceError(1060, this.f25653a + " was initialized and loaded without Activity");
            } else if (bVar.g() == null) {
                return new IronSourceError(510, "Missing banner layout");
            } else {
                if (bVar.g().isDestroyed()) {
                    return new IronSourceError(510, "Banner layout is destroyed");
                }
                ISBannerSize size = bVar.g().getSize();
                if (size == null) {
                    return new IronSourceError(510, "Missing banner size");
                }
                if (com.ironsource.mediationsdk.l.f25743f == size.getDescription() && (size.getHeight() <= 0 || size.getWidth() <= 0)) {
                    return new IronSourceError(510, "Unsupported banner size. Height and width must be bigger than 0");
                }
                if (bVar.c() == null) {
                    return new IronSourceError(510, "Missing instance Id");
                }
                String b10 = bVar.b();
                if (b10 != null && b10.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 && loadParams.d()) {
                    return new IronSourceError(510, "Missing adm");
                }
                return null;
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f25654a;

        public b(String adFormat) {
            r.g(adFormat, "adFormat");
            this.f25654a = adFormat;
        }

        public final IronSourceError a(h.d loadParams) {
            boolean z10;
            r.g(loadParams, "loadParams");
            if (loadParams.e() == null) {
                return new IronSourceError(1060, this.f25654a + " was initialized and loaded without Activity");
            } else if (loadParams.c() == null) {
                return new IronSourceError(510, "Missing instance Id");
            } else {
                String b10 = loadParams.b();
                if (b10 != null && b10.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 && loadParams.d()) {
                    return new IronSourceError(510, "Missing adm");
                }
                return null;
            }
        }
    }

    IronSourceError a();
}
