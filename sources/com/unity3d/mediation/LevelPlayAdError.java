package com.unity3d.mediation;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class LevelPlayAdError {
    public static final a Companion = new a(null);
    public static final int ERROR_CODE_INVALID_AD_UNIT_ID = 626;
    public static final int ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK = 625;
    public static final int ERROR_CODE_LOAD_FAILED_ALREADY_CALLED = 627;
    public static final int ERROR_CODE_LOAD_WHILE_SHOW = 629;
    public static final int ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED = 624;
    public static final int ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK = 628;
    public static final int ERROR_CODE_SHOW_WHILE_LOAD = 631;
    public static final int ERROR_CODE_SHOW_WHILE_SHOW = 630;

    /* renamed from: a  reason: collision with root package name */
    private final IronSourceError f40936a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40937b;

    /* renamed from: c  reason: collision with root package name */
    private final String f40938c;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    public LevelPlayAdError(IronSourceError ironSourceError, String adId, String str) {
        r.g(adId, "adId");
        this.f40936a = ironSourceError;
        this.f40937b = adId;
        this.f40938c = str;
    }

    public final String getAdId() {
        return this.f40937b;
    }

    public final String getAdUnitId() {
        return this.f40938c;
    }

    public final int getErrorCode() {
        IronSourceError ironSourceError = this.f40936a;
        if (ironSourceError != null) {
            return ironSourceError.getErrorCode();
        }
        return 0;
    }

    public final String getErrorMessage() {
        String str;
        IronSourceError ironSourceError = this.f40936a;
        if (ironSourceError != null) {
            str = ironSourceError.getErrorMessage();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("adUnitId: ");
        sb2.append(this.f40938c);
        sb2.append(' ');
        IronSourceError ironSourceError = this.f40936a;
        if (ironSourceError != null) {
            str = ironSourceError.toString();
        } else {
            str = null;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public /* synthetic */ LevelPlayAdError(IronSourceError ironSourceError, String str, String str2, int i10, j jVar) {
        this(ironSourceError, str, (i10 & 4) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayAdError(String adId, String adUnitId, int i10, String errorMessage) {
        this(new IronSourceError(i10, errorMessage), adId, adUnitId);
        r.g(adId, "adId");
        r.g(adUnitId, "adUnitId");
        r.g(errorMessage, "errorMessage");
    }
}
