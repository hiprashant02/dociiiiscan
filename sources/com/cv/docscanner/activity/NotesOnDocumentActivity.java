package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.model.NotesEditOptionEnum;
import com.cv.docscanner.model.NotesEditOptionModel;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.misc.c0;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.common.model.p;
import com.google.gson.Gson;
import i7.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.wasabeef.richeditor.RichEditor;
import r4.a3;
import r4.b3;
import r4.c3;
import r4.d3;
import r4.e3;
import r4.f3;
import r4.g3;
import r4.x2;
import r4.y2;
import r4.z2;
import xg.h;
/* loaded from: classes.dex */
public class NotesOnDocumentActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: q */
    public static String f11284q = "file_data_model";

    /* renamed from: a */
    Toolbar f11285a;

    /* renamed from: b */
    RecyclerView f11286b;

    /* renamed from: c */
    Activity f11287c;

    /* renamed from: d */
    p f11288d;

    /* renamed from: e */
    private RichEditor f11289e;

    /* renamed from: g */
    private RecyclerView f11291g;

    /* renamed from: h */
    ug.a<NotesEditOptionModel> f11292h;

    /* renamed from: i */
    ug.a<NotesEditOptionModel> f11293i;

    /* renamed from: j */
    ug.a<NotesEditOptionModel> f11294j;

    /* renamed from: l */
    ArrayList<NotesEditOptionModel> f11296l;

    /* renamed from: m */
    ArrayList<NotesEditOptionModel> f11297m;

    /* renamed from: n */
    ArrayList<NotesEditOptionModel> f11298n;

    /* renamed from: o */
    ArrayList<NotesEditOptionModel> f11299o;

    /* renamed from: f */
    private int f11290f = Color.parseColor("#000000");

    /* renamed from: k */
    boolean f11295k = false;

    /* renamed from: p */
    private boolean f11300p = false;

    /* loaded from: classes.dex */
    public class a implements h<NotesEditOptionModel> {
        a() {
            NotesOnDocumentActivity.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<NotesEditOptionModel> cVar, NotesEditOptionModel notesEditOptionModel, int i10) {
            NotesOnDocumentActivity.this.p0(notesEditOptionModel);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f11302a;

        /* renamed from: b */
        static final /* synthetic */ int[] f11303b;

        static {
            int[] iArr = new int[RichEditor.Type.values().length];
            f11303b = iArr;
            try {
                iArr[RichEditor.Type.BOLD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11303b[RichEditor.Type.ITALIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11303b[RichEditor.Type.UNDERLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[NotesEditOptionEnum.values().length];
            f11302a = iArr2;
            try {
                iArr2[NotesEditOptionEnum.UNDO.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11302a[NotesEditOptionEnum.REDO.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11302a[NotesEditOptionEnum.BOLD.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11302a[NotesEditOptionEnum.ITALIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11302a[NotesEditOptionEnum.SUBSCRIPT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11302a[NotesEditOptionEnum.SUPERSCRIPT.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11302a[NotesEditOptionEnum.STRIKETHROUGH.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11302a[NotesEditOptionEnum.UNDERLINE.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11302a[NotesEditOptionEnum.TEXT_TYPE.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11302a[NotesEditOptionEnum.HEADING1.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11302a[NotesEditOptionEnum.HEADING2.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11302a[NotesEditOptionEnum.HEADING3.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11302a[NotesEditOptionEnum.HEADING4.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11302a[NotesEditOptionEnum.HEADING5.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11302a[NotesEditOptionEnum.HEADING6.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f11302a[NotesEditOptionEnum.STYLE.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f11302a[NotesEditOptionEnum.FONT_COLOR.ordinal()] = 17;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f11302a[NotesEditOptionEnum.INCREASE_INDENT.ordinal()] = 18;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f11302a[NotesEditOptionEnum.DECREASE_INDENT.ordinal()] = 19;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f11302a[NotesEditOptionEnum.ALIGN_LEFT.ordinal()] = 20;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f11302a[NotesEditOptionEnum.ALIGN_RIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f11302a[NotesEditOptionEnum.ALIGN_CENTER.ordinal()] = 22;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f11302a[NotesEditOptionEnum.ALIGN.ordinal()] = 23;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f11302a[NotesEditOptionEnum.BULLETS.ordinal()] = 24;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f11302a[NotesEditOptionEnum.NUMBERING.ordinal()] = 25;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f11302a[NotesEditOptionEnum.CheckBox.ordinal()] = 26;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    private RecyclerView.Adapter Y() {
        ug.a aVar = new ug.a();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        aVar.C0(a0());
        this.f11291g.setAdapter(aVar);
        this.f11291g.setLayoutManager(linearLayoutManager);
        aVar.z0(true);
        aVar.m0(false);
        aVar.q0(new g3(this));
        return aVar;
    }

    private ArrayList<NotesEditOptionModel> c0() {
        ArrayList<NotesEditOptionModel> arrayList = this.f11297m;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f11297m.add(new NotesEditOptionModel(NotesEditOptionEnum.BOLD));
        this.f11297m.add(new NotesEditOptionModel(NotesEditOptionEnum.ITALIC));
        this.f11297m.add(new NotesEditOptionModel(NotesEditOptionEnum.UNDERLINE));
        this.f11297m.add(new NotesEditOptionModel(NotesEditOptionEnum.SUBSCRIPT));
        this.f11297m.add(new NotesEditOptionModel(NotesEditOptionEnum.SUPERSCRIPT));
        this.f11297m.add(new NotesEditOptionModel(NotesEditOptionEnum.STRIKETHROUGH));
        return this.f11297m;
    }

    private ug.a d0() {
        ug.a<NotesEditOptionModel> aVar = this.f11294j;
        if (aVar != null) {
            return aVar;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        ug.a<NotesEditOptionModel> aVar2 = new ug.a<>();
        this.f11294j = aVar2;
        aVar2.C0(e0());
        this.f11291g.setAdapter(this.f11294j);
        this.f11291g.setLayoutManager(linearLayoutManager);
        this.f11294j.z0(true);
        this.f11294j.p0(false);
        this.f11294j.y0(true);
        this.f11294j.q0(new d3(this));
        return this.f11294j;
    }

    private ArrayList<NotesEditOptionModel> e0() {
        ArrayList<NotesEditOptionModel> arrayList = this.f11299o;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f11299o.add(new NotesEditOptionModel(NotesEditOptionEnum.HEADING1));
        this.f11299o.add(new NotesEditOptionModel(NotesEditOptionEnum.HEADING2));
        this.f11299o.add(new NotesEditOptionModel(NotesEditOptionEnum.HEADING3));
        this.f11299o.add(new NotesEditOptionModel(NotesEditOptionEnum.HEADING4));
        this.f11299o.add(new NotesEditOptionModel(NotesEditOptionEnum.HEADING5));
        this.f11299o.add(new NotesEditOptionModel(NotesEditOptionEnum.HEADING6));
        return this.f11299o;
    }

    private void f0() {
        this.f11287c = this;
        this.f11285a = (Toolbar) findViewById(R.id.toolbar);
        this.f11286b = (RecyclerView) findViewById(R.id.notes_menu_rv);
        this.f11296l = new ArrayList<>();
        this.f11291g = (RecyclerView) findViewById(R.id.extraOptionsList);
        this.f11298n = new ArrayList<>();
        this.f11297m = new ArrayList<>();
        this.f11299o = new ArrayList<>();
        RichEditor richEditor = (RichEditor) findViewById(R.id.editor);
        this.f11289e = richEditor;
        richEditor.setEditorFontSize(18);
        this.f11289e.setPadding(10, 10, 10, 10);
        this.f11289e.setPlaceholder(getString(R.string.insert_text));
        this.f11289e.requestFocus();
        this.f11289e.j();
        this.f11289e.setOnTextChangeListener(new c3(this));
    }

    public /* synthetic */ boolean g0(View view, sg.c cVar, NotesEditOptionModel notesEditOptionModel, int i10) {
        p0(notesEditOptionModel);
        return true;
    }

    public /* synthetic */ boolean h0(View view, sg.c cVar, t tVar, int i10) {
        int f10 = tVar.f();
        this.f11290f = f10;
        this.f11289e.setTextColor(f10);
        return true;
    }

    public /* synthetic */ boolean i0(View view, sg.c cVar, NotesEditOptionModel notesEditOptionModel, int i10) {
        p0(notesEditOptionModel);
        return true;
    }

    public /* synthetic */ boolean j0(View view, sg.c cVar, NotesEditOptionModel notesEditOptionModel, int i10) {
        p0(notesEditOptionModel);
        return true;
    }

    public /* synthetic */ void k0(String str) {
        this.f11295k = true;
        this.f11289e.setTextColor(this.f11290f);
    }

    public /* synthetic */ void l0(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        finish();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    public /* synthetic */ void m0(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        r0();
        finish();
    }

    public /* synthetic */ void n0(String str) {
        try {
            String str2 = (String) new Gson().o(str, String.class);
            if (str2.startsWith("\"") && str2.endsWith("\"")) {
                str2 = str2.substring(1, str2.length() - 1);
            }
            CVDatabaseHandler.c2().n(this.f11288d, str2);
            Toast.makeText(this.f11287c, (int) R.string.note_saved, 0).show();
            to.c.d().p(new y0());
            to.c.d().p(new c0());
            this.f11295k = false;
        } catch (Exception e10) {
            Toast.makeText(this.f11287c, o6.a.h(e10), 1).show();
        }
    }

    public static /* synthetic */ void o0(String str, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            int i10 = b.f11303b[((RichEditor.Type) it2.next()).ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        Log.e("mytag", "onStateChangeListener: underline applied");
                    }
                }
            } else {
                Log.e("mytag", "onStateChangeListener: bold applied");
            }
            Log.e("mytag", "onStateChangeListener: italic applied");
            Log.e("mytag", "onStateChangeListener: underline applied");
        }
    }

    public void p0(NotesEditOptionModel notesEditOptionModel) {
        boolean z10 = true;
        switch (b.f11302a[notesEditOptionModel.notesEditOptionEnum.ordinal()]) {
            case 1:
                this.f11289e.B();
                z10 = false;
                break;
            case 2:
                this.f11289e.m();
                z10 = false;
                break;
            case 3:
                this.f11289e.q();
                break;
            case 4:
                this.f11289e.t();
                break;
            case 5:
                this.f11289e.x();
                break;
            case 6:
                this.f11289e.y();
                break;
            case 7:
                this.f11289e.w();
                break;
            case 8:
                this.f11289e.z();
                break;
            case 9:
                z10 = notesEditOptionModel.isSelected();
                this.f11291g.setAdapter(d0());
                break;
            case 10:
                this.f11289e.setHeading(1);
                break;
            case 11:
                this.f11289e.setHeading(2);
                break;
            case 12:
                this.f11289e.setHeading(3);
                break;
            case 13:
                this.f11289e.setHeading(4);
                break;
            case 14:
                this.f11289e.setHeading(5);
                break;
            case 15:
                this.f11289e.setHeading(6);
                break;
            case 16:
                z10 = notesEditOptionModel.isSelected();
                this.f11291g.setAdapter(b0());
                break;
            case 17:
                z10 = notesEditOptionModel.isSelected();
                this.f11291g.setAdapter(Y());
                break;
            case 18:
                this.f11289e.s();
                break;
            case 19:
                this.f11289e.v();
                break;
            case 20:
                this.f11289e.o();
                break;
            case 21:
                this.f11289e.p();
                break;
            case 22:
                this.f11289e.n();
                break;
            case 23:
                z10 = notesEditOptionModel.isSelected();
                this.f11291g.setAdapter(X());
                break;
            case 24:
                this.f11289e.r();
                z10 = false;
                break;
            case 25:
                this.f11289e.u();
                z10 = false;
                break;
            case 26:
                this.f11289e.k();
                z10 = false;
                break;
        }
        if (z10) {
            this.f11291g.setVisibility(0);
        } else {
            this.f11291g.setVisibility(8);
        }
    }

    private void q0() {
        new bb.b(this).h(R.string.confirm_discard).k(R.string.discard, new z2(this)).p(R.string.save_and_close, new a3(this)).d(false).w();
    }

    private void r0() {
        this.f11289e.evaluateJavascript("(function(){return RE.getHtml();})();", new y2(this));
    }

    private void s0() {
        t0();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        ug.a aVar = new ug.a();
        this.f11286b.setAdapter(aVar);
        this.f11286b.setLayoutManager(linearLayoutManager);
        aVar.C0(this.f11296l);
        aVar.y0(true);
        aVar.z0(true);
        aVar.q0(new a());
        this.f11289e.setOnDecorationChangeListener(new b3());
    }

    private void t0() {
        ArrayList<NotesEditOptionModel> arrayList = this.f11296l;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f11296l.add(new NotesEditOptionModel(NotesEditOptionEnum.UNDO));
        this.f11296l.add(new NotesEditOptionModel(NotesEditOptionEnum.REDO));
        this.f11296l.add(new NotesEditOptionModel(NotesEditOptionEnum.STYLE));
        this.f11296l.add(new NotesEditOptionModel(NotesEditOptionEnum.TEXT_TYPE));
        this.f11296l.add(new NotesEditOptionModel(NotesEditOptionEnum.FONT_COLOR));
        this.f11296l.add(new NotesEditOptionModel(NotesEditOptionEnum.ALIGN));
        this.f11296l.add(new NotesEditOptionModel(NotesEditOptionEnum.BULLETS));
        this.f11296l.add(new NotesEditOptionModel(NotesEditOptionEnum.NUMBERING));
        this.f11296l.add(new NotesEditOptionModel(NotesEditOptionEnum.CheckBox));
    }

    public ug.a X() {
        ug.a<NotesEditOptionModel> aVar = this.f11293i;
        if (aVar != null) {
            aVar.E0();
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        ug.a<NotesEditOptionModel> aVar2 = new ug.a<>();
        this.f11293i = aVar2;
        aVar2.C0(Z());
        this.f11291g.setLayoutManager(linearLayoutManager);
        this.f11291g.setAdapter(this.f11293i);
        this.f11293i.z0(true);
        this.f11293i.p0(false);
        this.f11293i.y0(true);
        this.f11293i.q0(new e3(this));
        return this.f11293i;
    }

    protected ArrayList<NotesEditOptionModel> Z() {
        ArrayList<NotesEditOptionModel> arrayList = this.f11298n;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f11298n.add(new NotesEditOptionModel(NotesEditOptionEnum.ALIGN_LEFT));
        this.f11298n.add(new NotesEditOptionModel(NotesEditOptionEnum.ALIGN_CENTER));
        this.f11298n.add(new NotesEditOptionModel(NotesEditOptionEnum.ALIGN_RIGHT));
        this.f11298n.add(new NotesEditOptionModel(NotesEditOptionEnum.INCREASE_INDENT));
        this.f11298n.add(new NotesEditOptionModel(NotesEditOptionEnum.DECREASE_INDENT));
        return this.f11298n;
    }

    public ArrayList<t> a0() {
        ArrayList<t> arrayList = new ArrayList<>();
        arrayList.add(new t(1, Color.parseColor("#000000")));
        arrayList.add(new t(2, Color.parseColor("#ffffff")));
        arrayList.add(new t(3, Color.parseColor("#5e391f")));
        arrayList.add(new t(4, Color.parseColor("#d616ff")));
        arrayList.add(new t(5, Color.parseColor("#ff2f91")));
        arrayList.add(new t(6, Color.parseColor("#fe1e1e")));
        arrayList.add(new t(7, Color.parseColor("#f4773c")));
        arrayList.add(new t(8, Color.parseColor("#ffa143")));
        arrayList.add(new t(9, Color.parseColor("#fff79b")));
        arrayList.add(new t(10, Color.parseColor("#7fdc13")));
        arrayList.add(new t(11, Color.parseColor("#1aa247")));
        arrayList.add(new t(12, Color.parseColor("#fff314")));
        arrayList.add(new t(13, Color.parseColor("#3af4d3")));
        arrayList.add(new t(14, Color.parseColor("#6edeff")));
        arrayList.add(new t(15, Color.parseColor("#c4c4ff")));
        arrayList.add(new t(16, Color.parseColor("#4e6dd7")));
        arrayList.add(new t(17, Color.parseColor("#8e68b5")));
        arrayList.add(new t(18, Color.parseColor("#ffddff")));
        arrayList.add(new t(19, Color.parseColor("#ff9fcf")));
        arrayList.add(new t(20, Color.parseColor("#c2bfb6")));
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                break;
            } else if (arrayList.get(i10).f() == this.f11290f) {
                arrayList.get(i10).withSetSelected(true);
                break;
            } else {
                i10++;
            }
        }
        return arrayList;
    }

    public ug.a b0() {
        ug.a<NotesEditOptionModel> aVar = this.f11292h;
        if (aVar != null) {
            return aVar;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, false);
        ug.a<NotesEditOptionModel> aVar2 = new ug.a<>();
        this.f11292h = aVar2;
        aVar2.C0(c0());
        this.f11291g.setAdapter(this.f11292h);
        this.f11291g.setLayoutManager(linearLayoutManager);
        this.f11292h.z0(true);
        this.f11292h.p0(true);
        this.f11292h.y0(true);
        this.f11292h.q0(new f3(this));
        return this.f11292h;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f11295k) {
            q0();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_notes_on_document);
        this.f11288d = (p) getIntent().getParcelableExtra(f11284q);
        f0();
        setSupportActionBar(this.f11285a);
        this.f11285a.setTitle(R.string.image_note);
        getSupportActionBar().s(true);
        getSupportActionBar().y(R.string.image_note);
        this.f11285a.setNavigationOnClickListener(new x2(this));
        this.f11285a.setTitle(R.string.image_note);
        p O1 = CVDatabaseHandler.c2().O1(this.f11288d.B(), false);
        if (O1 == null) {
            Toast.makeText(this.f11287c, (int) R.string.file_not_found, 0).show();
            finish();
            return;
        }
        if (!TextUtils.isEmpty(O1.J())) {
            this.f11289e.setHtml(O1.J());
            int H = O1.H();
            this.f11290f = H;
            this.f11289e.setTextColor(H);
            this.f11289e.j();
        }
        s0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.a(getMenuInflater(), this, R.menu.note_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.save_note) {
            r0();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
