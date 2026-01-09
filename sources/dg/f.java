package dg;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.b0;
import androidx.fragment.app.w;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import com.lufick.globalappsmodule.R$string;
import com.vungle.ads.internal.presenter.i;
import java.util.ArrayList;
import java.util.List;
/* compiled from: AbstractCustomThemeActivity.java */
/* loaded from: classes4.dex */
public abstract class f extends com.lufick.globalappsmodule.theme.a {

    /* renamed from: g */
    private static int f41449g = 1;

    /* renamed from: a */
    Activity f41450a;

    /* renamed from: b */
    Toolbar f41451b;

    /* renamed from: c */
    public fg.b f41452c;

    /* renamed from: d */
    eg.d f41453d;

    /* renamed from: e */
    boolean f41454e;

    /* renamed from: f */
    public SwitchCompat f41455f;

    /* compiled from: AbstractCustomThemeActivity.java */
    /* loaded from: classes4.dex */
    public class a implements DialogInterface.OnClickListener {
        a() {
            f.this = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            f.this.f41455f.setChecked(false);
            dialogInterface.cancel();
        }
    }

    /* compiled from: AbstractCustomThemeActivity.java */
    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {
        b() {
            f.this = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            f fVar = f.this;
            fVar.setSystemDefaultTheme(fVar.getResources().getConfiguration());
        }
    }

    /* compiled from: AbstractCustomThemeActivity.java */
    /* loaded from: classes4.dex */
    public class c implements View.OnClickListener {
        c() {
            f.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f.this.finish();
        }
    }

    /* compiled from: AbstractCustomThemeActivity.java */
    /* loaded from: classes4.dex */
    public class e extends b0 {

        /* renamed from: m */
        private final List<Fragment> f41460m;

        /* renamed from: n */
        private final List<String> f41461n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(w wVar) {
            super(wVar);
            f.this = r1;
            this.f41460m = new ArrayList();
            this.f41461n = new ArrayList();
        }

        @Override // androidx.fragment.app.b0
        public Fragment a(int i10) {
            return this.f41460m.get(i10);
        }

        public void d(Fragment fragment, String str) {
            this.f41460m.add(fragment);
            this.f41461n.add(str);
        }

        @Override // androidx.viewpager.widget.a
        public int getCount() {
            return this.f41460m.size();
        }

        @Override // androidx.viewpager.widget.a
        public CharSequence getPageTitle(int i10) {
            return this.f41461n.get(i10);
        }
    }

    private void U() {
        this.f41450a = this;
        SwitchCompat switchCompat = (SwitchCompat) findViewById(R$id.system_theme_switch);
        this.f41455f = switchCompat;
        switchCompat.setChecked(W());
        this.f41455f.setOnCheckedChangeListener(new dg.a());
        this.f41455f.setOnClickListener(new dg.b(this));
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        this.f41451b = toolbar;
        toolbar.setTitle("");
        setSupportActionBar(this.f41451b);
        this.f41451b.setTitle(R$string.theme);
        getSupportActionBar().s(true);
        this.f41451b.setNavigationOnClickListener(new c());
        ViewPager viewPager = (ViewPager) findViewById(R$id.viewpager);
        e eVar = new e(getSupportFragmentManager());
        eVar.d(new eg.b(), bg.f.c(R$string.free_templates));
        eg.d dVar = new eg.d();
        this.f41453d = dVar;
        eVar.d(dVar, bg.f.c(R$string.premium_theme));
        viewPager.setAdapter(eVar);
        ((TabLayout) findViewById(R$id.tabs)).setupWithViewPager(viewPager);
        viewPager.c(new d());
        viewPager.setCurrentItem(f41449g);
    }

    public static boolean V(String str) {
        if (!str.toLowerCase().contains("_dark") && !str.toLowerCase().contains("_black")) {
            return false;
        }
        return true;
    }

    public static boolean W() {
        return vf.a.c().d("system_theme_key", false);
    }

    public static /* synthetic */ void Z(CompoundButton compoundButton, boolean z10) {
        vf.a.c().g("system_theme_key", z10);
    }

    public /* synthetic */ void a0() {
        resetTheme("Theme_4389_Light");
    }

    public /* synthetic */ void b0(View view) {
        if (W()) {
            new bb.b(this).u("Note").i("By enabling System theme the theme will change according to System, if you want to continue press OK").q("ok", new b()).d(false).l(i.CLOSE, new a()).w();
        } else {
            new Handler(Looper.myLooper()).postDelayed(new dg.e(this), 250L);
        }
    }

    public /* synthetic */ void c0(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        g0();
    }

    public /* synthetic */ void d0(fg.b bVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        f0(bVar);
    }

    public void R(fg.b bVar) {
        if (bVar != null) {
            this.f41452c = bVar;
            vf.a.c().h(com.lufick.globalappsmodule.theme.a.LAST_SELECTED_THEME_TEMPLATE, bVar.f42603a);
            com.lufick.globalappsmodule.theme.c.b(this.f41450a);
        }
    }

    public abstract boolean S();

    public abstract boolean T();

    public boolean X(fg.b bVar) {
        return vf.a.c().c("REWARDED_THEME_" + bVar.f42603a);
    }

    public boolean Y(fg.b bVar) {
        if (bVar == null) {
            return false;
        }
        if (!vf.a.c().c("TEST_ENABLE_PAID_THEME") && !X(bVar) && !vf.a.c().d(com.lufick.globalappsmodule.theme.a.PREMIUM_THEME_PAID_CHECK, false) && !vf.a.c().d(com.lufick.globalappsmodule.theme.a.VIP_PAID_THEME_CHECK, false) && !T()) {
            return false;
        }
        return true;
    }

    public void e0(fg.b bVar) {
        boolean z10;
        SwitchCompat switchCompat;
        if (Y(bVar)) {
            if (V(bVar.f42605c) == V(com.lufick.globalappsmodule.theme.a.getCurrentThemeColorScheme().f42605c)) {
                z10 = true;
            } else {
                z10 = false;
            }
            R(bVar);
            if (W() && (switchCompat = this.f41455f) != null && !z10) {
                switchCompat.setChecked(false);
                return;
            }
            return;
        }
        h0(bVar);
    }

    public void f0(fg.b bVar) {
        Toast.makeText(this, "Preview", 0).show();
    }

    public abstract void g0();

    public void h0(fg.b bVar) {
        bb.b bVar2 = new bb.b(this);
        bVar2.u(bg.f.c(R$string.premium_theme));
        bVar2.i(bg.f.c(R$string.do_you_Want_to_buy_theme));
        bVar2.p(R$string.buy_now, new dg.c(this));
        bVar2.l(bg.f.c(R$string.preview), new dg.d(this, bVar));
        bVar2.a().show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_custom_theme);
        U();
        this.f41454e = S();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            if (this.f41454e != S()) {
                eg.d dVar = this.f41453d;
                if (dVar != null) {
                    dVar.u();
                }
                this.f41454e = S();
            }
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    @Override // com.lufick.globalappsmodule.theme.a
    public void setThemeStyles() {
        super.setThemeStyles();
    }

    /* compiled from: AbstractCustomThemeActivity.java */
    /* loaded from: classes4.dex */
    public class d implements ViewPager.j {
        d() {
            f.this = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i10) {
            int unused = f.f41449g = i10;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
