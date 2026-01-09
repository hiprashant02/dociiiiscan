package r5;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
/* compiled from: ServerBannerInfoLayout.java */
/* loaded from: classes2.dex */
public class t extends RelativeLayout implements u5.a {

    /* renamed from: j */
    public static boolean f51780j = false;

    /* renamed from: a */
    private String f51781a;

    /* renamed from: b */
    Context f51782b;

    /* renamed from: c */
    ViewPager2 f51783c;

    /* renamed from: d */
    IconicsImageView f51784d;

    /* renamed from: e */
    int f51785e;

    /* renamed from: f */
    u4 f51786f;

    /* renamed from: g */
    Timer f51787g;

    /* renamed from: h */
    l f51788h;

    /* renamed from: i */
    ug.a<b> f51789i;

    /* compiled from: ServerBannerInfoLayout.java */
    /* loaded from: classes2.dex */
    public class a extends TimerTask {

        /* renamed from: a */
        final /* synthetic */ Handler f51790a;

        /* renamed from: b */
        final /* synthetic */ Runnable f51791b;

        a(Handler handler, Runnable runnable) {
            t.this = r1;
            this.f51790a = handler;
            this.f51791b = runnable;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f51790a.post(this.f51791b);
        }
    }

    public t(Context context, AttributeSet attributeSet, int i10, l lVar) {
        super(context, attributeSet, i10);
        int i11;
        int i12;
        this.f51781a = "BB_GAME";
        this.f51785e = 0;
        try {
            this.f51782b = context;
            if (lVar == null || TextUtils.isEmpty(lVar.f51740f) || TextUtils.isEmpty(lVar.f51738d)) {
                return;
            }
            this.f51788h = lVar;
            this.f51781a = lVar.f51740f;
            this.f51786f = com.cv.lufick.common.helper.c.d().f();
            View inflate = View.inflate(context, R.layout.game_info_layout, this);
            RelativeLayout relativeLayout = (RelativeLayout) inflate.findViewById(R.id.products_detail_banner);
            vf.c.m(relativeLayout, lVar.L);
            if (lVar.f51753s) {
                int[] iArr = lVar.C;
                if (iArr != null && iArr.length > 1 && (i11 = iArr[0]) > 0 && (i12 = iArr[1]) > 0) {
                    M(relativeLayout, i12 / i11);
                }
            } else {
                int i13 = lVar.f51747m;
                if (i13 > 0) {
                    L(relativeLayout, i13);
                }
            }
            this.f51789i = new ug.a<>();
            ViewPager2 viewPager2 = (ViewPager2) inflate.findViewById(R.id.banner_viewPager);
            this.f51783c = viewPager2;
            viewPager2.setAdapter(this.f51789i);
            IconicsImageView iconicsImageView = (IconicsImageView) inflate.findViewById(R.id.close_icon1);
            this.f51784d = iconicsImageView;
            if (lVar.f51755u) {
                iconicsImageView.setVisibility(0);
                f fVar = lVar.F;
                if (fVar != null) {
                    if (!TextUtils.isEmpty(fVar.f51724a)) {
                        this.f51784d.setBackgroundTintList(ColorStateList.valueOf(n(lVar.F.f51724a, -16777216)));
                    }
                    dh.c L = k2.q(CommunityMaterial.Icon.cmd_close).k(n(lVar.F.f51726c, -1)).L(Math.max(15, lVar.F.f51725b));
                    int i14 = lVar.F.f51727d;
                    if (i14 > 0) {
                        L.D(i14);
                    }
                    this.f51784d.setIcon(L);
                    vf.c.m(this.f51784d, lVar.F.f51728e);
                }
            } else {
                iconicsImageView.setVisibility(8);
            }
            ArrayList<b> arrayList = new ArrayList<>();
            if (TextUtils.equals(lVar.f51738d, "BlasterBladeGameInfoLayoutV2")) {
                arrayList = z(lVar);
            } else if (TextUtils.equals(lVar.f51738d, "AppInfoLayout")) {
                arrayList = s(lVar);
            } else if (TextUtils.equals(lVar.f51738d, "AppInfoLayout2")) {
                arrayList = p(lVar);
            } else if (TextUtils.equals(lVar.f51738d, "AppInfoLayout3")) {
                arrayList = q(lVar);
            } else if (TextUtils.equals(lVar.f51738d, "AppInfoLayout4")) {
                arrayList = r(lVar);
            } else if (TextUtils.equals(lVar.f51738d, "OfferInfoLayoutV2")) {
                arrayList = w(lVar);
            } else if (TextUtils.equals(lVar.f51738d, "IosAppInfoLayout")) {
                arrayList = v(lVar);
            } else if (TextUtils.equals(lVar.f51738d, "IosAppInfoLayout2")) {
                arrayList = t(lVar);
            } else if (TextUtils.equals(lVar.f51738d, "IosAppInfoLayout3")) {
                arrayList = u(lVar);
            } else if (TextUtils.equals(lVar.f51738d, "TextBannerLayout")) {
                arrayList = x(lVar);
            }
            this.f51789i.C0(arrayList);
            this.f51789i.q0(new q(this, lVar));
            this.f51789i.u0(new r(this));
            this.f51784d.setOnClickListener(new s(this, lVar));
            DotsIndicator dotsIndicator = (DotsIndicator) findViewById(R.id.dots_indicator);
            if (lVar.f51751q && lVar.f51752r && lVar.J.length > 1) {
                dotsIndicator.setVisibility(0);
                dotsIndicator.g(this.f51783c);
            } else {
                dotsIndicator.setVisibility(8);
            }
            this.f51783c.requestLayout();
            if (arrayList.size() == 0) {
                setVisibility(8);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
            setVisibility(8);
        }
    }

    private void A(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f51782b.startActivity(new Intent(this.f51782b, Class.forName(str)));
        } catch (Exception unused) {
        }
    }

