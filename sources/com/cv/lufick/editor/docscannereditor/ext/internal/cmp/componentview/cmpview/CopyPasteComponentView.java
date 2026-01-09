package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b8.a;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.lufick.common.enums.StickerOpenMode;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.j;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.StickerModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.btn.OkBtn;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
/* loaded from: classes2.dex */
public class CopyPasteComponentView extends n7.b<m7.d> {

    /* renamed from: j  reason: collision with root package name */
    private m7.d f14168j;

    /* renamed from: k  reason: collision with root package name */
    private SPEHRecycler f14169k;

    /* renamed from: l  reason: collision with root package name */
    private sg.b f14170l;

    /* renamed from: m  reason: collision with root package name */
    private View f14171m;

    /* renamed from: n  reason: collision with root package name */
    private View f14172n;

    /* renamed from: o  reason: collision with root package name */
    private RecyclerView f14173o;

    /* renamed from: p  reason: collision with root package name */
    Context f14174p;

    /* renamed from: q  reason: collision with root package name */
    m7.d f14175q;

    /* renamed from: r  reason: collision with root package name */
    sg.b f14176r;

    /* renamed from: s  reason: collision with root package name */
    OkBtn f14177s;

    /* loaded from: classes2.dex */
    public enum COPY_PASTE_OPTIONS implements j.a {
        COPY(R.string.copy, CommunityMaterial.Icon.cmd_content_copy),
        PASTE_HISTORY(R.string.paste_history, CommunityMaterial.Icon.cmd_clipboard_text_outline),
        ERASER_TOOL(R.string.eraser_tool, CommunityMaterial.Icon.cmd_eraser);
        
        public hh.a icon;
        public int name;

        COPY_PASTE_OPTIONS(int i10, hh.a aVar) {
            this.name = i10;
            this.icon = aVar;
        }

        @Override // com.cv.lufick.common.model.j.a
        public hh.a getIcon() {
            return this.icon;
        }

        @Override // com.cv.lufick.common.model.j.a
        public int getName() {
            return this.name;
        }

        public void setNameIcon(int i10, hh.a aVar) {
            this.name = i10;
            this.icon = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f14178a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m7.d f14179b;

        /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.CopyPasteComponentView$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0288a implements z7.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ MaterialDialog f14181a;

            /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.CopyPasteComponentView$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            class RunnableC0289a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ File f14183a;

                RunnableC0289a(File file) {
                    this.f14183a = file;
                }

                @Override // java.lang.Runnable
                public void run() {
                    StickerModel stickerModel = new StickerModel(this.f14183a);
                    stickerModel.f14118e = false;
                    a.this.f14179b.N().B(new m7.o(stickerModel, StickerOpenMode.COPY_PASTE));
                    Toast.makeText(a.this.f14178a, (int) R.string.saved_successfully, 0).show();
                }
            }

            C0288a(MaterialDialog materialDialog) {
                this.f14181a = materialDialog;
            }

            @Override // z7.g
            public void a(File file) {
                this.f14181a.dismiss();
                if (file != null) {
                    ((Activity) a.this.f14178a).runOnUiThread(new RunnableC0289a(file));
                }
            }
        }

        a(Context context, m7.d dVar) {
            this.f14178a = context;
            this.f14179b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CopyPasteComponentView.this.f14171m.getVisibility() == 8) {
                this.f14179b.O().a(new C0288a(w4.B1((Activity) this.f14178a)));
                return;
            }
            CopyPasteComponentView.this.f14171m.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements xg.h<com.cv.lufick.common.model.j> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f14185a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m7.d f14186b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class a implements z7.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ MaterialDialog f14188a;

