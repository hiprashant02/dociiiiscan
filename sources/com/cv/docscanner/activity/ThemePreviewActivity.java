package com.cv.docscanner.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import bg.f;
import com.cv.docscanner.R;
import com.cv.docscanner.common.h;
import com.cv.lufick.common.enums.DateTimeFormatEnum;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.e;
import com.cv.lufick.common.model.q;
import com.google.android.material.card.MaterialCardView;
import com.google.api.client.util.IOUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import r4.t7;
import r4.u7;
import r4.v7;
import s4.g;
/* loaded from: classes.dex */
public class ThemePreviewActivity extends d {

    /* renamed from: a */
    public Toolbar f11463a;

    /* renamed from: b */
    RecyclerView f11464b;

    /* renamed from: c */
    ug.a f11465c;

    /* renamed from: d */
    h6.a f11466d;

    /* renamed from: e */
    Activity f11467e;

    /* renamed from: f */
    MaterialCardView f11468f;

    /* renamed from: g */
    MaterialCardView f11469g;

    /* renamed from: h */
    TextView f11470h;

    /* renamed from: i */
    TextView f11471i;

    /* renamed from: j */
    View f11472j;

    /* renamed from: k */
    View f11473k;

    /* renamed from: l */
    DateTimeFormatEnum f11474l;

    /* renamed from: m */
    String f11475m;

    private List<e> P() {
        ArrayList arrayList = new ArrayList();
        e eVar = new e();
        eVar.G("Demo Preview Name 1");
        eVar.C(w4.T());
        arrayList.add(eVar);
        e eVar2 = new e();
        eVar2.G("Demo Preview Name 2");
        eVar2.C(w4.T());
        arrayList.add(eVar2);
        return arrayList;
    }

    private List<q> Q() {
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList();
            InputStream open = this.f11467e.getResources().getAssets().open("doc_demo.jpg");
            File R = w4.R(w4.I0());
            FileOutputStream fileOutputStream = new FileOutputStream(R);
            IOUtils.copy(open, fileOutputStream);
            open.close();
            fileOutputStream.close();
            arrayList2.add(R.getAbsolutePath());
            q h10 = h6.a.h("HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
            h10.g0(f.c(R.string.document_name));
            h10.P(w4.T());
            h10.R(DocumentCategoryEnum.SCANNED_DOCUMENT_CATEGORY);
            h10.k0(arrayList2);
            arrayList.add(h10);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return arrayList;
    }

    private void R() {
        this.f11467e = this;
        this.f11463a = (Toolbar) findViewById(R.id.toolbar);
        this.f11464b = (RecyclerView) findViewById(R.id.recycler_view);
        this.f11468f = (MaterialCardView) findViewById(R.id.short_format_btn);
        this.f11469g = (MaterialCardView) findViewById(R.id.long_format_btn);
        this.f11470h = (TextView) findViewById(R.id.short_format_tv);
        this.f11471i = (TextView) findViewById(R.id.long_format_tv);
        this.f11472j = findViewById(R.id.fab_btn_layout);
        this.f11473k = findViewById(R.id.date_time_format_btn_layout);
        this.f11465c = new ug.a();
        this.f11474l = w4.V();
    }

    public /* synthetic */ void S(View view) {
        V(this.f11468f, this.f11470h);
        W(this.f11469g, this.f11471i);
        com.cv.lufick.common.helper.c.d().f().o(g.f52229c, DateTimeFormatEnum.SHORT.name());
        this.f11465c.T();
    }

    public /* synthetic */ void T(View view) {
        W(this.f11468f, this.f11470h);
        V(this.f11469g, this.f11471i);
        com.cv.lufick.common.helper.c.d().f().o(g.f52229c, DateTimeFormatEnum.LONG.name());
        this.f11465c.T();
    }

    public /* synthetic */ void U(View view) {
        com.cv.lufick.common.helper.c.d().f().o(g.f52229c, this.f11474l.name());
        finish();
    }

    private void V(MaterialCardView materialCardView, TextView textView) {
        materialCardView.setStrokeWidth(4);
        materialCardView.setStrokeColor(com.lufick.globalappsmodule.theme.b.f());
        textView.setTextColor(com.lufick.globalappsmodule.theme.b.f());
    }

    private void W(MaterialCardView materialCardView, TextView textView) {
        materialCardView.setStrokeWidth(1);
        materialCardView.setStrokeColor(com.lufick.globalappsmodule.theme.b.d());
        textView.setTextColor(com.lufick.globalappsmodule.theme.b.d());
    }

    private void X() {
        this.f11468f.setOnClickListener(new u7(this));
        this.f11469g.setOnClickListener(new v7(this));
    }

    private void Y() {
        if (this.f11474l == DateTimeFormatEnum.SHORT) {
            V(this.f11468f, this.f11470h);
            W(this.f11469g, this.f11471i);
            return;
        }
        W(this.f11468f, this.f11470h);
        V(this.f11469g, this.f11471i);
    }

    private void Z() {
        String str;
        if (getIntent().getBooleanExtra("for_date_time_preview", false)) {
            str = q3.e(R.string.display_preview);
            this.f11473k.setVisibility(0);
            this.f11472j.setVisibility(8);
            this.f11475m = q3.e(R.string.date_and_time_preview);
        } else {
            String e10 = q3.e(R.string.theme_preview);
            this.f11473k.setVisibility(8);
            this.f11472j.setVisibility(0);
            this.f11475m = q3.e(R.string.theme_preview);
            str = e10;
        }
        this.f11463a.setTitle(str);
        setSupportActionBar(this.f11463a);
        getSupportActionBar().s(true);
        this.f11463a.setNavigationOnClickListener(new t7(this));
    }

    public List<com.mikepenz.fastadapter.items.a> O() {
        ArrayList arrayList = new ArrayList();
        List<e> P = P();
        arrayList.add(new h(null, "Folders", P.size(), true).withSelectable(false).withEnabled(false));
        arrayList.addAll(P);
        arrayList.add(new h(null, "Documents", 1, false).withSelectable(false).withEnabled(false));
        arrayList.addAll(Q());
        r6.c.a(arrayList);
        return arrayList;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.cv.lufick.common.helper.c.d().f().o(g.f52229c, this.f11474l.name());
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        setThemeStyles();
        super.onCreate(bundle);
        com.lufick.globalappsmodule.theme.b.i(this);
        setContentView(R.layout.activity_theme_preview);
        R();
        Y();
        this.f11465c.y0(true);
        this.f11465c.C0(O());
        this.f11464b.setAdapter(this.f11465c);
        this.f11465c.z0(true);
        this.f11465c.p0(true);
        this.f11465c.x0(true);
        h6.a aVar = new h6.a(this.f11465c, this.f11464b, this, "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        this.f11466d = aVar;
        aVar.b();
        X();
        Z();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        ih.b.a(getMenuInflater(), this, R.menu.app_main_toolbar, menu);
        menu.findItem(R.id.multi_select).setVisible(false);
        menu.findItem(R.id.pdf_jpeg).setVisible(false);
        menu.findItem(R.id.view_mode_new).setVisible(false);
        menu.findItem(R.id.search_section).setVisible(true);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getItemId();
        Toast.makeText(this, this.f11475m, 0).show();
        return super.onOptionsItemSelected(menuItem);
    }

    public void setThemeStyles() {
        try {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                setTheme(extras.getInt("themeKey", com.lufick.globalappsmodule.theme.a.getCurrentThemeColorScheme().f42604b));
            }
        } catch (Throwable th2) {
            vf.b.a(th2);
        }
    }
}
