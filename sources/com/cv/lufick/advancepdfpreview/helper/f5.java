package com.cv.lufick.advancepdfpreview.helper;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: PdfPagesViewModel.java */
/* loaded from: classes2.dex */
public class f5 extends com.mikepenz.fastadapter.items.a<f5, a> implements bh.a<f5, sg.l> {

    /* renamed from: a  reason: collision with root package name */
    String f12792a;

    /* renamed from: b  reason: collision with root package name */
    Activity f12793b;

    /* renamed from: c  reason: collision with root package name */
    y5.m f12794c;

    /* compiled from: PdfPagesViewModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<f5> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f12795b;

        /* renamed from: c  reason: collision with root package name */
        TextView f12796c;

        /* renamed from: d  reason: collision with root package name */
        ProgressBar f12797d;

        /* renamed from: e  reason: collision with root package name */
        public RelativeLayout f12798e;

        /* renamed from: f  reason: collision with root package name */
        public RelativeLayout f12799f;

        /* renamed from: g  reason: collision with root package name */
        LinearLayout f12800g;

        /* renamed from: h  reason: collision with root package name */
        LinearLayout f12801h;

        /* renamed from: i  reason: collision with root package name */
        public FrameLayout f12802i;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PdfPagesViewModel.java */
        /* renamed from: com.cv.lufick.advancepdfpreview.helper.f5$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0279a implements com.bumptech.glide.request.g<Drawable> {
            C0279a() {
            }

            @Override // com.bumptech.glide.request.g
            /* renamed from: a */
            public boolean b(Drawable drawable, Object obj, q3.h<Drawable> hVar, DataSource dataSource, boolean z10) {
                a.this.f12797d.setVisibility(8);
                a.this.f12795b.setVisibility(0);
                return false;
            }

            @Override // com.bumptech.glide.request.g
            public boolean c(GlideException glideException, Object obj, q3.h<Drawable> hVar, boolean z10) {
                a.this.f12797d.setVisibility(8);
                a.this.f12795b.setVisibility(0);
                return false;
            }
        }

        public a(View view) {
            super(view);
            this.f12795b = (ImageView) view.findViewById(R.id.imageView);
            this.f12796c = (TextView) view.findViewById(R.id.name_txt);
            this.f12797d = (ProgressBar) view.findViewById(R.id.progress_bar);
            this.f12798e = (RelativeLayout) view.findViewById(R.id.close_btn);
            this.f12801h = (LinearLayout) view.findViewById(R.id.restore_btn);
            this.f12799f = (RelativeLayout) view.findViewById(R.id.rotate_btn);
            this.f12802i = (FrameLayout) view.findViewById(R.id.restore_layout);
            this.f12800g = (LinearLayout) view.findViewById(R.id.delete_rotate_layout);
        }

        private void d(String str, f5 f5Var) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.bumptech.glide.b.t(f5Var.f12793b).u(str).K0(new C0279a()).m0(com.cv.lufick.common.helper.w4.C0(str)).g(com.bumptech.glide.load.engine.i.f9683d).p().I0(this.f12795b);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(f5 f5Var, List<Object> list) {
            this.f12797d.setVisibility(0);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f5Var.f12792a);
            sb2.append("?pageNo=");
            sb2.append(f5Var.f12794c.f55133a - 1);
            sb2.append("?angle=");
            sb2.append(f5Var.f12794c.f55135c);
            d(sb2.toString(), f5Var);
            this.f12796c.setText(String.valueOf(f5Var.f12794c.f55133a));
            if (f5Var.f12794c.f55134b) {
                this.f12802i.setVisibility(0);
                this.f12800g.setVisibility(8);
                this.f12801h.setVisibility(0);
                return;
            }
            this.f12800g.setVisibility(0);
            this.f12802i.setVisibility(8);
            this.f12801h.setVisibility(8);
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void unbindView(f5 f5Var) {
            this.f12797d.setVisibility(8);
        }
    }

    public f5(Activity activity, y5.m mVar, String str) {
        this.f12792a = str;
        this.f12793b = activity;
        this.f12794c = mVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pdf_page_adjustment_view_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    @Override // bh.a
    public boolean isDraggable() {
        return true;
    }
}
