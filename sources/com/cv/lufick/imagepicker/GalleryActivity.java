package com.cv.lufick.imagepicker;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.afollestad.dragselectrecyclerview.Mode;
import com.cv.docscanner.R;
import com.cv.lufick.common.activity.b;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.b8;
import g5.ha;
import g5.ka;
import h8.c;
import h8.d;
import i8.f;
import i8.h;
import j8.b;
import java.util.ArrayList;
import java.util.Iterator;
import m2.e;
/* loaded from: classes2.dex */
public class GalleryActivity extends b implements b.a, View.OnClickListener, n2.a {

    /* renamed from: s */
    public static final String f14958s = GalleryActivity.class.getPackage().getName() + ".extra.SELECTION";

    /* renamed from: a */
    Toolbar f14959a;

    /* renamed from: b */
    View f14960b;

    /* renamed from: c */
    View f14961c;

    /* renamed from: d */
    public TextView f14962d;

    /* renamed from: f */
    private j8.b f14964f;

    /* renamed from: g */
    i8.a f14965g;

    /* renamed from: h */
    f f14966h;

    /* renamed from: i */
    h f14967i;

    /* renamed from: j */
    RecyclerView f14968j;

    /* renamed from: k */
    RecyclerView f14969k;

    /* renamed from: l */
    RecyclerView f14970l;

    /* renamed from: m */
    Cursor f14971m;

    /* renamed from: n */
    SharedPreferences f14972n;

    /* renamed from: o */
    int f14973o;

    /* renamed from: q */
    Activity f14975q;

    /* renamed from: r */
    public n2.b f14976r;

    /* renamed from: e */
    public ArrayList<Uri> f14963e = new ArrayList<>();

    /* renamed from: p */
    long f14974p = 0;

    /* loaded from: classes2.dex */
    class a implements b8 {
        a() {
            GalleryActivity.this = r1;
        }

        @Override // g5.b8
        public void a() {
            GalleryActivity.this.f0();
        }
    }

