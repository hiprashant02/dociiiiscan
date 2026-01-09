package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.docscanner.model.TagToggleModel;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.model.f;
import com.cv.lufick.common.model.g0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.bb;
import j6.j;
import java.util.ArrayList;
import java.util.Iterator;
import m6.e;
import n6.g;
import r4.n7;
import r4.o7;
import r4.p7;
import r4.q7;
import r4.r7;
import r4.s7;
/* loaded from: classes.dex */
public class TagActivity extends com.cv.lufick.common.activity.b implements bh.b {

    /* renamed from: a */
    Toolbar f11448a;

    /* renamed from: b */
    public RecyclerView f11449b;

    /* renamed from: c */
    public ug.a<g0> f11450c;

    /* renamed from: d */
    LinearLayout f11451d;

    /* renamed from: e */
    Activity f11452e;

    /* renamed from: f */
    EditText f11453f;

    /* renamed from: g */
    Button f11454g;

    /* renamed from: h */
    r4 f11455h;

    /* renamed from: i */
    ImageView f11456i;

    /* renamed from: j */
    IconicsImageView f11457j;

    /* renamed from: k */
    RelativeLayout f11458k;

    /* loaded from: classes.dex */
    class a implements View.OnFocusChangeListener {
        a() {
            TagActivity.this = r1;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                TagActivity tagActivity = TagActivity.this;
                tagActivity.f11455h.e(tagActivity.f11453f);
                return;
            }
            TagActivity tagActivity2 = TagActivity.this;
            tagActivity2.f11455h.b(tagActivity2.f11453f);
        }
    }

    /* loaded from: classes.dex */
    public class b extends xg.a<g0> {
        b() {
            TagActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof g0.a) {
                return ((g0.a) e0Var).f13865e;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<g0> bVar, g0 g0Var) {
            TagActivity tagActivity = TagActivity.this;
            tagActivity.f11455h.b(tagActivity.f11453f);
            TagActivity.this.g0(g0Var);
        }
    }

    /* loaded from: classes.dex */
    public class c extends xg.a<g0> {
        c() {
            TagActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof g0.a) {
                return ((g0.a) e0Var).f13866f;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<g0> bVar, g0 g0Var) {
            w4.z1(TagActivity.this, q3.e(R.string.drag_drop_help_new));
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a */
        static final /* synthetic */ int[] f11462a;

        static {
            int[] iArr = new int[BSMenu.values().length];
            f11462a = iArr;
            try {
                iArr[BSMenu.RENAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11462a[BSMenu.DELETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void T(long j10) {
        g.j(j10);
        to.c.d().p(new r0().a());
        f0();
    }

    public static ArrayList<g0> U() {
        ArrayList<g0> arrayList = new ArrayList<>();
        arrayList.add(0, new g0(f.f13849f));
        arrayList.add(1, new g0(f.f13848e));
        Iterator<f> it2 = g.l().iterator();
        while (it2.hasNext()) {
            arrayList.add(new g0(it2.next()));
        }
        return arrayList;
    }

    public static boolean W(String str, ArrayList<g0> arrayList) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (TextUtils.equals(str.trim().toLowerCase(), arrayList.get(i10).f13861a.a().trim().toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ void X(EditText editText, f fVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        String obj = editText.getText().toString();
        if (!TextUtils.isEmpty(obj)) {
            if (W(obj, U())) {
                Toast.makeText(this, (int) R.string.tag_already_exist_error, 0).show();
                return;
            }
            fVar.c(editText.getText().toString());
            g.r(fVar);
            to.c.d().p(new r0().a());
            f0();
            this.f11455h.b(editText);
            materialDialog.dismiss();
            return;
        }
        Toast.makeText(this.f11452e, (int) R.string.name_empty_error, 0).show();
    }

    public /* synthetic */ void Y(EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f11455h.b(editText);
        materialDialog.dismiss();
    }

    public /* synthetic */ void Z(EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f11455h.b(editText);
        materialDialog.dismiss();
    }

    public /* synthetic */ void a0(View view) {
        finish();
    }

    public /* synthetic */ void b0(g0 g0Var, l6.c cVar) {
        int i10 = d.f11462a[cVar.f48275a.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                T(g0Var.f13861a.f13850a);
                if (g0Var.f13861a.f13850a == s6.a.f52285a.f13850a) {
                    s6.a.f52285a = f.f13847d;
                    return;
                }
                return;
            }
            return;
        }
        c0(g0Var.f13861a);
    }

    private void c0(f fVar) {
        View inflate = LayoutInflater.from(this).inflate(R.layout.new_tag_entry_layout, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.new_tag_name);
        editText.setText(fVar.a());
        editText.setFocusable(true);
        this.f11455h.e(editText);
        new MaterialDialog.e(this).S(R.string.rename_tag).f(false).o(inflate, false).L(R.string.f11025ok).E(R.string.cancel).c(false).f(false).K(new q7(this, editText, fVar)).I(new r7(this, editText)).I(new s7(this, editText)).P();
        this.f11455h.e(editText);
    }

    public static void d0(String str, Context context) {
        if (TextUtils.isEmpty(str.trim())) {
            Toast.makeText(context, q3.e(R.string.name_empty_error), 0).show();
        } else if (W(str, U())) {
            Toast.makeText(context, (int) R.string.tag_already_exist_error, 0).show();
        } else {
            f fVar = new f();
            fVar.f13850a = w4.L0();
            fVar.c(str);
            fVar.f13852c = w4.T();
            g.b(fVar);
            Toast.makeText(context, (int) R.string.tag_added_successfully, 0).show();
        }
    }

    private void e0() {
        this.f11448a.setTitle(R.string.manage_tags);
        setSupportActionBar(this.f11448a);
        getSupportActionBar().s(true);
        this.f11448a.setNavigationOnClickListener(new o7(this));
    }

    private void f0() {
        ArrayList<g0> U = U();
        if (U.size() == 0) {
            this.f11451d.setVisibility(0);
        } else {
            this.f11451d.setVisibility(8);
        }
        ug.a<g0> aVar = this.f11450c;
        if (aVar != null) {
            aVar.E0();
        }
        ug.a<g0> aVar2 = new ug.a<>();
        this.f11450c = aVar2;
        aVar2.C0(U);
        this.f11449b.setAdapter(this.f11450c);
        this.f11450c.z0(false);
        this.f11450c.p0(false);
        this.f11449b.setLayoutManager(new LinearLayoutManager(this));
        this.f11450c.n0(new b());
        this.f11450c.n0(new c());
    }

    public void g0(g0 g0Var) {
        j jVar = new j(this.f11452e, g0Var.f13861a.a());
        f fVar = g0Var.f13861a;
        long j10 = fVar.f13850a;
        if (j10 != 1 && j10 != 2) {
            jVar.j(BSMenu.RENAME, e.l(CommunityMaterial.Icon3.cmd_rename_box), true);
            jVar.j(BSMenu.DELETE, e.l(CommunityMaterial.Icon.cmd_delete), true);
        } else {
            jVar.n(new TagToggleModel(jVar, fVar.a(), g0Var.f13861a.f13850a));
        }
        jVar.E(new p7(this, g0Var));
        jVar.H(null, e.k(CommunityMaterial.Icon3.cmd_tag).D(6));
        jVar.s().show();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        d0(this.f11453f.getText().toString(), this);
        this.f11453f.setText("");
        this.f11453f.clearFocus();
        f0();
        to.c.d().p(new r0().a());
    }

    public void V() {
        new l(new bh.c(15, this)).g(this.f11449b);
    }

    @Override // bh.b
    public void j(int i10, int i11) {
        g.s(this.f11450c.I0());
        to.c.d().p(new r0().a());
    }

    @Override // bh.b
    public boolean l(int i10, int i11) {
        if (!w4.h1(this.f11450c.getItemCount(), i10) && !w4.h1(this.f11450c.getItemCount(), i11)) {
            g0 G0 = this.f11450c.G0(i10);
            g0 G02 = this.f11450c.G0(i11);
            if (G0 != null && G02 != null) {
                long j10 = G02.f13861a.f13850a;
                if (1 != j10 && 2 != j10) {
                    ch.a.a(this.f11450c.K0(), i10, i11);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag);
        this.f11452e = this;
        this.f11449b = (RecyclerView) findViewById(R.id.recycler_image_view);
        this.f11448a = (Toolbar) findViewById(R.id.tag_activity_toolbar);
        this.f11451d = (LinearLayout) findViewById(R.id.tag_activity_empty_view);
        this.f11453f = (EditText) findViewById(R.id.add_tag_input);
        this.f11454g = (Button) findViewById(R.id.add_tag_button);
        this.f11455h = new r4();
        IconicsImageView iconicsImageView = (IconicsImageView) findViewById(R.id.youtube_play_icon);
        this.f11457j = iconicsImageView;
        iconicsImageView.setIcon(k2.h(CommunityMaterial.Icon3.cmd_youtube).L(60).k(q3.b(R.color.red_500)));
        this.f11456i = (ImageView) findViewById(R.id.thumbnail_iv);
        this.f11458k = (RelativeLayout) findViewById(R.id.you_tube_layout);
        this.f11453f.setOnFocusChangeListener(new a());
        this.f11454g.setOnClickListener(new n7(this));
        bb.g(this.f11452e, YoutubeVideoKeyEnum.TAG_VIDEO_SCREEN.getKey(), this.f11456i, this.f11458k, this.f11457j);
        e0();
        f0();
        V();
    }
}
