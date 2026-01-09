package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.activity.PESEditActivity;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.RedoUndoEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.btn.OkBtn;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.bb;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
/* compiled from: MainMenuBarComponentView.java */
/* loaded from: classes2.dex */
public class h0 extends n7.b<m7.m> {

    /* renamed from: y */
    private static final int f14317y = 2131559030;

    /* renamed from: z */
    public static boolean f14318z = true;

    /* renamed from: j */
    private m7.m f14319j;

    /* renamed from: k */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n f14320k;

    /* renamed from: l */
    private sg.b f14321l;

    /* renamed from: m */
    private tg.a f14322m;

    /* renamed from: n */
    private RecyclerView f14323n;

    /* renamed from: o */
    private View f14324o;

    /* renamed from: p */
    private CardView f14325p;

    /* renamed from: q */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k f14326q;

    /* renamed from: r */
    private OkBtn f14327r;

    /* renamed from: s */
    private Button f14328s;

    /* renamed from: t */
    private TextView f14329t;

    /* renamed from: u */
    private Context f14330u;

    /* renamed from: v */
    private com.cv.lufick.editor.activity.a f14331v;

    /* renamed from: w */
    private tg.a f14332w;

    /* renamed from: x */
    private RecyclerView f14333x;

    /* compiled from: MainMenuBarComponentView.java */
    /* loaded from: classes2.dex */
    public class a implements xg.h<com.mikepenz.fastadapter.items.a> {
        a() {
            h0.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<com.mikepenz.fastadapter.items.a> cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
            if (aVar instanceof n7.a) {
                n7.a aVar2 = (n7.a) aVar;
                String g10 = aVar2.g();
                if (!TextUtils.isEmpty(g10)) {
                    w4.v("Opening tool:" + g10);
                    w4.j1("TOOL_" + g10);
                }
                if (aVar instanceof m7.n) {
                    h0.this.R();
                    return true;
                }
                h0.this.f14319j.N(aVar2);
                return true;
            }
            return true;
        }
    }

