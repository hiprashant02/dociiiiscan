package com.cv.docscanner.views;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.BulletSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.cv.docscanner.R;
import com.cv.docscanner.model.IntroInfoDialogModel;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: IntroInfoDialog.java */
/* loaded from: classes2.dex */
public class r extends Fragment implements o7.c {

    /* renamed from: a  reason: collision with root package name */
    private o7.d f12592a;

    /* renamed from: b  reason: collision with root package name */
    Button f12593b;

    /* renamed from: c  reason: collision with root package name */
    IconicsImageView f12594c;

    /* renamed from: d  reason: collision with root package name */
    ImageView f12595d;

    /* renamed from: e  reason: collision with root package name */
    TextView f12596e;

    /* renamed from: f  reason: collision with root package name */
    TextView f12597f;

    /* renamed from: g  reason: collision with root package name */
    View f12598g;

    /* renamed from: h  reason: collision with root package name */
    View f12599h;

    /* renamed from: i  reason: collision with root package name */
    View f12600i;

    private void B(final Bundle bundle) {
        this.f12593b.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.this.x(bundle, view);
            }
        });
        this.f12594c.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.this.z(view);
            }
        });
    }

    private void C() {
        IntroInfoDialogModel introInfoDialogModel;
        Bundle arguments = getArguments();
        if (arguments != null && (introInfoDialogModel = (IntroInfoDialogModel) arguments.getParcelable("info_dialog_key")) != null) {
            this.f12596e.setText(introInfoDialogModel.dialogTitle);
            this.f12597f.setText(v(introInfoDialogModel.dialogDescription));
            this.f12595d.setImageResource(introInfoDialogModel.dialogImage);
            int i10 = introInfoDialogModel.color;
            View view = this.f12598g;
            if (i10 == 0) {
                i10 = com.lufick.globalappsmodule.theme.b.d();
            }
            view.setBackgroundColor(i10);
        }
    }

    private void D() {
        View view = this.f12600i;
        if (view != null && this.f12599h != null) {
            view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            this.f12599h.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fragment_slide_in_up));
        }
    }

    private void u() {
        View view;
        if (this.f12600i != null && (view = this.f12599h) != null) {
            view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), R.anim.fragment_slide_out_down));
            View view2 = this.f12600i;
            view2.startAnimation(AnimationUtils.loadAnimation(view2.getContext(), R.anim.fade_out));
        }
    }

    public static SpannableString v(String str) {
        SpannableString spannableString = new SpannableString(str);
        int i10 = 0;
        for (String str2 : str.split("\n")) {
            int length = str2.length() + i10;
            spannableString.setSpan(new BulletSpan(15), i10, length, 33);
            i10 = length + 1;
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Bundle bundle) {
        o7.d dVar = this.f12592a;
        if (dVar != null) {
            dVar.c(bundle);
            o(this.f12592a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(final Bundle bundle, View view) {
        u();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.cv.docscanner.views.p
            @Override // java.lang.Runnable
            public final void run() {
                r.this.w(bundle);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        o7.d dVar = this.f12592a;
        if (dVar != null) {
            dVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(View view) {
        u();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.cv.docscanner.views.q
            @Override // java.lang.Runnable
            public final void run() {
                r.this.y();
            }
        }, 300L);
    }

    @Override // o7.c
    public boolean b(o7.d dVar) {
        if (dVar != null) {
            try {
                this.f12592a.d();
                return false;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    @Override // o7.c
    public void d(o7.d dVar) {
        this.f12592a = dVar;
    }

    @Override // o7.c
    public boolean h(MenuItem menuItem, o7.d dVar) {
        return false;
    }

    @Override // o7.c
    public boolean o(o7.d dVar) {
        if (dVar != null) {
            try {
                this.f12592a.d();
                return false;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.intro_info_layout, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f12593b = (Button) requireView().findViewById(R.id.continue_button);
        this.f12594c = (IconicsImageView) requireView().findViewById(R.id.cancel_button);
        this.f12595d = (ImageView) requireView().findViewById(R.id.image_view);
        this.f12596e = (TextView) requireView().findViewById(R.id.dialog_title);
        this.f12597f = (TextView) requireView().findViewById(R.id.dialog_sub_title);
        this.f12598g = requireView().findViewById(R.id.dialog_image_bg_card);
        this.f12599h = requireView().findViewById(R.id.dialog_parent_layout);
        this.f12600i = requireView().findViewById(R.id.intro_info_id);
        try {
            D();
            B(bundle);
            C();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
