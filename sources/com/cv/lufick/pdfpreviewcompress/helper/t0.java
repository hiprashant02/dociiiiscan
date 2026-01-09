package com.cv.lufick.pdfpreviewcompress.helper;

import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.ScaleTypeOptions;
import com.cv.lufick.common.helper.b3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.c0;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import com.xw.repo.BubbleSeekBar;
/* compiled from: ScaleTypeUIHandler.java */
/* loaded from: classes2.dex */
public class t0 {

    /* renamed from: a */
    CompressedPDFActivity f15270a;

    /* renamed from: b */
    l8.h f15271b;

    /* renamed from: c */
    m0 f15272c;

    /* renamed from: d */
    public ScaleTypeOptions f15273d = ScaleTypeOptions.SCALE_TYPE_DEFAULT;

    public t0(CompressedPDFActivity compressedPDFActivity, m0 m0Var) {
        this.f15270a = compressedPDFActivity;
        this.f15271b = compressedPDFActivity.f15097c;
        this.f15272c = m0Var;
        j();
    }

    private void e() {
        this.f15272c.f15218h.getConfigBuilder().f(0.0f).e(10.0f).g(this.f15273d.getProgressValue()).i(10).s(androidx.core.content.b.getColor(this.f15270a, R.color.white)).h(com.lufick.globalappsmodule.theme.b.f30219c).o(com.lufick.globalappsmodule.theme.b.f30219c).n().j(androidx.core.content.b.getColor(this.f15270a, R.color.white)).l(14).p(8).q(12).r(18).a(com.lufick.globalappsmodule.theme.b.f30219c).b(18).k(2).c();
        this.f15272c.f15218h.setOnProgressChangedListener(new a());
        this.f15272c.f15218h.setCustomSectionTextArray(new s0(this));
        this.f15272c.f15218h.setVisibility(0);
    }

    public static boolean f() {
        try {
            boolean d10 = w4.G0().d("SCALE_TYPE_AUTO_FIT_CLICKED_KEY", false);
            long h10 = w4.G0().h("INTERNAL_PDF_ACTIVITY_OPEN_TIME_KEY", 0L);
            if (d10 && h10 >= 5) {
                return false;
            }
            return true;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public /* synthetic */ boolean g(View view, sg.c cVar, sg.l lVar, int i10) {
        return this.f15270a.f15113s;
    }

    public /* synthetic */ boolean h(View view, sg.c cVar, sg.l lVar, int i10) {
        if (!lVar.isSelected()) {
            this.f15272c.f15218h.setVisibility(8);
            return false;
        }
        if (lVar instanceof com.cv.lufick.common.model.c0) {
            c0.a aVar = ((com.cv.lufick.common.model.c0) lVar).f13805a;
            if (aVar instanceof ScaleTypeOptions) {
                ScaleTypeOptions scaleTypeOptions = (ScaleTypeOptions) aVar;
                if (this.f15273d != scaleTypeOptions) {
                    if (scaleTypeOptions == ScaleTypeOptions.SCALE_TYPE_AUTO_FIT) {
                        w4.G0().k("SCALE_TYPE_AUTO_FIT_CLICKED_KEY", true);
                        w4.G0().o("pdf_page_size", "Auto size");
                        Toast.makeText(this.f15270a, q3.e(R.string.auto_size_short_info), 1).show();
                    } else if (TextUtils.equals(w4.G0().i("pdf_page_size"), "Auto size")) {
                        w4.G0().o("pdf_page_size", "A4");
                        Toast.makeText(this.f15270a, (int) R.string.page_size_set_to_a4, 0).show();
                    }
                    this.f15270a.b0();
                    this.f15273d = scaleTypeOptions;
                }
                this.f15272c.f15218h.setVisibility(8);
                if (scaleTypeOptions == ScaleTypeOptions.SCALE_TYPE_SMALL_SIZE) {
                    e();
                }
            }
        }
        return false;
    }

    public /* synthetic */ SparseArray i(int i10, SparseArray sparseArray) {
        sparseArray.clear();
        sparseArray.put(0, this.f15270a.getString(R.string.small_size));
        sparseArray.put(10, this.f15270a.getString(R.string.larg_size));
        return sparseArray;
    }

    public void d(RecyclerView recyclerView) {
        j();
        recyclerView.setVisibility(0);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        RecyclerView.o linearLayoutManager = new LinearLayoutManager(this.f15270a, 0, false);
        aVar.r(this.f15271b.a());
        recyclerView.setAdapter(l02);
        recyclerView.setLayoutManager(linearLayoutManager);
        l02.y0(true);
        l02.z0(true);
        l02.p0(false);
        l02.m0(false);
        l02.s0(new q0(this));
        l02.q0(new r0(this));
        for (int i10 = 0; i10 < aVar.l().size(); i10++) {
            try {
                if ((aVar.m(i10) instanceof com.cv.lufick.common.model.c0) && ((com.cv.lufick.common.model.c0) aVar.m(i10)).f13805a == this.f15273d) {
                    ((yg.a) l02.A(yg.a.class)).z(i10, true);
                    return;
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
    }

    public void j() {
        try {
            if (b3.h()) {
                this.f15273d = ScaleTypeOptions.SCALE_TYPE_AUTO_FIT;
            } else if (this.f15273d == ScaleTypeOptions.SCALE_TYPE_AUTO_FIT) {
                this.f15273d = ScaleTypeOptions.SCALE_TYPE_DEFAULT;
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* compiled from: ScaleTypeUIHandler.java */
    /* loaded from: classes2.dex */
    public class a implements BubbleSeekBar.k {
        a() {
            t0.this = r1;
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
            t0 t0Var = t0.this;
            ScaleTypeOptions scaleTypeOptions = t0Var.f15273d;
            if ((scaleTypeOptions instanceof ScaleTypeOptions) && scaleTypeOptions == ScaleTypeOptions.SCALE_TYPE_SMALL_SIZE) {
                if (t0Var.f15270a.f15113s) {
                    bubbleSeekBar.setProgress(scaleTypeOptions.getProgressValue());
                } else if (f10 > 0.0d) {
                    scaleTypeOptions.setProgressValue(f10);
                    t0.this.f15270a.b0();
                }
            }
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void a(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void c(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }
    }
}
