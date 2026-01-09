package i8;

import android.graphics.PointF;
import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.w4;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.List;
import kotlin.jvm.internal.r;
import sg.b;
/* compiled from: PickerFullImageModel.kt */
/* loaded from: classes2.dex */
public final class g extends com.mikepenz.fastadapter.items.a<g, a> {

    /* renamed from: a  reason: collision with root package name */
    private com.cv.lufick.imagepicker.a f45038a;

    /* renamed from: b  reason: collision with root package name */
    private Uri f45039b;

    public g(com.cv.lufick.imagepicker.a dialogContext, Uri data) {
        r.g(dialogContext, "dialogContext");
        r.g(data, "data");
        this.f45038a = dialogContext;
        this.f45039b = data;
    }

    public final Uri f() {
        return this.f45039b;
    }

    public final com.cv.lufick.imagepicker.a g() {
        return this.f45038a;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.full_image_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.fullimageitem;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public a getViewHolder(View v10) {
        r.g(v10, "v");
        return new a(this, v10);
    }

    /* compiled from: PickerFullImageModel.kt */
    /* loaded from: classes2.dex */
    public final class a extends b.f<g> {

        /* renamed from: b  reason: collision with root package name */
        private SubsamplingScaleImageView f45040b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f45041c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ g f45042d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar, View itemView) {
            super(itemView);
            r.g(itemView, "itemView");
            this.f45042d = gVar;
            SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) itemView.findViewById(R.id.myImage);
            this.f45040b = subsamplingScaleImageView;
            subsamplingScaleImageView.setOnStateChangedListener(new C0574a(gVar));
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void bindView(g item, List<? extends Object> payloads) {
            r.g(item, "item");
            r.g(payloads, "payloads");
            if (!w4.e(item.f(), e0.l(this.f45040b), null)) {
                this.f45040b.setImage(ImageSource.resource(R.drawable.errorimage));
                return;
            }
            this.f45040b.setOrientation(-1);
            this.f45040b.setImage(ImageSource.uri(item.f()));
        }

        @Override // sg.b.f
        /* renamed from: f */
        public void unbindView(g item) {
            r.g(item, "item");
            this.f45040b.recycle();
        }

        /* compiled from: PickerFullImageModel.kt */
        /* renamed from: i8.g$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0574a implements SubsamplingScaleImageView.OnStateChangedListener {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ g f45044b;

            C0574a(g gVar) {
                this.f45044b = gVar;
            }

            @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
            public void onScaleChanged(float f10, int i10) {
                boolean z10;
                a aVar = a.this;
                int i11 = 0;
                if (f10 <= 1.1f) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aVar.f45041c = z10;
                RecyclerView v10 = this.f45044b.g().v();
                if (!a.this.f45041c) {
                    i11 = 4;
                }
                v10.setVisibility(i11);
            }

            @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
            public void onCenterChanged(PointF pointF, int i10) {
            }
        }
    }
}