    /* compiled from: MainMenuBarComponentView.java */
    /* loaded from: classes2.dex */
    public class b implements xg.h<i7.k> {
        b() {
            h0.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.k> cVar, i7.k kVar, int i10) {
            int i11 = f.f14340a[kVar.f44961a.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    h0.this.f14319j.Q();
                }
            } else {
                h0.this.f14319j.P();
            }
            return true;
        }
    }

    /* compiled from: MainMenuBarComponentView.java */
    /* loaded from: classes2.dex */
    public class c implements View.OnTouchListener {
        c() {
            h0.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1 && action != 3) {
                    return false;
                }
                h0.this.q().m(new w7.f(false));
                return true;
            }
            h0.this.q().m(new w7.f(true));
            com.cv.lufick.common.misc.r.j(view, R.string.long_press_info, "COMPARE_IMAGE_TOOL", false);
            return true;
        }
    }

    /* compiled from: MainMenuBarComponentView.java */
    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        d() {
            h0.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h0.f14318z = false;
            h0.this.K(false);
        }
    }

    /* compiled from: MainMenuBarComponentView.java */
    /* loaded from: classes2.dex */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ u6.y f14338a;

        e(u6.y yVar) {
            h0.this = r1;
            this.f14338a = yVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            if (h0.this.f14324o != null) {
                View view = h0.this.f14324o;
                if (this.f14338a.f53439a.e() == h0.this.f14319j) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                view.setVisibility(i10);
            }
        }
    }

    /* compiled from: MainMenuBarComponentView.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class f {

        /* renamed from: a */
        static final /* synthetic */ int[] f14340a;

        static {
            int[] iArr = new int[RedoUndoEnum.values().length];
            f14340a = iArr;
            try {
                iArr[RedoUndoEnum.REDO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14340a[RedoUndoEnum.UNDO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void K(boolean z10) {
        CardView cardView = this.f14325p;
        if (cardView != null) {
            if (z10) {
                if (cardView.getVisibility() != 0) {
                    this.f14325p.setVisibility(0);
                }
            } else if (cardView.getVisibility() != 8) {
                this.f14325p.setVisibility(8);
            }
        }
    }

    private void M(BSMenu bSMenu) {
        if (bSMenu == BSMenu.ADJUST) {
            this.f14319j.N(new m7.c(R.string.adjust, k2.i(CommunityMaterial.Icon3.cmd_tune_vertical)));
        } else if (bSMenu == BSMenu.PICTURE) {
            Intent intent = new Intent(this.f14330u, NewGalleryActivity.class);
            intent.putExtra("MAX_IMAGE_SELECTION", 1);
            ((androidx.appcompat.app.d) this.f14330u).startActivityForResult(intent, 121);
        } else if (bSMenu == BSMenu.SHAPES) {
            this.f14319j.N(new StickerComponent(R.string.shapes, k2.i(CommunityMaterial.Icon3.cmd_sticker_emoji)));
        } else if (bSMenu == BSMenu.OVERLAY) {
            this.f14319j.N(new m7.a(R.string.styles_overlay, k2.i(CommunityMaterial.Icon2.cmd_folder_multiple_image)));
        } else if (bSMenu == BSMenu.COLOR_EFFECT) {
            this.f14319j.N(new m7.k(R.string.color_effect, k2.i(CommunityMaterial.Icon.cmd_cards)));
        } else if (bSMenu == BSMenu.MULTI_SIDE_DOC) {
            to.c.d().p(new com.cv.lufick.common.misc.e0());
        }
    }

    public /* synthetic */ void N(l6.c cVar) {
        M(cVar.f48275a);
    }

    private void Q() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k kVar;
        if (f14318z && this.f14320k != null && (kVar = this.f14326q) != null) {
            if (!(kVar.e() instanceof m7.m) && !(this.f14326q.e() instanceof m7.h)) {
                return;
            }
            if (this.f14320k.F().e() > 1.0f) {
                K(true);
            } else {
                K(false);
            }
        }
    }

    public void R() {
        j6.j jVar = new j6.j(this.f14330u, "");
        jVar.j(BSMenu.ADJUST, m6.e.i(CommunityMaterial.Icon3.cmd_tune_vertical, R.color.red_500), false);
        jVar.j(BSMenu.PICTURE, m6.e.i(CommunityMaterial.Icon2.cmd_image_plus, R.color.green_500), false);
        jVar.j(BSMenu.SHAPES, m6.e.i(CommunityMaterial.Icon3.cmd_sticker_emoji, R.color.orange_500).D(12), false);
        jVar.j(BSMenu.OVERLAY, m6.e.i(CommunityMaterial.Icon2.cmd_folder_multiple_image, R.color.blue_500), false);
        jVar.j(BSMenu.COLOR_EFFECT, m6.e.i(CommunityMaterial.Icon.cmd_cards, R.color.yellow_500), false);
        if (!v6.c.f53884a) {
            jVar.j(BSMenu.MULTI_SIDE_DOC, m6.e.i(CommunityMaterial.Icon.cmd_collage, R.color.pink_500), false);
        }
        jVar.E(new g0(this));
        jVar.s().show();
    }

    private void U() {
        if (this.f14329t == null) {
            return;
        }
        if (this.f14331v.f14050b.a().size() > 1) {
            this.f14329t.setVisibility(0);
            TextView textView = this.f14329t;
            textView.setText(NumberFormat.getInstance().format(this.f14331v.n() + 1) + "/" + NumberFormat.getInstance().format(this.f14331v.f14050b.a().size()));
            return;
        }
        this.f14329t.setVisibility(8);
    }

    protected ArrayList<i7.k> L() {
        ArrayList<i7.k> arrayList = new ArrayList<>();
        arrayList.add(new i7.k(RedoUndoEnum.UNDO, false));
        arrayList.add(new i7.k(RedoUndoEnum.REDO, false));
        return arrayList;
    }

    @Override // n7.b
    /* renamed from: O */
    public void v(Context context, View view, m7.m mVar) {
        String str;
        super.v(context, view, mVar);
        this.f14319j = mVar;
        this.f14330u = context;
        this.f14327r = (OkBtn) view.findViewById(R.id.component_okbutton);
        this.f14331v = ((PESEditActivity) context).d0();
        this.f14328s = (Button) view.findViewById(R.id.reset_button);
        this.f14329t = (TextView) view.findViewById(R.id.item_count);
        if (mVar.B() != null) {
            this.f14320k = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n) mVar.B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n.class);
            this.f14326q = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k) mVar.B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k.class);
        }
        U();
        this.f14328s.setVisibility(8);
        this.f14333x = (SPEHRecycler) view.findViewById(R.id.optionList);
        tg.a aVar = new tg.a();
        this.f14332w = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f14332w.r(mVar.o().j());
        this.f14333x.setAdapter(l02);
        l02.z0(true);
        l02.q0(new a());
        SPEHRecycler sPEHRecycler = (SPEHRecycler) view.findViewById(R.id.quickOptionList);
        this.f14323n = sPEHRecycler;
        if (sPEHRecycler != null) {
            tg.a aVar2 = new tg.a();
            this.f14322m = aVar2;
            this.f14321l = sg.b.l0(aVar2);
            this.f14322m.r(L());
            this.f14323n.setAdapter(this.f14321l);
            this.f14321l.z0(true);
            this.f14321l.q0(new b());
        }
        this.f14324o = view.findViewById(R.id.before_after);
        ((ImageView) view.findViewById(R.id.before_after_icon)).setImageDrawable(k2.r(CommunityMaterial.Icon.cmd_compare, R.color.white));
        this.f14324o.setOnTouchListener(new c());
        CardView cardView = (CardView) view.findViewById(R.id.zoom_info_warning);
        this.f14325p = cardView;
        cardView.setOnClickListener(new d());
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view.findViewById(R.id.shimmer_view_container);
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setVisibility(0);
        }
        if (w4.L(mVar.i().trim(), q3.e(R.string.document_editor))) {
            str = YoutubeVideoKeyEnum.DOCUMENT_EDITOR_SCREEN.getKey();
        } else if (w4.L(mVar.i().trim(), q3.e(R.string.passport_photo))) {
            str = YoutubeVideoKeyEnum.ID_PHOTO_EDITOR_SCREEN.getKey();
        } else {
            str = null;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.component_help_button);
        if (imageView != null) {
            Activity l10 = com.cv.lufick.common.helper.e0.l(imageView);
            if (l10 != null) {
                imageView.setImageDrawable(k2.o(CommunityMaterial.Icon2.cmd_help_circle, 28).k(com.lufick.globalappsmodule.theme.b.f30219c));
                bb.g(l10, str, null, imageView, null);
                if (imageView.getVisibility() == 0) {
                    ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) view.findViewById(R.id.shimmer_view_container);
                    if (shimmerFrameLayout != null) {
                        shimmerFrameLayout.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            }
            imageView.setVisibility(8);
        }
    }

    protected void P(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j jVar) {
        if (this.f14321l != null) {
            for (Object obj : this.f14322m.l()) {
                if (obj instanceof i7.k) {
                    i7.k kVar = (i7.k) obj;
                    if (kVar.f44961a == RedoUndoEnum.REDO) {
                        if (jVar.l(0)) {
                            kVar.h(true);
                        } else {
                            kVar.h(false);
                        }
                    } else if (jVar.m(0)) {
                        kVar.h(true);
                    } else {
                        kVar.h(false);
                    }
                }
                this.f14321l.T();
            }
        }
    }

    void S(tg.a aVar, RecyclerView recyclerView) {
        List<Item> l10 = aVar.l();
        int i10 = 0;
        while (true) {
            if (i10 < l10.size()) {
                if (((com.mikepenz.fastadapter.items.a) l10.get(i10)) instanceof m7.h) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        com.cv.lufick.common.misc.r.k(recyclerView, i10, R.string.color_hint, "DocColorComponent_HINT", true);
    }

    void T(tg.a aVar, RecyclerView recyclerView) {
        List<Item> l10 = aVar.l();
        int i10 = 0;
        while (true) {
            if (i10 < l10.size()) {
                if (((com.mikepenz.fastadapter.items.a) l10.get(i10)) instanceof m7.f) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        com.cv.lufick.common.misc.r.k(recyclerView, i10, R.string.edge_hint, "CROP_HINT", true);
    }

    @to.l(priority = -1, sticky = true, threadMode = ThreadMode.MAIN)
    public void changeQuickOptionVisibility(u6.y yVar) {
        new Handler().postDelayed(new e(yVar), 40L);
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
        animatorSet.setDuration(0L);
        return animatorSet;
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(u6.l lVar) {
        P((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j) this.f14319j.B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j.class));
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(u6.w wVar) {
        K(false);
    }

    @Override // n7.b
    protected int r() {
        return f14317y;
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(u6.k kVar) {
        P((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j) this.f14319j.B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j.class));
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(u6.z zVar) {
        to.c.d().u(zVar);
        S(this.f14332w, this.f14333x);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(u6.j jVar) {
        P((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j) this.f14319j.B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.j.class));
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(u6.p pVar) {
        OkBtn okBtn = this.f14327r;
        if (okBtn != null) {
            okBtn.f();
        }
        U();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(u6.a0 a0Var) {
        to.c.d().u(a0Var);
        T(this.f14332w, this.f14333x);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(u6.l0 l0Var) {
        Q();
    }

    @Override // n7.b
    protected void x() {
    }
}
