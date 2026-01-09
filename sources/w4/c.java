package w4;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.p;
import java.util.List;
import sg.b;
/* compiled from: DocImagesModel.java */
/* loaded from: classes2.dex */
public class c extends com.mikepenz.fastadapter.items.a<c, a> {

    /* renamed from: a  reason: collision with root package name */
    p f54120a;

    public p f() {
        return this.f54120a;
    }

    public String g() {
        return this.f54120a.Q().getPath();
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.doc_images;
    }

    @Override // sg.l
    public int getType() {
        return R.id.doc_image_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public a getViewHolder(View view) {
        return new a(view);
    }

    public void i(p pVar) {
        this.f54120a = pVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DocImagesModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<c> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f54121b;

        /* renamed from: c  reason: collision with root package name */
        CheckBox f54122c;

        public a(View view) {
            super(view);
            this.f54121b = (ImageView) view.findViewById(R.id.doc_image);
            this.f54122c = (CheckBox) view.findViewById(R.id.select_image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(c cVar, List<Object> list) {
            com.bumptech.glide.b.u(this.f54121b.getContext()).u(cVar.g()).m0(w4.C0(cVar.g())).I0(this.f54121b);
            this.f54122c.setClickable(false);
            if (cVar.isSelected()) {
                this.f54122c.setChecked(true);
            } else {
                this.f54122c.setChecked(false);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(c cVar) {
        }
    }
}
