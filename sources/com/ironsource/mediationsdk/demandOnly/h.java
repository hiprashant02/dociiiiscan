package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.q;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public interface h extends q {

    /* loaded from: classes4.dex */
    public static abstract class a implements h {

        /* renamed from: a  reason: collision with root package name */
        private final String f25569a;

        /* renamed from: b  reason: collision with root package name */
        private final String f25570b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f25571c;

        public a(String str, String str2, boolean z10) {
            this.f25569a = str;
            this.f25570b = str2;
            this.f25571c = z10;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.q
        public abstract IronSourceError a();

        @Override // com.ironsource.mediationsdk.demandOnly.h
        public String b() {
            return this.f25570b;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.h
        public String c() {
            return this.f25569a;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.h
        public boolean d() {
            return this.f25571c;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends a {

        /* renamed from: d  reason: collision with root package name */
        private final String f25572d;

        /* renamed from: e  reason: collision with root package name */
        private final Activity f25573e;

        /* renamed from: f  reason: collision with root package name */
        private final ISDemandOnlyBannerLayout f25574f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String adFormat, Activity activity, String str, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str2, boolean z10) {
            super(str, str2, z10);
            r.g(adFormat, "adFormat");
            this.f25572d = adFormat;
            this.f25573e = activity;
            this.f25574f = iSDemandOnlyBannerLayout;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.h.a, com.ironsource.mediationsdk.demandOnly.q
        public IronSourceError a() {
            IronSourceError a10 = new q.a(this.f25572d).a(this);
            if (a10 != null) {
                return a10;
            }
            return null;
        }

        public final Activity f() {
            return this.f25573e;
        }

        public final ISDemandOnlyBannerLayout g() {
            return this.f25574f;
        }

        public /* synthetic */ b(String str, Activity activity, String str2, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str3, boolean z10, int i10, kotlin.jvm.internal.j jVar) {
            this(str, activity, str2, iSDemandOnlyBannerLayout, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? false : z10);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private String f25575a = "";

        /* renamed from: b  reason: collision with root package name */
        private Activity f25576b;

        /* renamed from: c  reason: collision with root package name */
        private String f25577c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f25578d;

        /* renamed from: e  reason: collision with root package name */
        private String f25579e;

        /* renamed from: f  reason: collision with root package name */
        private ISDemandOnlyBannerLayout f25580f;

        public final b a() {
            return new b(this.f25575a, this.f25576b, this.f25577c, this.f25580f, this.f25579e, this.f25578d);
        }

        public final c b(String str) {
            this.f25577c = str;
            return this;
        }

        public final c a(Activity activity) {
            this.f25576b = activity;
            return this;
        }

        public final d b() {
            return new d(this.f25575a, this.f25576b, this.f25577c, this.f25579e, this.f25578d);
        }

        public final c a(Activity activity, Activity activity2) {
            if (activity == null) {
                activity = activity2;
            }
            this.f25576b = activity;
            return this;
        }

        public final c a(IronSource.AD_UNIT adFormat) {
            r.g(adFormat, "adFormat");
            String ad_unit = adFormat.toString();
            r.f(ad_unit, "adFormat.toString()");
            this.f25575a = ad_unit;
            return this;
        }

        public final c a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout) {
            this.f25580f = iSDemandOnlyBannerLayout;
            return this;
        }

        public final c a(String str) {
            this.f25579e = str;
            return this;
        }

        public final c a(boolean z10) {
            this.f25578d = z10;
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends a implements com.ironsource.k {

        /* renamed from: d  reason: collision with root package name */
        private final String f25581d;

        /* renamed from: e  reason: collision with root package name */
        private final Activity f25582e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String adFormat, Activity activity, String str, String str2, boolean z10) {
            super(str, str2, z10);
            r.g(adFormat, "adFormat");
            this.f25581d = adFormat;
            this.f25582e = activity;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.h.a, com.ironsource.mediationsdk.demandOnly.q
        public IronSourceError a() {
            IronSourceError a10 = new q.b(this.f25581d).a(this);
            if (a10 != null) {
                return a10;
            }
            return null;
        }

        @Override // com.ironsource.k
        public Activity e() {
            return this.f25582e;
        }

        public /* synthetic */ d(String str, Activity activity, String str2, String str3, boolean z10, int i10, kotlin.jvm.internal.j jVar) {
            this(str, activity, str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? false : z10);
        }
    }

    String b();

    String c();

    boolean d();
}
