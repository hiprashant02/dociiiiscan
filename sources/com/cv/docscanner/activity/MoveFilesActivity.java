package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.MoveFilesActivity;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.j;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.p3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.n0;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.common.model.q;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.e7;
import g5.ia;
import g5.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m2.e;
import r4.f2;
import r4.g2;
import r4.h2;
import r4.i2;
import r4.j2;
import r4.l2;
import sg.l;
import sg.m;
/* loaded from: classes.dex */
public class MoveFilesActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    public ug.a f11245a;

    /* renamed from: b */
    CardView f11246b;

    /* renamed from: c */
    ImageView f11247c;

    /* renamed from: d */
    RecyclerView f11248d;

    /* renamed from: e */
    h6.a f11249e;

    /* renamed from: f */
    MaterialDialog f11250f;

    /* renamed from: g */
    ia f11251g;

    /* renamed from: h */
    Activity f11252h;

    /* loaded from: classes.dex */
    class a implements SearchView.m {
        a() {
            MoveFilesActivity.this = r1;
        }

        public static /* synthetic */ boolean b(q qVar, CharSequence charSequence) {
            return w4.s(qVar.D(), String.valueOf(charSequence));
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextChange(String str) {
            if (!TextUtils.isEmpty(str)) {
                MoveFilesActivity.this.f11245a.F0(str);
                MoveFilesActivity.this.f11245a.L0().b(new m.a() { // from class: com.cv.docscanner.activity.c
                    @Override // sg.m.a
                    public final boolean a(l lVar, CharSequence charSequence) {
                        boolean b10;
                        b10 = MoveFilesActivity.a.b((q) lVar, charSequence);
                        return b10;
                    }
                });
                return false;
            }
            MoveFilesActivity.this.f11245a.F0(null);
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextSubmit(String str) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    class b implements MenuItem.OnActionExpandListener {
        b() {
            MoveFilesActivity.this = r1;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            MoveFilesActivity.this.f11245a.F0(null);
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return true;
        }
    }

    private void U(String str) {
        e0(j.h(0L, 0L, 0, str));
    }

    private void V() {
        RecyclerView recyclerView = this.f11248d;
        if (recyclerView == null) {
            return;
        }
        Parcelable m02 = r0.m0(recyclerView);
        this.f11245a.E0();
        this.f11245a.t();
        this.f11245a.C0(T());
        r0.y1(this.f11248d, m02);
    }

    public /* synthetic */ boolean W(View view, sg.c cVar, q qVar, int i10) {
        e0(qVar);
        return false;
    }

    public /* synthetic */ void X(View view) {
        finish();
    }

    public /* synthetic */ void Y(EditText editText, r4 r4Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        if (TextUtils.isEmpty(editText.getText())) {
            return;
        }
        r4Var.b(editText);
        materialDialog.dismiss();
        U(w4.y0(editText.getText().toString()));
    }

    public static /* synthetic */ void Z(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    public /* synthetic */ Object a0(q qVar) {
        try {
            Thread.sleep(1000L);
            e7.j(qVar, this.f11251g.e(), this.f11251g.f43163g);
            return null;
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object b0(MaterialDialog materialDialog, e eVar) {
        w4.k(materialDialog);
        if (!eVar.m()) {
            finish();
            Toast.makeText(this, this.f11251g.f43163g.getSuccessMSG(), 0).show();
            return null;
        }
        Toast.makeText(this, o6.a.h(eVar.i()), 0).show();
        return null;
    }

    private void c0() {
        String str;
        ia iaVar = this.f11251g;
        if (iaVar != null) {
            str = iaVar.f43163g.getDisableName();
        } else {
            str = "";
        }
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setTitle(str);
        toolbar.setSubtitle(q3.e(R.string.select_a_target_document));
        toolbar.setNavigationIcon(k2.j(CommunityMaterial.Icon.cmd_close));
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(new j2(this));
    }

    private void d0() {
        View inflate = this.f11252h.getLayoutInflater().inflate(R.layout.input_dialog_rename, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        editText.setText(p3.e());
        r4 r4Var = new r4();
        this.f11250f = new MaterialDialog.e(this.f11252h).T(q3.e(R.string.enter_file_name)).o(inflate, false).f(false).M(q3.e(R.string.f11025ok)).K(new r4.k2(this, editText, r4Var)).F(q3.e(R.string.cancel)).I(new l2(r4Var, editText)).P();
        r4Var.e(editText);
    }

    private void e0(q qVar) {
        e.d(new h2(this, qVar)).g(new i2(this, w4.B1(this)), e.f48664k);
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        d0();
    }

    public List<q> T() {
        n6.c a10 = new n6.c(-1L, 0).a(true);
        a10.f49111f = ViewLayout.LIST_VIEW_COMPACT;
        ArrayList<q> t12 = CVDatabaseHandler.c2().t1(a10);
        Iterator<q> it2 = t12.iterator();
        while (it2.hasNext()) {
            if (it2.next().A() == this.f11251g.f43162f) {
                it2.remove();
            }
        }
        return t12;
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        w4.k(this.f11250f);
        h6.a aVar = this.f11249e;
        if (aVar != null) {
            aVar.l();
        }
        V();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_move_files);
        Parcelable parcelableExtra = getIntent().getParcelableExtra("TRANSFER_MODEL_KEY");
        if (parcelableExtra instanceof ia) {
            ia iaVar = (ia) parcelableExtra;
            this.f11251g = iaVar;
            iaVar.a();
        }
        ia iaVar2 = this.f11251g;
        if (iaVar2 != null && iaVar2.f43163g != null) {
            if (!iaVar2.e().isEmpty() && this.f11251g.f43162f != 0) {
                this.f11252h = this;
                this.f11247c = (ImageView) findViewById(R.id.image_view);
                TextView textView = (TextView) findViewById(R.id.text_heading);
                if (textView != null) {
                    if (this.f11251g.f43163g == TRANSFER_TYPE.MOVE) {
                        textView.setText(R.string.move_file_with_new_document);
                    } else {
                        textView.setText(R.string.copy_file_with_new_document);
                    }
                }
                this.f11246b = (CardView) findViewById(R.id.create_new_doc_card);
                RecyclerView recyclerView = (RecyclerView) findViewById(R.id.folder_recycler_view);
                this.f11248d = recyclerView;
                recyclerView.setItemAnimator(new g());
                ug.a aVar = new ug.a();
                this.f11245a = aVar;
                aVar.y0(true);
                this.f11248d.setLayoutManager(new LinearLayoutManager(this));
                this.f11248d.setItemAnimator(new g());
                this.f11245a.C0(T());
                this.f11248d.setAdapter(this.f11245a);
                this.f11245a.z0(false);
                this.f11245a.q0(new f2(this));
                this.f11247c.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_image_plus).m(R.color.primary_dark).u(this.f11247c).J(2.0f, 1.0f, 1.0f, Color.argb(110, 0, 0, 0)).D(10).L(62));
                this.f11246b.setOnClickListener(new g2(this));
                h6.a aVar2 = new h6.a(this.f11245a, this.f11248d, this, null);
                this.f11249e = aVar2;
                aVar2.l();
                c0();
                return;
            }
            Toast.makeText(this, q3.e(R.string.no_files_to_move), 0).show();
            finish();
            return;
        }
        Toast.makeText(this, q3.e(R.string.no_files_to_move), 0).show();
        finish();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.a(getMenuInflater(), this, R.menu.move_menu, menu);
        MenuItem findItem = menu.findItem(R.id.search_section);
        findItem.setVisible(true);
        ((SearchView) findItem.getActionView()).setOnQueryTextListener(new a());
        findItem.setOnActionExpandListener(new b());
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        to.c.d().p(new com.cv.lufick.common.misc.r0());
        to.c.d().p(new n0());
        to.c.d().p(new y0());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }
}