            /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.CopyPasteComponentView$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            class RunnableC0290a implements Runnable {
                RunnableC0290a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.cv.lufick.common.misc.r.k(CopyPasteComponentView.this.f14169k, 1, R.string.paste_hint, "PASTE_HINT", true);
                    Toast.makeText(b.this.f14185a, q3.e(R.string.copied_to_clipboard), 0).show();
                }
            }

            a(MaterialDialog materialDialog) {
                this.f14188a = materialDialog;
            }

            @Override // z7.g
            public void a(File file) {
                this.f14188a.dismiss();
                if (file != null) {
                    ((Activity) b.this.f14185a).runOnUiThread(new RunnableC0290a());
                }
            }
        }

        b(Context context, m7.d dVar) {
            this.f14185a = context;
            this.f14186b = dVar;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<com.cv.lufick.common.model.j> cVar, com.cv.lufick.common.model.j jVar, int i10) {
            if (jVar.f13883a.equals(COPY_PASTE_OPTIONS.COPY)) {
                if (CopyPasteComponentView.this.f14171m.getVisibility() == 8) {
                    MaterialDialog B1 = w4.B1((Activity) this.f14185a);
                    COPY_PASTE_OPTIONS copy_paste_options = (COPY_PASTE_OPTIONS) jVar.f13883a;
                    this.f14186b.O().a(new a(B1));
                    return true;
                }
                CopyPasteComponentView.this.f14171m.setVisibility(8);
                return true;
            } else if (jVar.f13883a.equals(COPY_PASTE_OPTIONS.PASTE_HISTORY)) {
                CopyPasteComponentView.this.f14171m.setVisibility(0);
                CopyPasteComponentView.this.L();
                return true;
            } else if (jVar.f13883a.equals(COPY_PASTE_OPTIONS.ERASER_TOOL)) {
                CopyPasteComponentView.this.f14171m.setVisibility(8);
                this.f14186b.N().B(new m7.j(jVar.f13883a.getName(), k2.i(jVar.f13883a.getIcon())));
                return true;
            } else {
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Comparator<File> {
        c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(File file, File file2) {
            return Long.valueOf(file2.lastModified()).compareTo(Long.valueOf(file.lastModified()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements xg.h<b8.a> {
        d() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<b8.a> cVar, b8.a aVar, int i10) {
            StickerModel stickerModel = new StickerModel(new File(aVar.g()));
            stickerModel.f14118e = false;
            CopyPasteComponentView.this.f14175q.N().z(new m7.o(stickerModel, StickerOpenMode.COPY_PASTE));
            CopyPasteComponentView.this.f14171m.setVisibility(8);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e extends xg.a<b8.a> {
        e() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof a.C0114a) {
                return ((a.C0114a) e0Var).f7614d;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<b8.a> bVar, b8.a aVar) {
            try {
                w3.e(new File(aVar.g()), null, null, CopyPasteComponentView.this.f14174p);
                Toast.makeText(CopyPasteComponentView.this.f14174p, (int) R.string.saved_successfully, 0).show();
            } catch (Exception e10) {
                Toast.makeText(CopyPasteComponentView.this.f14174p, o6.a.h(e10), 1).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class g extends xg.a<b8.a> {
        g() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof a.C0114a) {
                return ((a.C0114a) e0Var).f7613c;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<b8.a> bVar, b8.a aVar) {
            StickerModel stickerModel = new StickerModel(new File(aVar.g()));
            stickerModel.f14118e = false;
            CopyPasteComponentView.this.f14175q.N().z(new m7.o(stickerModel, StickerOpenMode.COPY_PASTE));
            CopyPasteComponentView.this.f14171m.setVisibility(8);
        }
    }

    private ArrayList<b8.a> I() {
        ArrayList<b8.a> arrayList = new ArrayList<>();
        File[] listFiles = w4.S(com.cv.lufick.common.helper.c.d()).listFiles();
        if (listFiles.length == 0) {
            this.f14172n.setVisibility(0);
        } else {
            this.f14172n.setVisibility(8);
        }
        Arrays.sort(listFiles, new c());
        if (listFiles.length > 0) {
            for (File file : listFiles) {
                b8.a aVar = new b8.a();
                aVar.i(file.getPath());
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> J() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new com.cv.lufick.common.model.j(COPY_PASTE_OPTIONS.COPY));
        arrayList.add(new com.cv.lufick.common.model.j(COPY_PASTE_OPTIONS.PASTE_HISTORY));
        arrayList.add(new com.cv.lufick.common.model.j(COPY_PASTE_OPTIONS.ERASER_TOOL));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.b
    /* renamed from: K */
    public void v(Context context, View view, m7.d dVar) {
        super.v(context, view, dVar);
        this.f14169k = (SPEHRecycler) view.findViewById(R.id.optionList);
        this.f14171m = view.findViewById(R.id.copied_item_list_layout);
        this.f14173o = (RecyclerView) view.findViewById(R.id.copied_item_list);
        this.f14172n = view.findViewById(R.id.crop_rotare_empty_view);
        OkBtn okBtn = (OkBtn) view.findViewById(R.id.component_okbutton);
        this.f14177s = okBtn;
        this.f14168j = dVar;
        this.f14174p = context;
        this.f14175q = dVar;
        okBtn.setOnClickListener(new a(context, dVar));
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f14170l = l02;
        this.f14169k.setAdapter(l02);
        aVar.r(J());
        this.f14170l.z0(false);
        this.f14170l.q0(new b(context, dVar));
        com.cv.lufick.common.misc.r.k(this.f14169k, 0, R.string.copy_hint, "COPY_HINT", true);
        B(view, YoutubeVideoKeyEnum.COPY_COMPONENT_VIDEO.getKey());
    }

    void L() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f14174p);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f14176r = l02;
        this.f14173o.setAdapter(l02);
        this.f14173o.setLayoutManager(linearLayoutManager);
        aVar.r(I());
        this.f14176r.z0(true);
        this.f14176r.q0(new d());
        this.f14176r.n0(new e());
        this.f14176r.n0(new f(aVar));
        this.f14176r.n0(new g());
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, view.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", view.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return R.layout.pes_component_view_copy_paste;
    }

    @Override // n7.b
    protected void x() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f extends xg.a<b8.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tg.a f14194a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class b implements MaterialDialog.k {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b8.a f14197a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f14198b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ sg.b f14199c;

            b(b8.a aVar, int i10, sg.b bVar) {
                this.f14197a = aVar;
                this.f14198b = i10;
                this.f14199c = bVar;
            }

            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                new File(this.f14197a.g()).delete();
                f.this.f14194a.remove(this.f14198b);
                if (this.f14199c.getItemCount() == 0) {
                    CopyPasteComponentView.this.f14172n.setVisibility(0);
                } else {
                    CopyPasteComponentView.this.f14172n.setVisibility(8);
                }
            }
        }

        f(tg.a aVar) {
            this.f14194a = aVar;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof a.C0114a) {
                return ((a.C0114a) e0Var).f7615e;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<b8.a> bVar, b8.a aVar) {
            new MaterialDialog.e(CopyPasteComponentView.this.f14174p).S(R.string.delete).m(q3.e(R.string.delete_confirm)).M(q3.e(R.string.delete)).K(new b(aVar, i10, bVar)).F(q3.e(R.string.f11023no)).I(new a()).P();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class a implements MaterialDialog.k {
            a() {
            }

            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            }
        }
    }
}
