package androidx.browser.customtabs;

import android.os.Bundle;
/* compiled from: CustomTabColorSchemeParams.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f1948a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f1949b;

    /* renamed from: c  reason: collision with root package name */
    public final Integer f1950c;

    /* renamed from: d  reason: collision with root package name */
    public final Integer f1951d;

    /* compiled from: CustomTabColorSchemeParams.java */
    /* renamed from: androidx.browser.customtabs.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0025a {

        /* renamed from: a  reason: collision with root package name */
        private Integer f1952a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f1953b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f1954c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f1955d;

        public a a() {
            return new a(this.f1952a, this.f1953b, this.f1954c, this.f1955d);
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f1948a = num;
        this.f1949b = num2;
        this.f1950c = num3;
        this.f1951d = num4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f1948a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f1949b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f1950c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f1951d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
