package com.ironsource.sdk.controller;

import com.ironsource.b9;
import com.ironsource.cc;
import com.ironsource.fr;
import com.ironsource.gb;
import com.ironsource.hh;
import com.ironsource.mh;
import com.ironsource.o9;
import com.ironsource.oh;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: h  reason: collision with root package name */
    static final String f27157h = "controllerSourceData";

    /* renamed from: i  reason: collision with root package name */
    private static final String f27158i = "next_";

    /* renamed from: j  reason: collision with root package name */
    private static final String f27159j = "fallback_";

    /* renamed from: k  reason: collision with root package name */
    private static final String f27160k = "controllerSourceCode";

    /* renamed from: a  reason: collision with root package name */
    private long f27161a;

    /* renamed from: b  reason: collision with root package name */
    private int f27162b;

    /* renamed from: c  reason: collision with root package name */
    private c f27163c;

    /* renamed from: d  reason: collision with root package name */
    private EnumC0412d f27164d = EnumC0412d.NONE;

    /* renamed from: e  reason: collision with root package name */
    private String f27165e;

    /* renamed from: f  reason: collision with root package name */
    private String f27166f;

    /* renamed from: g  reason: collision with root package name */
    private gb f27167g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a extends JSONObject {
        a() {
            putOpt(b9.a.f23509j, Integer.valueOf(d.this.f27162b));
            putOpt(d.f27160k, Integer.valueOf(d.this.f27164d.a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f27169a;

        static {
            int[] iArr = new int[c.values().length];
            f27169a = iArr;
            try {
                iArr[c.FETCH_FROM_SERVER_NO_FALLBACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27169a[c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27169a[c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public enum c {
        FETCH_FROM_SERVER_NO_FALLBACK,
        FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK,
        FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL
    }

    /* renamed from: com.ironsource.sdk.controller.d$d  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public enum EnumC0412d {
        NONE(0),
        PREPARED_CONTROLLER_LOADED(1),
        CONTROLLER_FROM_SERVER(2),
        MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(3),
        FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(4),
        FALLBACK_CONTROLLER_RECOVERY(5);
        

        /* renamed from: a  reason: collision with root package name */
        private int f27181a;

        EnumC0412d(int i10) {
            this.f27181a = i10;
        }

        public int a() {
            return this.f27181a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(JSONObject jSONObject, String str, String str2, gb gbVar) {
        int optInt = jSONObject.optInt(b9.a.f23509j, -1);
        this.f27162b = optInt;
        this.f27163c = a(optInt);
        this.f27165e = str;
        this.f27166f = str2;
        this.f27167g = gbVar;
    }

    private void c() {
        try {
            oh g10 = g();
            if (!g10.exists()) {
                return;
            }
            oh h10 = h();
            if (h10.exists()) {
                h10.delete();
            }
            IronSourceStorageUtils.renameFile(g10.getPath(), h10.getPath());
        } catch (Exception e10) {
            o9.d().a(e10);
        }
    }

    private void d() {
        IronSourceStorageUtils.deleteFile(h());
    }

    private void e() {
        IronSourceStorageUtils.deleteFile(g());
    }

    private oh h() {
        return new oh(this.f27165e, "fallback_mobileController.html");
    }

    private oh i() {
        return new oh(this.f27165e, "next_mobileController.html");
    }

    private boolean j() {
        return h().exists();
    }

    private void l() {
        hh a10 = new hh().a(cc.f23852y, Integer.valueOf(this.f27162b));
        if (this.f27161a > 0) {
            a10.a(cc.B, Long.valueOf(System.currentTimeMillis() - this.f27161a));
        }
        mh.a(fr.f24404x, a10.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject f() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public oh g() {
        return new oh(this.f27165e, b9.f23481f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k() {
        oh ohVar;
        int i10 = b.f27169a[this.f27163c.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    try {
                        oh g10 = g();
                        oh i11 = i();
                        if (!i11.exists() && !g10.exists()) {
                            a(new oh(this.f27165e, SDKUtils.getFileName(this.f27166f)));
                            return false;
                        } else if (!i11.exists() && g10.exists()) {
                            EnumC0412d enumC0412d = EnumC0412d.MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                            this.f27164d = enumC0412d;
                            a(enumC0412d);
                            a(new oh(this.f27165e, i11.getName()));
                            return true;
                        } else {
                            c();
                            if (b()) {
                                EnumC0412d enumC0412d2 = EnumC0412d.PREPARED_CONTROLLER_LOADED;
                                this.f27164d = enumC0412d2;
                                a(enumC0412d2);
                                d();
                                a(new oh(this.f27165e, i11.getName()));
                                return true;
                            } else if (a()) {
                                EnumC0412d enumC0412d3 = EnumC0412d.FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                                this.f27164d = enumC0412d3;
                                a(enumC0412d3);
                                a(new oh(this.f27165e, i11.getName()));
                                return true;
                            } else {
                                a(new oh(this.f27165e, SDKUtils.getFileName(this.f27166f)));
                                return false;
                            }
                        }
                    } catch (Exception e10) {
                        o9.d().a(e10);
                    }
                }
                return false;
            }
            c();
            ohVar = new oh(this.f27165e, SDKUtils.getFileName(this.f27166f));
        } else {
            e();
            ohVar = new oh(this.f27165e, SDKUtils.getFileName(this.f27166f));
        }
        a(ohVar);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m() {
        if (this.f27164d != EnumC0412d.NONE) {
            return true;
        }
        return false;
    }

    private c a(int i10) {
        return i10 != 1 ? i10 != 2 ? c.FETCH_FROM_SERVER_NO_FALLBACK : c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL : c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK;
    }

    private boolean b() {
        return IronSourceStorageUtils.renameFile(i().getPath(), g().getPath());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(hh hhVar) {
        hhVar.a(cc.f23852y, Integer.valueOf(this.f27162b));
        mh.a(fr.f24402v, hhVar.a());
        this.f27161a = System.currentTimeMillis();
    }

    private void a(oh ohVar) {
        if (this.f27167g.c()) {
            return;
        }
        this.f27167g.a(ohVar, this.f27166f);
    }

    private void a(EnumC0412d enumC0412d) {
        hh a10 = new hh().a(cc.f23852y, Integer.valueOf(this.f27162b)).a(cc.f23853z, Integer.valueOf(enumC0412d.a()));
        if (this.f27161a > 0) {
            a10.a(cc.B, Long.valueOf(System.currentTimeMillis() - this.f27161a));
        }
        mh.a(fr.f24403w, a10.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Runnable runnable) {
        if (m()) {
            return;
        }
        if (this.f27163c == c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK) {
            d();
        }
        EnumC0412d enumC0412d = EnumC0412d.CONTROLLER_FROM_SERVER;
        this.f27164d = enumC0412d;
        a(enumC0412d);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Runnable runnable, Runnable runnable2) {
        if (m()) {
            return;
        }
        if (this.f27163c != c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK || !a()) {
            l();
            runnable2.run();
            return;
        }
        EnumC0412d enumC0412d = EnumC0412d.FALLBACK_CONTROLLER_RECOVERY;
        this.f27164d = enumC0412d;
        a(enumC0412d);
        runnable.run();
    }

    private boolean a() {
        try {
            if (j()) {
                return IronSourceStorageUtils.renameFile(h().getPath(), g().getPath());
            }
            return false;
        } catch (Exception e10) {
            o9.d().a(e10);
            return false;
        }
    }
}
