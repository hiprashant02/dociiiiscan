package com.cv.docscanner.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.qrgenratorpro.util.QRUtils;
import com.google.android.material.tabs.TabLayout;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.ArrayList;
import r4.u;
import r4.v;
import s4.h;
/* loaded from: classes.dex */
public class HelpAndFaqActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    String[] f11156a = {q3.e(R.string.help), "FAQ", q3.e(R.string.help_videos)};

    /* renamed from: b */
    public boolean f11157b = false;

    /* renamed from: c */
    ArrayList<Drawable> f11158c;

    /* renamed from: d */
    ArrayList<Drawable> f11159d;

    /* renamed from: e */
    ViewPager2 f11160e;

    /* renamed from: f */
    MenuItem f11161f;

    /* renamed from: g */
    public SearchView f11162g;

    /* renamed from: h */
    Toolbar f11163h;

    /* renamed from: i */
    TabLayout f11164i;

    /* renamed from: j */
    h f11165j;

    /* loaded from: classes.dex */
    class a extends ViewPager2.i {
        a() {
            HelpAndFaqActivity.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrolled(int i10, float f10, int i11) {
            super.onPageScrolled(i10, f10, i11);
            HelpAndFaqActivity helpAndFaqActivity = HelpAndFaqActivity.this;
            if (helpAndFaqActivity.f11157b) {
                MenuItem menuItem = helpAndFaqActivity.f11161f;
                if (menuItem != null) {
                    menuItem.collapseActionView();
                }
                HelpAndFaqActivity.this.T();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements SearchView.m {
        c() {
            HelpAndFaqActivity.this = r1;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextChange(String str) {
            if (!TextUtils.isEmpty(str)) {
                HelpAndFaqActivity helpAndFaqActivity = HelpAndFaqActivity.this;
                helpAndFaqActivity.U(helpAndFaqActivity.f11160e.getCurrentItem(), str);
                return false;
            }
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextSubmit(String str) {
            if (!TextUtils.isEmpty(str)) {
                HelpAndFaqActivity helpAndFaqActivity = HelpAndFaqActivity.this;
                helpAndFaqActivity.U(helpAndFaqActivity.f11160e.getCurrentItem(), str);
                return false;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class d implements MenuItem.OnActionExpandListener {
        d() {
            HelpAndFaqActivity.this = r1;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            HelpAndFaqActivity.this.T();
            HelpAndFaqActivity helpAndFaqActivity = HelpAndFaqActivity.this;
            helpAndFaqActivity.f11157b = false;
            helpAndFaqActivity.Y();
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            HelpAndFaqActivity helpAndFaqActivity = HelpAndFaqActivity.this;
            helpAndFaqActivity.f11157b = true;
            helpAndFaqActivity.Y();
            return true;
        }
    }

    public /* synthetic */ void S(View view) {
        finish();
    }

    public void T() {
        int currentItem = this.f11160e.getCurrentItem();
        if (currentItem != 0) {
            if (currentItem != 1) {
                if (currentItem == 2) {
                    this.f11165j.f52239f.v();
                    return;
                }
                return;
            }
            this.f11165j.f52238e.F();
            return;
        }
        this.f11165j.f52237d.E();
    }

    public void U(int i10, String str) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    this.f11165j.f52239f.s(str);
                    return;
                }
                return;
            }
            this.f11165j.f52238e.x(str);
            return;
        }
        this.f11165j.f52237d.x(str);
    }

    private void V(MenuItem menuItem) {
        this.f11162g.setOnQueryTextListener(new c());
        menuItem.setOnActionExpandListener(new d());
    }

    private void W() {
        this.f11158c = new ArrayList<>();
        this.f11159d = new ArrayList<>();
        ArrayList<Drawable> arrayList = this.f11158c;
        int i10 = com.lufick.globalappsmodule.theme.b.f30222f;
        CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_help_box;
        arrayList.add(QRUtils.getIcons(this, i10, icon2));
        ArrayList<Drawable> arrayList2 = this.f11158c;
        int i11 = com.lufick.globalappsmodule.theme.b.f30222f;
        CommunityMaterial.Icon2 icon22 = CommunityMaterial.Icon2.cmd_lightbulb_on;
        arrayList2.add(QRUtils.getIcons(this, i11, icon22));
        ArrayList<Drawable> arrayList3 = this.f11158c;
        int i12 = com.lufick.globalappsmodule.theme.b.f30222f;
        CommunityMaterial.Icon3 icon3 = CommunityMaterial.Icon3.cmd_video;
        arrayList3.add(QRUtils.getIcons(this, i12, icon3));
        this.f11159d.add(QRUtils.getIcons(this, com.lufick.globalappsmodule.theme.b.f(), icon2));
        this.f11159d.add(QRUtils.getIcons(this, com.lufick.globalappsmodule.theme.b.f(), icon22));
        this.f11159d.add(QRUtils.getIcons(this, com.lufick.globalappsmodule.theme.b.f(), icon3));
    }

    private void X() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.help_and_faq_toolbar);
        this.f11163h = toolbar;
        toolbar.setTitle(R.string.help_and_fag);
        setSupportActionBar(this.f11163h);
        if (getSupportActionBar() != null) {
            getSupportActionBar().s(true);
        }
        this.f11163h.setNavigationOnClickListener(new v(this));
    }

    public void Y() {
        if (this.f11160e.getCurrentItem() == 2) {
            this.f11165j.f52239f.f41878b.setEnabled(!this.f11157b);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f11160e.getCurrentItem() != 0) {
            this.f11160e.setCurrentItem(0);
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_help_and_faq);
        if (!vf.c.j()) {
            Toast.makeText(this, q3.e(R.string.network_not_available), 0).show();
            finish();
        }
        X();
        this.f11164i = (TabLayout) findViewById(R.id.help_and_faq_tabs);
        this.f11160e = (ViewPager2) findViewById(R.id.h_and_faq_view_pager);
        this.f11164i.setSelectedTabIndicatorColor(com.lufick.globalappsmodule.theme.b.f());
        W();
        h hVar = new h(this);
        this.f11165j = hVar;
        this.f11160e.setAdapter(hVar);
        new com.google.android.material.tabs.d(this.f11164i, this.f11160e, new u()).a();
        this.f11160e.g(new a());
        for (int i10 = 0; i10 < this.f11164i.getTabCount(); i10++) {
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this).inflate(R.layout.nav_tab, (ViewGroup) null);
            TextView textView = (TextView) linearLayout.findViewById(R.id.nav_label);
            ImageView imageView = (ImageView) linearLayout.findViewById(R.id.nav_icon);
            textView.setText(this.f11156a[i10]);
            if (i10 == 0) {
                textView.setTextColor(com.lufick.globalappsmodule.theme.b.f());
                imageView.setImageDrawable(this.f11159d.get(i10));
            } else {
                textView.setTextColor(com.lufick.globalappsmodule.theme.b.f30222f);
                imageView.setImageDrawable(this.f11158c.get(i10));
            }
            if (this.f11164i.B(i10) != null) {
                this.f11164i.B(i10).o(linearLayout);
            }
        }
        this.f11164i.h(new b());
        this.f11160e.setCurrentItem(getIntent().getIntExtra("OPEN_TAB_INDEX_INTENT_KEY", 0));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.b(getMenuInflater(), this, R.menu.search_menu, menu, true);
        MenuItem findItem = menu.findItem(R.id.action_search);
        this.f11161f = findItem;
        this.f11162g = (SearchView) findItem.getActionView();
        V(this.f11161f);
        return super.onCreateOptionsMenu(menu);
    }

    /* loaded from: classes.dex */
    class b implements TabLayout.d {
        b() {
            HelpAndFaqActivity.this = r1;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabSelected(TabLayout.g gVar) {
            View e10 = gVar.e();
            if (e10 != null) {
                MenuItem menuItem = HelpAndFaqActivity.this.f11161f;
                if (menuItem != null) {
                    menuItem.collapseActionView();
                }
                ((TextView) e10.findViewById(R.id.nav_label)).setTextColor(com.lufick.globalappsmodule.theme.b.f());
                ((ImageView) e10.findViewById(R.id.nav_icon)).setImageDrawable(HelpAndFaqActivity.this.f11159d.get(gVar.g()));
                HelpAndFaqActivity.this.T();
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabUnselected(TabLayout.g gVar) {
            View e10 = gVar.e();
            if (e10 != null) {
                ((TextView) e10.findViewById(R.id.nav_label)).setTextColor(com.lufick.globalappsmodule.theme.b.f30222f);
                ((ImageView) e10.findViewById(R.id.nav_icon)).setImageDrawable(HelpAndFaqActivity.this.f11158c.get(gVar.g()));
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabReselected(TabLayout.g gVar) {
        }
    }

    public static /* synthetic */ void R(TabLayout.g gVar, int i10) {
    }
}
