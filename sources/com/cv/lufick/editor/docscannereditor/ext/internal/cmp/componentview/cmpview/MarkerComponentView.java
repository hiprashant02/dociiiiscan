package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.lufick.common.helper.v2;
import com.cv.lufick.common.model.j;
import com.cv.lufick.editor.activity.PESEditActivity;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.DoodleBrushModeEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public class MarkerComponentView extends n7.b<m7.l> implements o7.a {

    /* renamed from: r */
    private static final int f14202r = 2131559055;

    /* renamed from: j */
    private m7.l f14203j;

    /* renamed from: k */
    private t7.g f14204k;

    /* renamed from: l */
    private sg.b f14205l;

    /* renamed from: m */
    private SPEHRecycler f14206m;

    /* renamed from: n */
    private b f14207n;

    /* renamed from: o */
    public int f14208o = 0;

    /* renamed from: p */
    ArrayList<com.cv.lufick.common.model.j> f14209p;

    /* renamed from: q */
    Context f14210q;

    /* loaded from: classes2.dex */
    public enum MarkerOptions implements j.a {
        MOVE(R.string.move, CommunityMaterial.Icon.cmd_cursor_move),
        MARKER(R.string.highlight, CommunityMaterial.Icon3.cmd_marker),
        ERASER(R.string.erase, CommunityMaterial.Icon.cmd_eraser),
        ADJUST(R.string.size, CommunityMaterial.Icon.cmd_arrow_expand_all),
        COLOR(R.string.color, CommunityMaterial.Icon3.cmd_palette),
        BLEND_MODES(R.string.blend_mode, CommunityMaterial.Icon.cmd_blender);
        
        public hh.a icon;
        public int name;

        MarkerOptions(int i10, hh.a aVar) {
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

        public void setNameIcon(int i10, CommunityMaterial.Icon icon) {
            this.name = i10;
            this.icon = icon;
        }
    }

    /* loaded from: classes2.dex */
    public class a implements xg.h<com.cv.lufick.common.model.j> {
        a() {
            MarkerComponentView.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<com.cv.lufick.common.model.j> cVar, com.cv.lufick.common.model.j jVar, int i10) {
            MarkerComponentView.this.K((MarkerOptions) jVar.f13883a);
            return true;
        }
    }

    private int H(MarkerOptions markerOptions) {
        for (int i10 = 0; i10 < G().size(); i10++) {
            if (G().get(i10).f13883a == markerOptions) {
                return i10;
            }
        }
        return -1;
    }

    public /* synthetic */ void I(int i10) {
        this.f14204k.setBrushColor(i10);
    }

    private void L() {
        try {
            v2.b(this.f14204k.getBrushColor(), ((PESEditActivity) this.f14210q).getSupportFragmentManager(), new i0(this));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    protected ArrayList<com.cv.lufick.common.model.j> G() {
        ArrayList<com.cv.lufick.common.model.j> arrayList = this.f14209p;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<com.cv.lufick.common.model.j> arrayList2 = new ArrayList<>();
        this.f14209p = arrayList2;
        arrayList2.add(new com.cv.lufick.common.model.j(MarkerOptions.MARKER));
        this.f14209p.add(new com.cv.lufick.common.model.j(MarkerOptions.ERASER));
        this.f14209p.add(new com.cv.lufick.common.model.j(MarkerOptions.ADJUST).withSelectable(false));
        this.f14209p.add(new com.cv.lufick.common.model.j(MarkerOptions.COLOR).withSelectable(false));
        return this.f14209p;
    }

    @Override // n7.b
    /* renamed from: J */
    public void v(Context context, View view, m7.l lVar) {
        super.v(context, view, lVar);
        this.f14210q = context;
        this.f14203j = lVar;
        t7.g N = lVar.N();
        this.f14204k = N;
        this.f14207n = new b(view, N);
        this.f14206m = (SPEHRecycler) view.findViewById(R.id.optionList);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f14205l = l02;
        this.f14206m.setAdapter(l02);
        aVar.r(G());
        this.f14205l.z0(true);
        this.f14205l.p0(false);
        this.f14205l.m0(false);
        this.f14205l.y0(true);
        this.f14205l.q0(new a());
        this.f14205l.j0(0, true);
        com.cv.lufick.common.misc.r.k(this.f14206m, H(MarkerOptions.MARKER), R.string.highlighter_tip, "HIGHLIGHT_TIP", true);
        B(view, YoutubeVideoKeyEnum.HIGHLIGHT_VIDEO.getKey());
    }

    public void K(MarkerOptions markerOptions) {
        yg.a aVar;
        int ordinal = markerOptions.ordinal();
        boolean z10 = true;
        boolean z11 = false;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                this.f14204k.setCurrentMode(DoodleBrushModeEnum.NORMAL_BRUSH);
                            }
                        } else {
                            sg.b bVar = this.f14205l;
                            if (bVar != null && (aVar = (yg.a) bVar.A(yg.a.class)) != null) {
                                aVar.o();
                                aVar.y(0);
                            }
                            this.f14204k.setCurrentMode(DoodleBrushModeEnum.NORMAL_BRUSH);
                            L();
                        }
                    }
                } else {
                    this.f14204k.setCurrentMode(DoodleBrushModeEnum.ERASE);
                }
            } else {
                this.f14204k.setCurrentMode(DoodleBrushModeEnum.NORMAL_BRUSH);
            }
            z10 = false;
        } else {
            z11 = true;
            z10 = false;
        }
        if (z10 && !this.f14207n.e()) {
            this.f14207n.g();
        } else {
            this.f14207n.d();
        }
        this.f14204k.setMoveMode(z11);
    }

    @Override // o7.a
    public void a(int i10) {
        this.f14204k.setBrushColor(i10);
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14206m.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14206m.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return f14202r;
    }

    @Override // n7.b
    public void y() {
        super.y();
    }

    @Override // n7.b
    public void z() {
        super.z();
        b bVar = this.f14207n;
        if (bVar != null) {
            bVar.d();
        }
    }

    @Override // n7.b
    protected void x() {
    }
}
