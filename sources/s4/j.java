package s4;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.bumptech.glide.load.DecodeFormat;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.lufick.common.helper.w4;
import com.ortiz.touchview.TouchImageView;
import g5.q7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* compiled from: NewBatchEditorAdapter.java */
/* loaded from: classes.dex */
public class j extends androidx.viewpager.widget.a {

    /* renamed from: h */
    private LayoutInflater f52240h;

    /* renamed from: i */
    public NewBatchEditorActivity f52241i;

    /* renamed from: j */
    private ArrayList<q7> f52242j = new ArrayList<>();

    /* renamed from: k */
    public Map<Integer, View> f52243k = new HashMap();

    public j(NewBatchEditorActivity newBatchEditorActivity) {
        this.f52241i = newBatchEditorActivity;
        this.f52240h = (LayoutInflater) newBatchEditorActivity.getSystemService("layout_inflater");
    }

    private static void f(TouchImageView touchImageView, String str) {
        int i10;
        w4.d l02 = w4.l0(str);
        int i11 = l02.f13644b;
        int i12 = l02.f13643a;
        int max = Math.max(i11, i12);
        if (max > com.cv.lufick.common.misc.i.f()) {
            i10 = (int) (Math.min(i11, i12) * (com.cv.lufick.common.misc.i.f() / max));
        } else {
            i10 = Integer.MIN_VALUE;
        }
        com.bumptech.glide.b.u(touchImageView.getContext()).c().Q0(str).q(DecodeFormat.PREFER_ARGB_8888).m0(w4.C0(str)).b0(i10).h().F0(new a(touchImageView));
    }

    public void b(int i10, MotionEvent motionEvent) {
        View view;
        Map<Integer, View> map = this.f52243k;
        if (map != null && map.size() != 0 && (view = this.f52243k.get(Integer.valueOf(i10))) != null && w4.S0(this.f52242j, i10)) {
            q7 q7Var = this.f52242j.get(i10);
            String l10 = q7Var.l();
            String f10 = q7Var.f();
            TouchImageView touchImageView = (TouchImageView) view.findViewById(R.id.touch_image_view);
            if (!TextUtils.isEmpty(l10) && !TextUtils.isEmpty(f10)) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        f(touchImageView, l10);
                        return;
                    }
                    return;
                }
                f(touchImageView, f10);
            }
        }
    }

    public void d(int i10, boolean z10) {
        View view;
        Map<Integer, View> map = this.f52243k;
        if (map != null && map.size() > 0 && (view = this.f52243k.get(Integer.valueOf(i10))) != null) {
            e(view, i10, z10);
        }
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((View) obj);
        Map<Integer, View> map = this.f52243k;
        if (map != null && map.size() > 0) {
            this.f52243k.remove(Integer.valueOf(i10));
        }
    }

    public void e(View view, int i10, boolean z10) {
        try {
            if (this.f52242j.isEmpty()) {
                return;
            }
            Map<Integer, View> map = this.f52243k;
            if (map != null) {
                map.put(Integer.valueOf(i10), view);
            }
            TouchImageView touchImageView = (TouchImageView) view.findViewById(R.id.touch_image_view);
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.refresh_progress);
            q7 q7Var = this.f52242j.get(i10);
            if (q7Var.f43348g) {
                progressBar.setVisibility(0);
            } else {
                progressBar.setVisibility(8);
            }
            if (this.f52241i.f11277w && z10) {
                f(touchImageView, q7Var.l());
            }
            touchImageView.setOnClickListener(new i());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void g(ArrayList<q7> arrayList) {
        this.f52242j = arrayList;
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f52242j.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        View inflate = this.f52240h.inflate(R.layout.inflate_batchedit_fullscreen_image_layout, viewGroup, false);
        e(inflate, i10, true);
        viewGroup.addView(inflate);
        return inflate;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    /* compiled from: NewBatchEditorAdapter.java */
    /* loaded from: classes.dex */
    public class a extends q3.c<Bitmap> {

        /* renamed from: d */
        final /* synthetic */ TouchImageView f52244d;

        a(TouchImageView touchImageView) {
            this.f52244d = touchImageView;
        }

        @Override // q3.h
        /* renamed from: b */
        public void a(Bitmap bitmap, r3.f<? super Bitmap> fVar) {
            this.f52244d.setImageBitmap(bitmap);
        }

        @Override // q3.h
        public void f(Drawable drawable) {
        }
    }

    public static /* synthetic */ void c(View view) {
    }
}