    private static boolean D(l lVar) {
        String[] strArr = lVar.D;
        if (strArr == null || strArr.length <= 0) {
            return true;
        }
        boolean z10 = true;
        for (String str : strArr) {
            if (TextUtils.equals(str, "yearly")) {
                z10 = com.cv.lufick.common.helper.c.d().f().d("com.cv.docscanner.yearly_11_11_20", false);
                if (z10) {
                    break;
                }
            } else if (TextUtils.equals(str, "quarterly")) {
                z10 = com.cv.lufick.common.helper.c.d().f().d("com.cv.docscanner.quarterly_11_11_20", false);
                if (z10) {
                    break;
                }
            } else if (TextUtils.equals(str, "lifetime")) {
                if (!com.cv.lufick.common.helper.c.d().f().d("com.cv.proversion", false) && !com.cv.lufick.common.helper.c.d().f().d("com.cv.large_amount", false) && !com.cv.lufick.common.helper.c.d().f().d("IS_DONATED", false)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    break;
                }
            } else {
                if (TextUtils.equals(str, "free") && (!l5.c.b())) {
                    break;
                }
            }
        }
        return z10;
    }

    public static boolean E(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.equals(str, "BlasterBladeGameInfoLayoutV2") && !TextUtils.equals(str, "AppInfoLayout") && !TextUtils.equals(str, "OfferInfoLayoutV2") && !TextUtils.equals(str, "AppInfoLayout3") && !TextUtils.equals(str, "AppInfoLayout4") && !TextUtils.equals(str, "IosAppInfoLayout") && !TextUtils.equals(str, "IosAppInfoLayout2") && !TextUtils.equals(str, "IosAppInfoLayout3") && !TextUtils.equals(str, "TextBannerLayout") && !TextUtils.equals(str, "AppInfoLayout2")) {
            return false;
        }
        return true;
    }

    public /* synthetic */ boolean F(l lVar, View view, sg.c cVar, b bVar, int i10) {
        B(lVar);
        return false;
    }

    public /* synthetic */ boolean G(View view, MotionEvent motionEvent, sg.c cVar, b bVar, int i10) {
        Q();
        return false;
    }

    public /* synthetic */ void H(l lVar, View view) {
        C(lVar);
    }

    public /* synthetic */ void I(int i10) {
        if (this.f51785e == i10) {
            this.f51785e = 0;
        }
        try {
            ViewPager2 viewPager2 = this.f51783c;
            if (viewPager2 != null) {
                int i11 = this.f51785e;
                this.f51785e = i11 + 1;
                viewPager2.j(i11, true);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static String J(String str) {
        return str + "_NEVER_REMIND";
    }

    private void K(l lVar) {
        n nVar;
        int currentItem = this.f51783c.getCurrentItem();
        n[] nVarArr = this.f51788h.J;
        if (nVarArr != null && w4.T0(nVarArr, currentItem)) {
            nVar = this.f51788h.J[currentItem];
        } else {
            nVar = null;
        }
        if (nVar != null && !TextUtils.isEmpty(nVar.f51772l)) {
            w4.j1(this.f51788h.J[currentItem].f51772l);
        } else if (!TextUtils.isEmpty(this.f51788h.f51741g)) {
            w4.j1(this.f51788h.f51741g);
        }
        if (nVar != null && TextUtils.equals(nVar.f51770j, "URL") && !TextUtils.isEmpty(nVar.f51771k)) {
            i5.c.g(this.f51782b, this.f51788h.J[currentItem].f51771k);
        } else if (nVar != null && TextUtils.equals(nVar.f51770j, "START_ACTIVITY") && !TextUtils.isEmpty(nVar.f51771k)) {
            A(this.f51788h.J[currentItem].f51771k);
        } else if (TextUtils.equals(lVar.f51736b, "URL") && !TextUtils.isEmpty(lVar.f51737c)) {
            i5.c.g(this.f51782b, lVar.f51737c);
        } else if (TextUtils.equals(lVar.f51736b, "START_ACTIVITY") && !TextUtils.isEmpty(lVar.f51737c)) {
            A(lVar.f51737c);
        }
    }

    private void L(View view, int i10) {
        if (view == null) {
            return;
        }
        try {
            w4.Q0().getDefaultDisplay().getMetrics(new DisplayMetrics());
            int c10 = q3.c(i10) + q3.c(4);
            if (c10 == 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = c10;
            view.setLayoutParams(layoutParams);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void M(View view, float f10) {
        if (view == null) {
            return;
        }
        try {
            Display defaultDisplay = w4.Q0().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int min = Math.min(((int) ((displayMetrics.widthPixels - q3.c(16)) * f10)) + q3.c(4), q3.c(300));
            if (min == 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = min;
            view.setLayoutParams(layoutParams);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static boolean O(l lVar) {
        if (lVar == null) {
            return false;
        }
        try {
            if (!E(lVar.f51738d)) {
                return false;
            }
            String str = lVar.f51740f;
            u4 f10 = com.cv.lufick.common.helper.c.d().f();
            if (lVar.f51760z && f10.d("SHOW_ALL_SERVER_BANNER", false)) {
                return true;
            }
            if (TextUtils.isEmpty(lVar.f51740f) || lVar.f51743i <= 0) {
                return false;
            }
            n[] nVarArr = lVar.J;
            if ((nVarArr != null && nVarArr.length <= 0) || !lVar.f51757w) {
                return false;
            }
            if ((lVar.f51758x && !f10.d("SHOW_ALL_SERVER_BANNER", false)) || f10.e("SIZE_OF_ROOT_DOCUMENT_COUNT") + f10.e("SIZE_OF_ROOT_FOLDER_COUNT") < lVar.f51749o || 70180 < lVar.f51748n) {
                return false;
            }
            if ((lVar.f51750p && !vf.c.j()) || !R(lVar) || !D(lVar)) {
                return false;
            }
            if (!lVar.f51756v && f51780j) {
                return false;
            }
            long h10 = f10.h(o(str), 0L);
            if (f10.d(J(str), false)) {
                return false;
            }
            int f11 = f10.f(P(str), 1);
            if (f11 < lVar.f51744j) {
                if (f10.d("SKIP_TIME_INTERVAL", false) || TimeUnit.MILLISECONDS.toHours(System.currentTimeMillis() - h10) >= lVar.f51745k) {
                    f10.l(P(str), f11 + 1);
                    f10.n(o(str), System.currentTimeMillis());
                }
                return false;
            }
            int f12 = f10.f(m(str), 0);
            if (!i(f10, str, lVar) || !e(f10, str, lVar)) {
                return false;
            }
            if (f12 > lVar.f51743i) {
                f10.k(J(str), true);
                return false;
            }
            if (f10.d("SKIP_TIME_INTERVAL", false) || TimeUnit.MILLISECONDS.toHours(System.currentTimeMillis() - h10) >= lVar.f51745k) {
                f10.l(m(str), f12 + 1);
                f10.n(o(str), System.currentTimeMillis());
            }
            return true;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public static String P(String str) {
        return "preference" + m(str);
    }

    private static boolean R(l lVar) {
        if (!TextUtils.isEmpty(lVar.f51736b) && !TextUtils.isEmpty(lVar.f51737c)) {
            return true;
        }
        return false;
    }

    private static boolean e(u4 u4Var, String str, l lVar) {
        long days;
        int f10 = u4Var.f(f(str), 0);
        if (f10 == 0) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis() - u4Var.h(g(str), 0L);
        if (u4Var.d("SKIP_TIME_INTERVAL", false)) {
            days = u4Var.f(h(str), 0);
            u4Var.l(h(str), (int) (1 + days));
        } else {
            days = TimeUnit.MILLISECONDS.toDays(currentTimeMillis);
        }
        int i10 = f10 - 1;
        int[] iArr = lVar.B;
        if (iArr == null || i10 >= iArr.length || days < iArr[i10]) {
            return false;
        }
        return true;
    }

    public static String f(String str) {
        return str + "_CLICK_COUNTER_KEY";
    }

    public static String g(String str) {
        return str + "CLICK_TIME_KEY";
    }

    public static String h(String str) {
        return str + "_CLICK_TIME_TESTING_KEY";
    }

    private static boolean i(u4 u4Var, String str, l lVar) {
        long days;
        int f10 = u4Var.f(j(str), 0);
        if (f10 == 0) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis() - u4Var.h(k(str), 0L);
        if (u4Var.d("SKIP_TIME_INTERVAL", false)) {
            days = u4Var.f(l(str), 0);
            u4Var.l(l(str), (int) (1 + days));
        } else {
            days = TimeUnit.MILLISECONDS.toDays(currentTimeMillis);
        }
        int i10 = f10 - 1;
        int[] iArr = lVar.A;
        if (iArr == null || i10 >= iArr.length || days < iArr[i10]) {
            return false;
        }
        return true;
    }

    public static String j(String str) {
        return str + "CLOSE_COUNTER";
    }

    public static String k(String str) {
        return str + "CLOSE_TIME_KEY";
    }

    public static String l(String str) {
        return str + "_CLOSE_TIME_TESTING_KEY";
    }

    public static String m(String str) {
        return str + "_COUNTER";
    }

    public static int n(String str, int i10) {
        try {
            if (TextUtils.isEmpty(str)) {
                return i10;
            }
            return Color.parseColor(str);
        } catch (Throwable unused) {
            return i10;
        }
    }

    public static String o(String str) {
        return str + "_LAST_DISPLAY_TIME";
    }

    private ArrayList<b> p(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new c(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    private ArrayList<b> q(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new d(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    private ArrayList<b> r(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new e(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    private ArrayList<b> s(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new b(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    private ArrayList<b> t(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new i(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    private ArrayList<b> u(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new j(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    private ArrayList<b> v(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new k(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    private ArrayList<b> w(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new m(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    private ArrayList<b> x(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new o(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    public static int y(String str) {
        str.hashCode();
        if (!str.equals("LEFT")) {
            if (!str.equals("RIGHT")) {
                return 1;
            }
            return 5;
        }
        return 3;
    }

    private ArrayList<b> z(l lVar) {
        n[] nVarArr;
        ArrayList<b> arrayList = new ArrayList<>();
        if (lVar != null && (nVarArr = lVar.J) != null && nVarArr.length > 0) {
            for (n nVar : nVarArr) {
                if (nVar != null) {
                    arrayList.add(new h(this.f51782b, this, lVar, nVar));
                }
            }
        }
        return arrayList;
    }

    public void B(l lVar) {
        Q();
        if (lVar.f51759y) {
            setVisibility(8);
            int f10 = this.f51786f.f(f(this.f51781a), 0);
            if (f10 < lVar.B.length) {
                this.f51786f.n(g(this.f51781a), System.currentTimeMillis());
                this.f51786f.l(f(this.f51781a), f10 + 1);
                this.f51786f.l(h(this.f51781a), 0);
            } else {
                this.f51786f.k(J(this.f51781a), true);
            }
        }
        K(lVar);
    }

    public void C(l lVar) {
        Q();
        setVisibility(8);
        this.f51786f.l(j(this.f51781a), this.f51786f.f(j(this.f51781a), 0) + 1);
        this.f51786f.n(k(this.f51781a), System.currentTimeMillis());
        this.f51786f.l(l(this.f51781a), 0);
        if (!TextUtils.isEmpty(lVar.f51742h)) {
            w4.j1(lVar.f51742h);
        }
        if (lVar.f51754t && l5.c.b()) {
            this.f51786f.k(J(this.f51781a), true);
        }
    }

    public void N() {
        l lVar = this.f51788h;
        if (lVar != null && lVar.f51752r) {
            int H0 = this.f51789i.H0();
            Handler handler = new Handler();
            p pVar = new p(this, H0);
            Q();
            if (this.f51787g == null) {
                Timer timer = new Timer();
                this.f51787g = timer;
                timer.schedule(new a(handler, pVar), 1500L, this.f51788h.f51746l);
            }
        }
    }

    public void Q() {
        Timer timer;
        if (this.f51788h.f51752r && (timer = this.f51787g) != null) {
            timer.cancel();
            this.f51787g = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            N();
        } catch (Exception unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Q();
    }

    @Override // u5.a
    public void onPause() {
        Q();
    }

    @Override // u5.a
    public void onResume() {
        try {
            N();
        } catch (Exception unused) {
        }
    }
}
