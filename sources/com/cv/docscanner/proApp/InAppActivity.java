package com.cv.docscanner.proApp;

import android.os.Bundle;
import android.text.TextUtils;
import c5.f;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.misc.b1;
import g5.j5;
import java.util.ArrayList;
import java.util.List;
import l5.b;
import m5.a;
import vf.d;
import wf.d0;
import wf.e0;
import xf.i;
/* loaded from: classes2.dex */
public class InAppActivity extends i {

    /* renamed from: r */
    boolean f12267r;

    public /* synthetic */ void N0() {
        o();
    }

    @Override // wf.a
    public void D(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f54764a.b(str).f54277d = z10;
        o();
        c.d().f().k(str, z10);
        if (this.f12267r != l5.c.b()) {
            to.c.d().p(new b1());
        }
        d.f53907a = l5.c.b();
    }

    @Override // xf.i
    public boolean H0() {
        return new a().d();
    }

    @Override // wf.b
    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.cv.proversion");
        return arrayList;
    }

    @Override // xf.i
    public ArrayList<com.mikepenz.fastadapter.items.a> g0() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.addAll(i0());
        arrayList.add(new bg.d("Details", null, "details"));
        for (d0 d0Var : new b().a()) {
            arrayList.add(new e0(d0Var));
        }
        arrayList.addAll(o0());
        return arrayList;
    }

    @Override // wf.a
    public List<String> h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.cv.docscanner.quarterly_11_11_20");
        arrayList.add("com.cv.docscanner.yearly_11_11_20");
        arrayList.add("com.cv.proversion");
        return arrayList;
    }

    @Override // xf.i
    public String k0() {
        return "com.cv.proversion";
    }

    @Override // xf.i
    public String l0() {
        return com.google.firebase.remoteconfig.a.j().l("ANDROID_PREMIUM_SCREEN_PURCHASE_INFO");
    }

    @Override // xf.i
    public String n0() {
        return "com.cv.docscanner.quarterly_11_11_20";
    }

    @Override // xf.i, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f12267r = l5.c.b();
        if (!c.d().f().d("FRCONFIG_INITIAL_DATA_FETCHED", false)) {
            j5.c(900, new l5.a(this));
        }
        new f(this, getIntent()).c();
    }

    @Override // xf.i
    public String p0() {
        return "com.cv.docscanner.yearly_11_11_20";
    }

    @Override // wf.b
    public List<String> t() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.cv.docscanner.quarterly_11_11_20");
        arrayList.add("com.cv.docscanner.yearly_11_11_20");
        return arrayList;
    }

    @Override // xf.i
    public boolean t0() {
        return c.d().f().d("com.cv.docscanner.quarterly_11_11_20", false);
    }

    @Override // xf.i
    public boolean u0() {
        return c.d().f().d("com.cv.docscanner.yearly_11_11_20", false);
    }
}
