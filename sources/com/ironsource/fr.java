package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
/* loaded from: classes4.dex */
public class fr {

    /* renamed from: a  reason: collision with root package name */
    public static a f24381a = new a(2001, a("initsdk"));

    /* renamed from: b  reason: collision with root package name */
    public static a f24382b = new a(2026, a("sdkrecoverstart"));

    /* renamed from: c  reason: collision with root package name */
    public static a f24383c = new a(2002, a("createcontrollerweb"));

    /* renamed from: d  reason: collision with root package name */
    public static a f24384d = new a(2003, a("createcontrollernative"));

    /* renamed from: e  reason: collision with root package name */
    public static a f24385e = new a(2004, a("controllerstageready"));

    /* renamed from: f  reason: collision with root package name */
    public static a f24386f = new a(2005, a("loadad"));

    /* renamed from: g  reason: collision with root package name */
    public static a f24387g = new a(2006, a("loadadfailed"));

    /* renamed from: h  reason: collision with root package name */
    public static a f24388h = new a(2007, a("initproduct"));

    /* renamed from: i  reason: collision with root package name */
    public static a f24389i = new a(2008, a("initproductfailed"));

    /* renamed from: j  reason: collision with root package name */
    public static a f24390j = new a(2009, a("loadproduct"));

    /* renamed from: k  reason: collision with root package name */
    public static a f24391k = new a(2010, a("parseadmfailed"));

    /* renamed from: l  reason: collision with root package name */
    public static a f24392l = new a(Sdk$SDKMetric.SDKMetricType.APP_TERM_DURING_AD_BEFORE_IMPRESSION_VALUE, a("loadadsuccess"));

    /* renamed from: m  reason: collision with root package name */
    public static a f24393m = new a(2027, a("destroyproduct"));

    /* renamed from: n  reason: collision with root package name */
    public static a f24394n = new a(IronSourceError.ERROR_OLD_API_INIT_IN_PROGRESS, a("registerad"));

    /* renamed from: o  reason: collision with root package name */
    public static a f24395o = new a(2013, a("controllerfailed"));

    /* renamed from: p  reason: collision with root package name */
    public static a f24396p = new a(2015, a("appendnativefeaturesdatafailed"));

    /* renamed from: q  reason: collision with root package name */
    public static a f24397q = new a(2016, a("adunitcouldnotloadtowebview"));

    /* renamed from: r  reason: collision with root package name */
    public static a f24398r = new a(2017, a("webviewcleanupfailed"));

    /* renamed from: s  reason: collision with root package name */
    public static a f24399s = new a(2018, a("removewebviewfailed"));

    /* renamed from: t  reason: collision with root package name */
    public static a f24400t = new a(2020, a("banneralreadydestroyed"));

    /* renamed from: u  reason: collision with root package name */
    public static a f24401u = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_SUCCESS, a("fialedregactlifecycle"));

    /* renamed from: v  reason: collision with root package name */
    public static a f24402v = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_FAILED, a("loadcontrollerhtml"));

    /* renamed from: w  reason: collision with root package name */
    public static a f24403w = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT, a("controllerhtmlsuccess"));

    /* renamed from: x  reason: collision with root package name */
    public static a f24404x = new a(2024, a("controllerhtmlfailed"));

    /* renamed from: y  reason: collision with root package name */
    public static a f24405y = new a(2025, a("webviewcrashrpg"));

    /* renamed from: z  reason: collision with root package name */
    public static a f24406z = new a(2031, a("getorientationcalled"));
    public static a A = new a(2032, a("webviewunavailable"));
    public static final a B = new a(2033, a("controller_init_delayed"));

    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f24407a;

        /* renamed from: b  reason: collision with root package name */
        int f24408b;

        a(int i10, String str) {
            this.f24408b = i10;
            this.f24407a = str;
        }
    }

    static String a(String str) {
        return cc.f23830c + str;
    }
}
