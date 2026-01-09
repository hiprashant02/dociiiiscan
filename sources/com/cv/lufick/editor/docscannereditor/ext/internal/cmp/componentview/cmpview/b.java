package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.DoodleBrushModeEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.BrushState;
/* compiled from: BrushSettingsViewHelper.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private LinearLayout f14258a;

    /* renamed from: b  reason: collision with root package name */
    private SeekSlider f14259b;

    /* renamed from: c  reason: collision with root package name */
    private SeekSlider f14260c;

    /* renamed from: d  reason: collision with root package name */
    private SeekSlider f14261d;

    /* renamed from: e  reason: collision with root package name */
    private float f14262e;

    /* renamed from: f  reason: collision with root package name */
    private float f14263f;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f14264g;

    /* renamed from: h  reason: collision with root package name */
    private View f14265h;

    /* renamed from: i  reason: collision with root package name */
    private View f14266i;

    /* renamed from: j  reason: collision with root package name */
    BrushState f14267j;

    /* renamed from: k  reason: collision with root package name */
    l7.g f14268k;

    /* renamed from: l  reason: collision with root package name */
    SeekSlider.a f14269l = new a();

    /* compiled from: BrushSettingsViewHelper.java */
    /* loaded from: classes2.dex */
    class a implements SeekSlider.a {
        a() {
        }

        @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
        public void b(SeekSlider seekSlider, float f10) {
            int id2 = seekSlider.getId();
            if (id2 == R.id.seekBar1) {
                if (b.this.f14267j.getCurrentMode() == DoodleBrushModeEnum.STAMP) {
                    b.this.f14267j.setStampSize(f10);
                } else {
                    b.this.f14267j.setBrushSize(f10);
                }
            } else if (id2 == R.id.seekBar2) {
                if (b.this.f14267j.getCurrentMode() == DoodleBrushModeEnum.STAMP) {
                    b.this.f14267j.setStampHardness(f10);
                } else {
                    b.this.f14267j.setBrushHardness(f10);
                }
            } else if (id2 == R.id.seekBar3) {
                b.this.f14267j.setBrushAlpha((int) f10);
            }
            if (b.this.f14267j.getCurrentMode() != DoodleBrushModeEnum.STAMP) {
                b.this.f14266i.setBackgroundColor(q3.b(R.color.black_20));
                b.this.f14265h.setVisibility(0);
                b.this.f14264g.setImageBitmap(new h7.a(b.this.f14267j.getBrush(), b.this.f14268k).a());
            }
        }

        @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SeekSlider.a
        public void c(SeekSlider seekSlider, float f10) {
            if (b.this.f14265h != null) {
                b.this.f14265h.setVisibility(8);
            }
            if (b.this.f14266i != null) {
                b.this.f14266i.setBackgroundColor(0);
            }
        }
    }

    public b(View view, BrushState brushState) {
        this.f14267j = brushState;
        f(brushState);
        Rect A = ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n) brushState.getStateModel(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n.class)).A();
        this.f14262e = 1.0f / Math.min(A.width(), A.height());
        this.f14263f = 60.0f / Math.max(Math.min(A.width(), A.height()), 1024);
        this.f14264g = (ImageView) view.findViewById(R.id.brush_showcase);
        this.f14258a = (LinearLayout) view.findViewById(R.id.adjust_layout);
        this.f14265h = view.findViewById(R.id.showcase_container);
        this.f14266i = view.findViewById(R.id.rootView);
        SeekSlider seekSlider = (SeekSlider) view.findViewById(R.id.seekBar1);
        this.f14259b = seekSlider;
        seekSlider.setOnSeekBarChangeListener(this.f14269l);
        SeekSlider seekSlider2 = (SeekSlider) view.findViewById(R.id.seekBar2);
        this.f14260c = seekSlider2;
        seekSlider2.setOnSeekBarChangeListener(this.f14269l);
        SeekSlider seekSlider3 = (SeekSlider) view.findViewById(R.id.seekBar3);
        this.f14261d = seekSlider3;
        seekSlider3.setOnSeekBarChangeListener(this.f14269l);
        h();
        this.f14258a.setVisibility(8);
    }

    public void d() {
        LinearLayout linearLayout = this.f14258a;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    public boolean e() {
        LinearLayout linearLayout = this.f14258a;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public void f(BrushState brushState) {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l lVar = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l) brushState.getSettingsModel(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.class);
        this.f14268k = new l7.g(new Rect(0, 0, g7.c.f(lVar.o()), g7.c.f(lVar.l())));
    }

    public void g() {
        h();
        LinearLayout linearLayout = this.f14258a;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    public void h() {
        this.f14259b.setMin(this.f14262e);
        this.f14259b.setMax(this.f14263f);
        this.f14259b.setSteps(120);
        DoodleBrushModeEnum currentMode = this.f14267j.getCurrentMode();
        DoodleBrushModeEnum doodleBrushModeEnum = DoodleBrushModeEnum.STAMP;
        if (currentMode == doodleBrushModeEnum) {
            this.f14259b.setValue(this.f14267j.getStampSize());
        } else {
            this.f14259b.setValue(this.f14267j.getBrushSize());
        }
        this.f14260c.setMin(0.01f);
        this.f14260c.setMax(1.0f);
        this.f14260c.setSteps(50);
        if (this.f14267j.getCurrentMode() == doodleBrushModeEnum) {
            this.f14260c.setValue(this.f14267j.getStampHardness());
        } else {
            this.f14260c.setValue(this.f14267j.getBrushHardness());
        }
        this.f14261d.setMin(3.0f);
        this.f14261d.setMax(255.0f);
        this.f14261d.setValue(this.f14267j.getBrushAlpha());
    }
}
