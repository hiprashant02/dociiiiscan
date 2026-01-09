package i5;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.common.i;
import com.cv.docscanner.common.j;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.w0;
import com.cv.lufick.common.model.e0;
import com.google.android.material.card.MaterialCardView;
import java.util.Collections;
import java.util.List;
import r3.f;
/* compiled from: MovableImageAdapter.java */
/* loaded from: classes2.dex */
public class b extends RecyclerView.Adapter<c> implements i {

    /* renamed from: d  reason: collision with root package name */
    private List<e0> f44888d;

    /* renamed from: e  reason: collision with root package name */
    private Context f44889e;

    /* renamed from: f  reason: collision with root package name */
    public InterfaceC0569b f44890f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MovableImageAdapter.java */
    /* loaded from: classes2.dex */
    public class a extends q3.b {

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ c f44891i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ImageView imageView, c cVar) {
            super(imageView);
            this.f44891i = cVar;
        }

        @Override // q3.e, q3.h
        /* renamed from: s */
        public void a(Bitmap bitmap, f fVar) {
            super.a(bitmap, fVar);
            this.f44891i.f44893b.setImageBitmap(bitmap);
        }
    }

    /* compiled from: MovableImageAdapter.java */
    /* renamed from: i5.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0569b {
        void c();
    }

    public b(Context context, InterfaceC0569b interfaceC0569b) {
        this.f44889e = context;
        this.f44890f = interfaceC0569b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f44888d.size();
    }

    @Override // com.cv.docscanner.common.i
    public void i(int i10, int i11) {
        if (i10 < i11) {
            int i12 = i10;
            while (i12 < i11) {
                int i13 = i12 + 1;
                Collections.swap(this.f44888d, i12, i13);
                i12 = i13;
            }
        } else {
            for (int i14 = i10; i14 > i11; i14--) {
                Collections.swap(this.f44888d, i14, i14 - 1);
            }
        }
        notifyItemMoved(i10, i11);
        InterfaceC0569b interfaceC0569b = this.f44890f;
        if (interfaceC0569b != null) {
            interfaceC0569b.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: j */
    public void onBindViewHolder(c cVar, int i10) {
        com.bumptech.glide.b.u(this.f44889e).c().N0(this.f44888d.get(i10).a().Q()).m0(w4.B0(this.f44888d.get(i10).a().Q())).d0(R.drawable.img_placeholder_160x160).F0(new a(cVar.f44893b, cVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: k */
    public c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.movable_item, viewGroup, false));
    }

    public void l(List<e0> list) {
        this.f44888d = list;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MovableImageAdapter.java */
    /* loaded from: classes2.dex */
    public static class c extends RecyclerView.e0 implements View.OnLongClickListener, j {

        /* renamed from: b  reason: collision with root package name */
        private ImageView f44893b;

        /* renamed from: c  reason: collision with root package name */
        private MaterialCardView f44894c;

        c(View view) {
            super(view);
            this.f44893b = (ImageView) view.findViewById(R.id.movable_image);
            MaterialCardView materialCardView = (MaterialCardView) view.findViewById(R.id.img_card_view);
            this.f44894c = materialCardView;
            materialCardView.setOnLongClickListener(this);
        }

        @Override // com.cv.docscanner.common.j
        public void a() {
            try {
                to.c.d().p(new w0(0, true));
            } catch (Exception unused) {
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return true;
        }

        @Override // com.cv.docscanner.common.j
        public void b() {
        }
    }

    @Override // com.cv.docscanner.common.i
    public void e(int i10) {
    }
}
