package c8;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.lufick.common.enums.StickerOpenMode;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.StickerModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.btn.OkBtn;
import g5.s9;
import java.io.File;
import l7.h;
import m7.o;
/* compiled from: SignatureComponentView.java */
/* loaded from: classes2.dex */
public class e extends n7.b<b> {

    /* renamed from: j  reason: collision with root package name */
    private OkBtn f7976j;

    /* renamed from: k  reason: collision with root package name */
    b f7977k;

    /* renamed from: l  reason: collision with root package name */
    Context f7978l;

    /* renamed from: m  reason: collision with root package name */
    RelativeLayout f7979m;

    /* renamed from: n  reason: collision with root package name */
    s9 f7980n;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(File file) {
        if (file != null) {
            L(file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        this.f7980n.O();
    }

    private void K() {
        this.f7976j.setOnClickListener(new View.OnClickListener() { // from class: c8.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.this.I(view);
            }
        });
        this.f7980n.M(this.f7979m);
    }

    private void L(File file) {
        StickerModel stickerModel = new StickerModel(file);
        stickerModel.f14118e = false;
        this.f7977k.N().z(new o(stickerModel, StickerOpenMode.SIGNATURE));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.b
    /* renamed from: J */
    public void v(Context context, View view, b bVar) {
        super.v(context, view, bVar);
        this.f7978l = context;
        this.f7977k = bVar;
        this.f7976j = (OkBtn) view.findViewById(R.id.component_okbutton);
        this.f7979m = (RelativeLayout) view.findViewById(R.id.sign_root_layout);
        this.f7980n = new s9(context, view, true, new s9.d() { // from class: c8.c
            @Override // g5.s9.d
            public final void a(File file) {
                e.this.H(file);
            }
        });
        B(view, YoutubeVideoKeyEnum.SIGNATURE_SCREEN.getKey());
        K();
    }

    @Override // n7.b
    protected Animator m(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "translationY", 0.0f, 20.0f));
        animatorSet.addListener(new h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected Animator n(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "translationY", 20.0f, 0.0f));
        animatorSet.addListener(new h(view, new View[0]));
        animatorSet.setDuration(300L);
        return animatorSet;
    }

    @Override // n7.b
    protected int r() {
        return R.layout.activity_signature;
    }

    @Override // n7.b
    protected void x() {
    }
}
