package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.RadioScrollSlider;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.ArrayList;
import org.greenrobot.eventbus.ThreadMode;
import u6.o0;
/* compiled from: CropRotateComponentView.java */
/* loaded from: classes2.dex */
public class m extends n7.b<m7.e> implements RadioScrollSlider.a {

    /* renamed from: o  reason: collision with root package name */
    private static final int f14391o = 2131559036;

    /* renamed from: j  reason: collision with root package name */
    private m7.e f14392j;

    /* renamed from: k  reason: collision with root package name */
    private RadioScrollSlider f14393k;

    /* renamed from: l  reason: collision with root package name */
    private SPEHRecycler f14394l;

    /* renamed from: m  reason: collision with root package name */
    private sg.b f14395m;

    /* renamed from: n  reason: collision with root package name */
    private TextView f14396n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CropRotateComponentView.java */
    /* loaded from: classes2.dex */
    public class a implements xg.h<i7.j> {
        a() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<i7.j> cVar, i7.j jVar, int i10) {
            int i11 = jVar.f44956a;
            if (i11 == b.f14398a) {
                w4.v("Click Rotate's flip option");
                m.this.f14392j.O();
            } else if (i11 == b.f14399b) {
                w4.v("Click Rotate's left option");
                m.this.f14392j.N(true);
            } else if (i11 == b.f14400c) {
                w4.v("Click Rotate's Right option");
                m.this.f14392j.N(false);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CropRotateComponentView.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        static int f14398a = 101;

        /* renamed from: b  reason: collision with root package name */
        static int f14399b = 102;

        /* renamed from: c  reason: collision with root package name */
        static int f14400c = 103;
    }

    private String G(float f10) {
        StringBuilder sb2;
        float round = Math.round((int) (f10 * 10.0f));
        if (round % 10.0f == 0.0f) {
            sb2 = new StringBuilder();
        } else {
            sb2 = new StringBuilder();
        }
        sb2.append(round / 10.0f);
        sb2.append("");
        return sb2.toString();
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> H() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        arrayList.add(new i7.j(R.string.flip_h, k2.i(CommunityMaterial.Icon.cmd_compare).k(com.lufick.globalappsmodule.theme.b.f30222f), b.f14398a));
        arrayList.add(new i7.j(R.string.rotate_l, k2.i(CommunityMaterial.Icon3.cmd_rotate_left).k(com.lufick.globalappsmodule.theme.b.f30222f), b.f14399b));
        arrayList.add(new i7.j(R.string.rotate_r, k2.i(CommunityMaterial.Icon3.cmd_rotate_right).k(com.lufick.globalappsmodule.theme.b.f30222f), b.f14400c));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.b
    /* renamed from: J */
    public void v(Context context, View view, m7.e eVar) {
        super.v(context, view, eVar);
        this.f14392j = eVar;
        this.f14396n = (TextView) view.findViewById(R.id.rotation_angle_label);
        RadioScrollSlider radioScrollSlider = (RadioScrollSlider) view.findViewById(R.id.slider);
        this.f14393k = radioScrollSlider;
        radioScrollSlider.setMin(-25.0f);
        this.f14393k.setMax(25.0f);
        K();
        this.f14393k.setChangeListener(this);
        int[] iArr = new int[2];
        this.f14393k.getLocationOnScreen(iArr);
        D(iArr[1]);
        this.f14394l = (SPEHRecycler) view.findViewById(R.id.titlebar_tool_list);
        tg.a aVar = new tg.a();
        this.f14395m = sg.b.l0(aVar);
        aVar.r(H());
        this.f14394l.setAdapter(this.f14395m);
        this.f14395m.z0(true);
        this.f14395m.q0(new a());
    }

    protected void K() {
        if (this.f14392j.R()) {
            this.f14393k.setValue(-this.f14392j.P());
            this.f14396n.setText(G(-this.f14392j.P()));
            return;
        }
        this.f14393k.setValue(this.f14392j.P());
        this.f14396n.setText(G(this.f14392j.P()));
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.RadioScrollSlider.a
    public void d(RadioScrollSlider radioScrollSlider, float f10, boolean z10) {
        if (this.f14392j.R()) {
            this.f14392j.S(-f10);
        } else {
            this.f14392j.S(f10);
        }
        this.f14396n.setText(G(f10));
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

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(o0.d dVar) {
        K();
    }

    @Override // n7.b
    protected int r() {
        return f14391o;
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(o0.a aVar) {
        I();
    }

    protected void I() {
    }

    @Override // n7.b
    protected void x() {
    }
}
