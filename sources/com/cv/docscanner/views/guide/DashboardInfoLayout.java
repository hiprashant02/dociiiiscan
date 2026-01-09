package com.cv.docscanner.views.guide;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes2.dex */
public class DashboardInfoLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public AppMainActivity f12469a;

    /* renamed from: b  reason: collision with root package name */
    private u5.a f12470b;

    /* renamed from: c  reason: collision with root package name */
    Context f12471c;

    /* renamed from: d  reason: collision with root package name */
    AttributeSet f12472d;

    /* renamed from: e  reason: collision with root package name */
    int f12473e;

    /* renamed from: f  reason: collision with root package name */
    boolean f12474f;

    public DashboardInfoLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static List<r5.l> a(List<r5.l> list) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (r5.l lVar : list) {
            lVar.O = i10;
            i10 += lVar.M;
            lVar.P = i10;
            arrayList.add(lVar);
        }
        return arrayList;
    }

    private static int b(List<r5.l> list, int i10) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            r5.l lVar = list.get(i11);
            if (i10 >= lVar.O && i10 <= lVar.P) {
                return i11;
            }
        }
        return -1;
    }

    public static int c(int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        return (int) ((Math.random() * (i11 - i10)) + i10);
    }

    private static int d(List<r5.l> list) {
        int i10 = 0;
        for (r5.l lVar : list) {
            i10 += lVar.M;
        }
        return i10;
    }

    private static r5.l g(List<r5.l> list) {
        List<r5.l> a10 = a(list);
        while (!a10.isEmpty()) {
            a10 = a(a10);
            int b10 = b(a10, c(0, d(a10)));
            if (b10 < 0 || !w4.S0(a10, b10)) {
                break;
            }
            r5.l lVar = a10.get(b10);
            if (!r5.t.O(lVar)) {
                a10.remove(b10);
            } else {
                return lVar;
            }
        }
        return null;
    }

    private boolean k(String str) {
        try {
            String[] strArr = (String[]) new Gson().o(com.google.firebase.remoteconfig.a.j().l("DASHBOARD_ANDROID_BANNER_LIST"), String[].class);
            if (strArr == null) {
                strArr = new String[0];
            }
            if (strArr.length > 0) {
                for (String str2 : strArr) {
                    if (TextUtils.equals(str, str2)) {
                        return true;
                    }
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return false;
    }

    private r5.l l() {
        r5.l lVar;
        ArrayList arrayList = new ArrayList();
        Gson gson = new Gson();
        r5.l lVar2 = null;
        try {
            if (sh.a.e(this.f12471c) <= q3.c(500)) {
                return null;
            }
            String[] strArr = (String[]) gson.o(com.google.firebase.remoteconfig.a.j().l("DASHBOARD_ANDROID_BANNER_LIST"), String[].class);
            if (strArr == null) {
                strArr = new String[0];
            }
            if (strArr.length > 0) {
                for (String str : strArr) {
                    String l10 = com.google.firebase.remoteconfig.a.j().l(str);
                    try {
                        if (!TextUtils.isEmpty(l10) && (lVar = (r5.l) gson.o(l10, r5.l.class)) != null) {
                            arrayList.add(lVar);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                r5.l lVar3 = (r5.l) it2.next();
                if (lVar3.N && r5.t.O(lVar3)) {
                    lVar2 = lVar3;
                    break;
                }
            }
            if (lVar2 == null) {
                return g(arrayList);
            }
            return lVar2;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public void e() {
        u5.a aVar = this.f12470b;
        if (aVar != null) {
            aVar.onPause();
        }
    }

    public void f() {
        u5.a aVar = this.f12470b;
        if (aVar != null) {
            aVar.onResume();
        }
    }

    public void h() {
        if (this.f12474f) {
            j();
        }
    }

    public void i() {
        try {
            j();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    void j() {
        boolean z10;
        AppMainActivity appMainActivity = this.f12469a;
        if (appMainActivity != null && this.f12471c != null && !com.cv.lufick.common.helper.e0.N(appMainActivity)) {
            if (getResources().getConfiguration().orientation == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            r5.t.f51780j = z10;
            this.f12474f = true;
            try {
                removeAllViews();
                if (f.g(this.f12469a)) {
                    f fVar = new f(this.f12471c, this.f12472d, this.f12473e);
                    fVar.f12497a = this.f12469a;
                    addView(fVar);
                } else if (k0.g()) {
                    addView(new k0(this.f12471c, this.f12472d, this.f12473e));
                } else if (g0.g()) {
                    addView(new g0(this.f12471c, this.f12472d, this.f12473e));
                } else if (k("PREMIUM_INFO_LOCAL_BANNER") && a0.i(this.f12471c)) {
                    addView(new a0(this.f12471c, this.f12472d, this.f12473e));
                } else {
                    r5.l l10 = l();
                    if (l10 != null) {
                        this.f12474f = true;
                        r5.t tVar = new r5.t(this.f12471c, this.f12472d, this.f12473e, l10);
                        this.f12470b = tVar;
                        addView(tVar);
                    } else if (k("SYNC_INFO_LOCAL_BANNER") && p0.i(this.f12471c)) {
                        addView(new p0(this.f12471c, this.f12472d, this.f12473e));
                    } else if (k("THEME_INFO_LOCAL_BANNER") && t0.g(this.f12471c)) {
                        addView(new t0(this.f12471c, this.f12472d, this.f12473e));
                    } else if (k("PDF_TOOLS_LOCAL_BANNER") && v.l(this.f12471c)) {
                        addView(new v(this.f12471c, this.f12472d, this.f12473e));
                    } else if (k("FACEBOOK_INFO_LOCAL_BANNER") && l.q(this.f12471c)) {
                        addView(new l(this.f12471c, this.f12472d, this.f12473e));
                    }
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public DashboardInfoLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12474f = true;
        this.f12471c = context;
        this.f12472d = attributeSet;
        this.f12473e = i10;
        j();
    }
}