    private void Q(Bundle bundle) {
        try {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("SELECTED_IMAGE_PATH_LIST");
            if (stringArrayList != null && stringArrayList.size() > 0) {
                Iterator<String> it2 = stringArrayList.iterator();
                while (it2.hasNext()) {
                    this.f14963e.add(Uri.parse(it2.next()));
                }
                this.f14967i.notifyDataSetChanged();
            }
            if (this.f14963e.size() > 0) {
                int size = this.f14963e.size();
                TextView textView = this.f14962d;
                textView.setText("" + size);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static int T() {
        int i10;
        try {
            i10 = Z(w4.A0() - 100) / 160;
        } catch (Exception e10) {
            o6.a.h(e10);
            i10 = 0;
        }
        return Math.max(i10, 3);
    }

    private e<ArrayList<Uri>> U() {
        return e.d(new d(this));
    }

    public /* synthetic */ ArrayList V() {
        ArrayList arrayList = new ArrayList();
        Iterator<Uri> it2 = this.f14963e.iterator();
        while (it2.hasNext()) {
            Uri next = it2.next();
            if (w4.e(next, this, null)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public /* synthetic */ Object W(e eVar) {
        ka.a(this.f14961c);
        if (!eVar.m()) {
            ArrayList arrayList = (ArrayList) eVar.j();
            if (arrayList != null && arrayList.size() != 0) {
                Intent intent = new Intent();
                intent.putExtra(f14958s, arrayList);
                setResult(-1, intent);
                finish();
                return null;
            }
            Toast.makeText(this, q3.e(R.string.please_select_at_least_one_image), 0).show();
            return null;
        }
        Toast.makeText(this.f14975q, o6.a.h(eVar.i()), 0).show();
        return null;
    }

    public /* synthetic */ void X(View view) {
        ka.b(this.f14961c);
        U().g(new c(this), e.f48664k);
    }

    private static int Z(int i10) {
        return Math.round(i10 / (com.cv.lufick.common.helper.c.d().getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    private void c0() {
        this.f14969k.setLayoutManager(new GridLayoutManager(this, T()));
        this.f14969k.setItemAnimator(new g());
    }

    private void e0() {
        Intent intent = new Intent();
        intent.putExtra(f14958s, this.f14963e);
        setResult(-1, intent);
        e0.J(this.f14963e);
        finish();
    }

    public void f0() {
        this.f14964f.e(this, this);
        this.f14964f.c();
        if (i8.a.f44984h <= 0) {
            Y(0L);
        }
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        this.f14975q.finish();
    }

    public void S(Uri uri, boolean z10) {
        if (this.f14963e.size() < this.f14973o) {
            this.f14963e.add(uri);
            this.f14967i.notifyItemInserted(this.f14963e.size());
            if (z10) {
                this.f14970l.C1(this.f14963e.size() - 1);
            } else {
                this.f14970l.t1(this.f14963e.size() - 1);
            }
            int size = this.f14963e.size();
            TextView textView = this.f14962d;
            textView.setText("" + size);
            return;
        }
        Toast.makeText(this, q3.e(R.string.max_selection_reached), 0).show();
    }

    public void Y(long j10) {
        this.f14964f.d(j10);
        this.f14974p = j10;
    }

    public void a0() {
        f fVar = this.f14966h;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // j8.b.a
    public void b(Cursor cursor) {
        if (cursor != null) {
            this.f14965g.o(cursor);
        }
        try {
            int i10 = i8.a.f44984h;
            if (i10 > 0 && i10 < this.f14965g.getItemCount()) {
                Y(this.f14965g.j(i8.a.f44984h));
                this.f14968j.t1(i8.a.f44984h);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public boolean b0(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            int indexOf = this.f14963e.indexOf(uri);
            if (indexOf >= 0) {
                this.f14963e.remove(indexOf);
                this.f14967i.notifyItemRemoved(indexOf);
                int size = this.f14963e.size();
                TextView textView = this.f14962d;
                textView.setText("" + size);
                return true;
            }
        } catch (Exception e10) {
            Toast.makeText(this, o6.a.h(e10), 0).show();
        }
        return false;
    }

    @Override // n2.a
    public boolean d(int i10) {
        return true;
    }

    public void d0() {
        Toolbar toolbar;
        try {
            String e10 = q3.e(R.string.gallery);
            if (!TextUtils.isEmpty(e10) && (toolbar = this.f14959a) != null) {
                toolbar.setTitle(e10 + "");
            }
        } catch (Exception e11) {
            o6.a.h(e11);
        }
    }

    @Override // j8.b.a
    public void i(Cursor cursor) {
        if (cursor != null) {
            this.f14966h.n(cursor);
        }
    }

    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && i10 == 1) {
            try {
                this.f14963e.addAll(ha.e(intent));
                e0();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_gallery);
        this.f14975q = this;
        this.f14973o = getIntent().getIntExtra("MAX_IMAGE_SELECTION", 1000);
        this.f14972n = PreferenceManager.getDefaultSharedPreferences(this);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f14959a = toolbar;
        toolbar.setTitle("");
        setSupportActionBar(this.f14959a);
        this.f14959a.setNavigationIcon(k2.j(CommunityMaterial.Icon.cmd_close).D(3));
        d0();
        this.f14959a.setNavigationOnClickListener(new h8.a(this));
        this.f14962d = (TextView) findViewById(R.id.numImages);
        this.f14964f = new j8.b();
        this.f14965g = new i8.a(this, this.f14971m);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.Bucket_list);
        this.f14968j = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f14968j.setAdapter(this.f14965g);
        this.f14966h = new f(this, this.f14971m);
        this.f14969k = (RecyclerView) findViewById(R.id.BucketImage_list);
        c0();
        this.f14969k.setAdapter(this.f14966h);
        this.f14967i = new h(this, this.f14963e);
        this.f14970l = (RecyclerView) findViewById(R.id.selectedImagesList);
        this.f14970l.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.f14970l.setAdapter(this.f14967i);
        this.f14960b = findViewById(R.id.btnSelected);
        this.f14961c = findViewById(R.id.loading_progress_layout);
        this.f14960b.setOnClickListener(new h8.b(this));
        n2.b b10 = n2.b.f49022w.b(this.f14975q, this, null);
        this.f14976r = b10;
        b10.m(Mode.RANGE);
        try {
            this.f14969k.k(this.f14976r);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        getPermissionHelper().f43117c = true;
        getPermissionHelper().e(new a(), true);
        if (bundle != null) {
            Q(bundle);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.a(getMenuInflater(), this, R.menu.gallery_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14964f.f();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.system_gallery) {
            int d10 = ha.d();
            if (!ha.i() && d10 < 2) {
                com.cv.lufick.common.helper.c.d().f().l(ha.f43137b, d10 + 1);
            }
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<Uri> it2 = this.f14963e.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().toString());
        }
        bundle.putStringArrayList("SELECTED_IMAGE_PATH_LIST", arrayList);
    }

    @Override // n2.a
    public boolean q(int i10) {
        try {
            return this.f14963e.contains(this.f14966h.j(i10));
        } catch (Exception e10) {
            Log.e(getClass().getSimpleName(), "Error:", e10);
            return false;
        }
    }

    @Override // n2.a
    public void y(int i10, boolean z10) {
        Uri j10 = this.f14966h.j(i10);
        if (j10 == null) {
            return;
        }
        if (!this.f14963e.contains(j10) && z10) {
            S(j10, true);
            this.f14966h.notifyItemChanged(i10);
        } else if (!z10 && b0(j10)) {
            this.f14966h.notifyItemChanged(i10);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
