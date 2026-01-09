package com.android.billingclient.api;

import com.android.billingclient.api.d;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class u {
    static final d A;
    static final d B;
    static final d C;
    static final d D;
    static final d E;
    static final d F;

    /* renamed from: a  reason: collision with root package name */
    static final d f8632a;

    /* renamed from: b  reason: collision with root package name */
    static final d f8633b;

    /* renamed from: c  reason: collision with root package name */
    static final d f8634c;

    /* renamed from: d  reason: collision with root package name */
    static final d f8635d;

    /* renamed from: e  reason: collision with root package name */
    static final d f8636e;

    /* renamed from: f  reason: collision with root package name */
    static final d f8637f;

    /* renamed from: g  reason: collision with root package name */
    static final d f8638g;

    /* renamed from: h  reason: collision with root package name */
    static final d f8639h;

    /* renamed from: i  reason: collision with root package name */
    static final d f8640i;

    /* renamed from: j  reason: collision with root package name */
    static final d f8641j;

    /* renamed from: k  reason: collision with root package name */
    static final d f8642k;

    /* renamed from: l  reason: collision with root package name */
    static final d f8643l;

    /* renamed from: m  reason: collision with root package name */
    static final d f8644m;

    /* renamed from: n  reason: collision with root package name */
    static final d f8645n;

    /* renamed from: o  reason: collision with root package name */
    static final d f8646o;

    /* renamed from: p  reason: collision with root package name */
    static final d f8647p;

    /* renamed from: q  reason: collision with root package name */
    static final d f8648q;

    /* renamed from: r  reason: collision with root package name */
    static final d f8649r;

    /* renamed from: s  reason: collision with root package name */
    static final d f8650s;

    /* renamed from: t  reason: collision with root package name */
    static final d f8651t;

    /* renamed from: u  reason: collision with root package name */
    static final d f8652u;

    /* renamed from: v  reason: collision with root package name */
    static final d f8653v;

    /* renamed from: w  reason: collision with root package name */
    static final d f8654w;

    /* renamed from: x  reason: collision with root package name */
    static final d f8655x;

    /* renamed from: y  reason: collision with root package name */
    static final d f8656y;

    /* renamed from: z  reason: collision with root package name */
    static final d f8657z;

    static {
        d.a c10 = d.c();
        c10.c(3);
        c10.b("Google Play In-app Billing API version is less than 3");
        f8632a = c10.a();
        d.a c11 = d.c();
        c11.c(3);
        c11.b("Google Play In-app Billing API version is less than 9");
        f8633b = c11.a();
        d.a c12 = d.c();
        c12.c(3);
        c12.b("Billing service unavailable on device.");
        f8634c = c12.a();
        d.a c13 = d.c();
        c13.c(5);
        c13.b("Client is already in the process of connecting to billing service.");
        f8635d = c13.a();
        d.a c14 = d.c();
        c14.c(5);
        c14.b("The list of SKUs can't be empty.");
        f8636e = c14.a();
        d.a c15 = d.c();
        c15.c(5);
        c15.b("SKU type can't be empty.");
        f8637f = c15.a();
        d.a c16 = d.c();
        c16.c(5);
        c16.b("Product type can't be empty.");
        f8638g = c16.a();
        d.a c17 = d.c();
        c17.c(-2);
        c17.b("Client does not support extra params.");
        f8639h = c17.a();
        d.a c18 = d.c();
        c18.c(5);
        c18.b("Invalid purchase token.");
        f8640i = c18.a();
        d.a c19 = d.c();
        c19.c(6);
        c19.b("An internal error occurred.");
        f8641j = c19.a();
        d.a c20 = d.c();
        c20.c(5);
        c20.b("SKU can't be null.");
        f8642k = c20.a();
        d.a c21 = d.c();
        c21.c(0);
        f8643l = c21.a();
        d.a c22 = d.c();
        c22.c(-1);
        c22.b("Service connection is disconnected.");
        f8644m = c22.a();
        d.a c23 = d.c();
        c23.c(2);
        c23.b("Timeout communicating with service.");
        f8645n = c23.a();
        d.a c24 = d.c();
        c24.c(-2);
        c24.b("Client does not support subscriptions.");
        f8646o = c24.a();
        d.a c25 = d.c();
        c25.c(-2);
        c25.b("Client does not support subscriptions update.");
        f8647p = c25.a();
        d.a c26 = d.c();
        c26.c(-2);
        c26.b("Client does not support get purchase history.");
        f8648q = c26.a();
        d.a c27 = d.c();
        c27.c(-2);
        c27.b("Client does not support price change confirmation.");
        f8649r = c27.a();
        d.a c28 = d.c();
        c28.c(-2);
        c28.b("Play Store version installed does not support cross selling products.");
        f8650s = c28.a();
        d.a c29 = d.c();
        c29.c(-2);
        c29.b("Client does not support multi-item purchases.");
        f8651t = c29.a();
        d.a c30 = d.c();
        c30.c(-2);
        c30.b("Client does not support offer_id_token.");
        f8652u = c30.a();
        d.a c31 = d.c();
        c31.c(-2);
        c31.b("Client does not support ProductDetails.");
        f8653v = c31.a();
        d.a c32 = d.c();
        c32.c(-2);
        c32.b("Client does not support in-app messages.");
        f8654w = c32.a();
        d.a c33 = d.c();
        c33.c(-2);
        c33.b("Client does not support user choice billing.");
        f8655x = c33.a();
        d.a c34 = d.c();
        c34.c(-2);
        c34.b("Play Store version installed does not support external offer.");
        f8656y = c34.a();
        d.a c35 = d.c();
        c35.c(5);
        c35.b("Unknown feature");
        f8657z = c35.a();
        d.a c36 = d.c();
        c36.c(-2);
        c36.b("Play Store version installed does not support get billing config.");
        A = c36.a();
        d.a c37 = d.c();
        c37.c(-2);
        c37.b("Query product details with serialized docid is not supported.");
        B = c37.a();
        d.a c38 = d.c();
        c38.c(4);
        c38.b("Item is unavailable for purchase.");
        C = c38.a();
        d.a c39 = d.c();
        c39.c(-2);
        c39.b("Query product details with developer specified account is not supported.");
        D = c39.a();
        d.a c40 = d.c();
        c40.c(-2);
        c40.b("Play Store version installed does not support alternative billing only.");
        E = c40.a();
        d.a c41 = d.c();
        c41.c(5);
        c41.b("To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient.");
        F = c41.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d a(int i10, String str) {
        d.a c10 = d.c();
        c10.c(i10);
        c10.b(str);
        return c10.a();
    }
}
