package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.activity.PESEditActivity;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.btn.OkBtn;
import com.cv.lufick.editor.docscannereditor.view.PolygonView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.h5;
import java.io.File;
/* compiled from: CropComponentView.java */
/* loaded from: classes2.dex */
public class l extends n7.b<m7.f> {

    /* renamed from: k */
    Context f14362k;

    /* renamed from: l */
    m7.f f14363l;

    /* renamed from: m */
    private ImageButton f14364m;

    /* renamed from: n */
    private RelativeLayout f14365n;

    /* renamed from: o */
    private String f14366o;

    /* renamed from: j */
    private boolean f14361j = false;

    /* renamed from: p */
    private f0 f14367p = new f0(true);

    public /* synthetic */ void N(m7.f fVar, com.cv.lufick.common.model.p pVar, Context context) {
        try {
            String path = ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l) fVar.B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.class)).f14705p.N().getPath();
            this.f14366o = path;
            this.f14367p.L(path, pVar);
        } catch (Exception e10) {
            Toast.makeText(context, o6.a.h(e10), 0).show();
        }
    }

    public /* synthetic */ void O(View view) {
        this.f14367p.F();
    }

    public /* synthetic */ void P(View view) {
        this.f14367p.G();
    }

    public static /* synthetic */ void Q(Context context) {
        if (context instanceof PESEditActivity) {
            ((PESEditActivity) context).d0().r();
        }
    }

    public /* synthetic */ String R() {
        try {
            Bitmap d10 = com.cv.lufick.common.helper.k.d(this.f14366o, com.cv.lufick.common.misc.i.b());
            Bitmap g10 = z7.a.g(d10, this.f14367p.f14291d.getPoints(), this.f14367p.f14290c.getWidth(), this.f14367p.f14290c.getHeight());
            com.cv.lufick.common.helper.e0.T(d10);
            float f10 = this.f14367p.f14299l;
            if (f10 > 0.0f) {
                g10 = com.cv.lufick.common.helper.k.g(g10, f10);
            }
            String e10 = com.cv.lufick.common.helper.k.e(new File(this.f14366o).getName() + "_crop", g10, 80);
            com.cv.lufick.common.helper.e0.T(g10);
            if (new File(e10).exists()) {
                return e10;
            }
            throw DSException.f("Unable to save cropped file", true);
        } catch (Exception e11) {
            throw e11;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object S(OkBtn okBtn, com.cv.lufick.common.model.p pVar, com.cv.lufick.editor.activity.a aVar, m7.f fVar, Context context, m2.e eVar) {
        okBtn.c();
        if (!eVar.m() && eVar.j() != null) {
            if (pVar != null) {
                if (!TextUtils.equals(pVar.l(), h5.c(this.f14367p.f14291d.getPoints()))) {
                    pVar.d0(h5.c(this.f14367p.f14291d.getPoints()));
                }
                float m10 = pVar.m();
                float f10 = this.f14367p.f14299l;
                if (m10 != f10) {
                    pVar.e0(f10);
                }
            }
            aVar.E((String) eVar.j(), false, pVar);
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k) fVar.B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k.class)).j();
            return null;
        }
        Toast.makeText(context, o6.a.h(eVar.i()), 1).show();
        return null;
    }

    public /* synthetic */ void T(Context context, OkBtn okBtn, com.cv.lufick.common.model.p pVar, m7.f fVar, View view) {
        if (this.f14366o == null) {
            return;
        }
        f0 f0Var = this.f14367p;
        if (f0Var.f14304q) {
            Toast.makeText(context, q3.e(R.string.please_wait_processing), 0).show();
        } else if (!PolygonView.n(f0Var.f14291d.getPoints())) {
            Toast.makeText(context, q3.e(R.string.cantCrop), 0).show();
        } else {
            com.cv.lufick.editor.activity.a d02 = ((PESEditActivity) context).d0();
            okBtn.e();
            m2.e.d(new j(this)).g(new k(this, okBtn, pVar, d02, fVar, context), m2.e.f48664k);
        }
    }

    public /* synthetic */ void U(View view) {
        if (this.f14361j) {
            this.f14364m.setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_crop_free));
            this.f14367p.q();
        } else {
            this.f14364m.setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_arrow_collapse_all));
            this.f14367p.O(z7.a.e());
        }
        this.f14361j = !this.f14361j;
    }

    @Override // n7.b
    /* renamed from: V */
    public void v(Context context, View view, m7.f fVar) {
        super.v(context, view, fVar);
        this.f14362k = context;
        this.f14363l = fVar;
        w4.v("CropComponentView open");
        this.f14365n = (RelativeLayout) view.findViewById(R.id.crop_view);
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.rotate_left);
        ImageButton imageButton2 = (ImageButton) view.findViewById(R.id.rotate_right);
        OkBtn okBtn = (OkBtn) view.findViewById(R.id.component_okbutton);
        this.f14364m = (ImageButton) view.findViewById(R.id.expand_selection);
        this.f14367p.D(view);
        com.cv.lufick.common.model.p pVar = ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l) fVar.B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.class)).f14705p;
        if (pVar != null) {
            String path = pVar.N().getPath();
            this.f14366o = path;
            this.f14367p.L(path, pVar);
        } else {
            this.f14365n.postDelayed(new d(this, fVar, pVar, context), 500L);
        }
        this.f14364m.setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_crop_free));
        imageButton.setImageDrawable(k2.i(CommunityMaterial.Icon3.cmd_rotate_left));
        imageButton2.setImageDrawable(k2.i(CommunityMaterial.Icon3.cmd_rotate_right));
        imageButton.setOnClickListener(new e(this));
        imageButton2.setOnClickListener(new f(this));
        this.f14364m.postDelayed(new g(context), 600L);
        okBtn.c();
        okBtn.setOnClickListener(new h(this, context, okBtn, pVar, fVar));
        this.f14364m.setOnClickListener(new i(this));
        B(view, YoutubeVideoKeyEnum.CROP_ROTATE_KEY.getKey());
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, this.f14365n.getHeight()));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", this.f14365n.getHeight(), 0.0f));
        animatorSet.addListener(new l7.h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return R.layout.new_crop_fragment_layout;
    }

    @Override // n7.b
    protected void x() {
        f0 f0Var = this.f14367p;
        f0Var.f14299l = 0.0f;
        f0Var.E();
        q().p(new u6.z());
    }
}
