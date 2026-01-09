package h8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import java.util.Collection;
import java.util.List;
import sg.b;
/* compiled from: GalleryBottomSheet.kt */
/* loaded from: classes2.dex */
public final class g extends l6.a {

    /* renamed from: a */
    private NewGalleryActivity f44343a;

    /* renamed from: b */
    private j6.j f44344b;

    /* compiled from: GalleryBottomSheet.kt */
    /* loaded from: classes2.dex */
    public static final class a extends b.f<g> {

        /* renamed from: b */
        private LinearLayout f44345b;

        /* renamed from: c */
        private RelativeLayout f44346c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View itemView) {
            super(itemView);
            kotlin.jvm.internal.r.g(itemView, "itemView");
            this.f44345b = (LinearLayout) itemView.findViewById(R.id.loading_progress_layout);
            this.f44346c = (RelativeLayout) itemView.findViewById(R.id.new_gallery_bottom_sheet);
        }

        public static final void f(g gVar, a aVar) {
            RecyclerView v10 = gVar.h().v();
            kotlin.jvm.internal.r.f(v10, "getDSBottomSheetRecycleView(...)");
            v10.setAdapter(gVar.f().q0().a());
            aVar.f44346c.getLayoutParams().height = -2;
            aVar.f44345b.setVisibility(8);
            v10.t1(gVar.g());
        }

        public static final boolean g(g gVar, View view, sg.c cVar, i8.c cVar2, int i10) {
            gVar.f().C0().setText(cVar2.h() + '(' + cVar2.g() + ')');
            gVar.f().r0().t1(0);
            gVar.f().d1(cVar2.f());
            gVar.f().f14997s.F0(String.valueOf(cVar2.f()));
            gVar.h().r();
            return true;
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void bindView(g galleryBottomSheet, List<?> payloads) {
            kotlin.jvm.internal.r.g(galleryBottomSheet, "galleryBottomSheet");
            kotlin.jvm.internal.r.g(payloads, "payloads");
            this.f44346c.getLayoutParams().height = -1;
            this.f44345b.setVisibility(0);
            this.itemView.post(new e(galleryBottomSheet, this));
            galleryBottomSheet.f().q0().a().q0(new f(galleryBottomSheet));
        }

        @Override // sg.b.f
        /* renamed from: h */
        public void unbindView(g item) {
            kotlin.jvm.internal.r.g(item, "item");
        }
    }

    public g(NewGalleryActivity activity, j6.j dsBottomSheet) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(dsBottomSheet, "dsBottomSheet");
        this.f44343a = activity;
        this.f44344b = dsBottomSheet;
    }

    public final NewGalleryActivity f() {
        return this.f44343a;
    }

    public final int g() {
        List i02;
        try {
            Collection<i8.c> values = this.f44343a.f14996r.values();
            kotlin.jvm.internal.r.f(values, "<get-values>(...)");
            i02 = yj.z.i0(values);
            int size = i02.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((i8.c) i02.get(i10)).f() == this.f44343a.o0()) {
                    return i10 + 1;
                }
            }
            return 0;
        } catch (Exception e10) {
            o6.a.h(e10);
            return 0;
        }
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.new_gallery_bsheet;
    }

    @Override // sg.l
    public int getType() {
        return R.id.new_gallery_bottom_sheet;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public RecyclerView.e0 getViewHolder(View v10) {
        kotlin.jvm.internal.r.g(v10, "v");
        return new a(v10);
    }

    public final j6.j h() {
        return this.f44344b;
    }
}
