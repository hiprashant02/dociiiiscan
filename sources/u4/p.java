package u4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.docscanner.cameraX.IDCardEnum;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.model.PostFinishData;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.model.EDITING_MODE;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: IDCaptureMode.java */
/* loaded from: classes2.dex */
public class p extends f {

    /* renamed from: v */
    private IDCardEnum f53405v;

    /* renamed from: w */
    private RelativeLayout f53406w;

    /* renamed from: x */
    private Chip f53407x;

    /* renamed from: y */
    private ImageView f53408y;

    /* renamed from: z */
    private ScrollView f53409z;

    /* compiled from: IDCaptureMode.java */
    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ObjectAnimator f53410a;

        a(ObjectAnimator objectAnimator) {
            p.this = r1;
            this.f53410a = objectAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            p.this.f53408y.setImageResource(R.drawable.square_line);
            this.f53410a.start();
        }
    }

    public p(NewCameraXActivity newCameraXActivity) {
        super(newCameraXActivity);
        this.f53405v = IDCardEnum.ONE_SIDE_ID_CARD;
        this.f53407x = (Chip) this.f53380a.findViewById(R.id.id_card_txt);
        this.f53408y = (ImageView) this.f53380a.findViewById(R.id.id_card_img);
        this.f53406w = (RelativeLayout) this.f53380a.findViewById(R.id.rectangle_view);
        this.f53409z = (ScrollView) this.f53380a.findViewById(R.id.parent_id_card_layout);
    }

    public /* synthetic */ void t0(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        this.f53405v = IDCardEnum.ONE_SIDE_ID_CARD;
        F();
        this.f53409z.setVisibility(8);
    }

    public /* synthetic */ void u0(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        this.f53405v = IDCardEnum.TWO_SIDE_ID_CARD;
        F();
        this.f53409z.setVisibility(8);
    }

    public /* synthetic */ void v0(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        this.f53409z.setVisibility(8);
    }

    public /* synthetic */ void w0(t4.a aVar, View view) {
        super.D(aVar);
    }

    private void x0() {
        try {
            if (j()) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f53408y, "scaleX", 1.0f, 0.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f53408y, "scaleX", 0.0f, 1.0f);
                ofFloat.setInterpolator(new DecelerateInterpolator());
                ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                ofFloat.addListener(new a(ofFloat2));
                ofFloat.start();
                this.f53407x.setText(q3.e(R.string.second_page));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void y0(View.OnClickListener onClickListener) {
        IconicsImageView iconicsImageView = (IconicsImageView) this.f53380a.findViewById(R.id.close_img);
        iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon.cmd_close).D(9).m(R.color.white));
        this.f53409z.setVisibility(0);
        ((MaterialButton) this.f53380a.findViewById(R.id.one_side_id_btn)).setOnClickListener(new m(this, onClickListener));
        ((MaterialButton) this.f53380a.findViewById(R.id.two_side_id_btn)).setOnClickListener(new n(this, onClickListener));
        iconicsImageView.setOnClickListener(new o(this, onClickListener));
    }

    @Override // u4.j
    public boolean B() {
        if (com.cv.docscanner.cameraX.j.k() == CameraCropOptionItems.DISPLAY_DIALOG) {
            return true;
        }
        return false;
    }

    @Override // u4.j
    public void C() {
        if (this.f53405v == IDCardEnum.TWO_SIDE_ID_CARD) {
            if (this.f53386g.size() >= 2) {
                Toast.makeText(this.f53380a, q3.e(R.string.you_select_two_side_id_card), 0).show();
            }
        } else if (this.f53386g.size() >= 1) {
            Toast.makeText(this.f53380a, q3.e(R.string.you_selected_one_side_id_card), 0).show();
        }
    }

    @Override // u4.f, u4.j
    public void D(t4.a aVar) {
        F();
        if (this.f53387h) {
            y0(new l(this, aVar));
        } else {
            super.D(aVar);
        }
    }

    @Override // u4.f, u4.j
    public void E() {
        super.E();
        this.f53409z.setVisibility(8);
    }

    @Override // u4.j
    public void F() {
        if (this.f53405v == IDCardEnum.TWO_SIDE_ID_CARD) {
            if (this.f53386g.size() == 0) {
                this.f53407x.setText(q3.e(R.string.front_page));
            } else {
                this.f53407x.setText(q3.e(R.string.second_page));
            }
            this.f53407x.setVisibility(0);
        }
    }

    @Override // u4.j
    public int d() {
        if (this.f53405v == IDCardEnum.TWO_SIDE_ID_CARD) {
            return 2;
        }
        return 1;
    }

    @Override // u4.j
    public boolean j() {
        if (this.f53385f != null) {
            return true;
        }
        if (this.f53405v == IDCardEnum.TWO_SIDE_ID_CARD) {
            if (this.f53386g.size() < 2) {
                return true;
            }
            return false;
        } else if (this.f53386g.size() < 1) {
            return true;
        } else {
            return false;
        }
    }

    @Override // u4.j
    public void m(com.cv.lufick.common.model.p pVar) {
        super.m(pVar);
        x0();
    }

    @Override // u4.j
    public void w(Bundle bundle) {
        super.w(bundle);
        try {
            this.f53405v = IDCardEnum.valueOf(bundle.getString("SELECTED_ID_CARD_OPTION", this.f53405v.name()));
        } catch (Exception unused) {
            this.f53405v = IDCardEnum.ONE_SIDE_ID_CARD;
        }
    }

    @Override // u4.j
    public void x(PostFinishData postFinishData) {
        if (e().size() == 0) {
            Toast.makeText(this.f53380a, q3.e(R.string.no_items_found), 1).show();
            return;
        }
        super.x(postFinishData);
        ImageActivity.J0(this.f53380a, e(), g().A(), EDITING_MODE.DEFAULT_PHOTO_EDITING);
        this.f53380a.finish();
    }

    @Override // u4.j
    public void y(Bundle bundle) {
        super.y(bundle);
        bundle.putString("SELECTED_ID_CARD_OPTION", this.f53405v.name());
    }
}
