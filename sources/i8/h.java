package i8;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.imagepicker.GalleryActivity;
import com.cv.lufick.imagepicker.PickerFullImageActivity;
import java.util.ArrayList;
/* compiled from: SelectedAdapter.java */
/* loaded from: classes2.dex */
public class h extends RecyclerView.Adapter<a> {

    /* renamed from: d  reason: collision with root package name */
    Context f45045d;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<Uri> f45046e;

    /* compiled from: SelectedAdapter.java */
    /* loaded from: classes2.dex */
    public class a extends RecyclerView.e0 implements View.OnClickListener, View.OnLongClickListener {

        /* renamed from: b  reason: collision with root package name */
        ImageView f45047b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f45048c;

        /* compiled from: SelectedAdapter.java */
        /* renamed from: i8.h$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class View$OnClickListenerC0575a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h f45050a;

            View$OnClickListenerC0575a(h hVar) {
                this.f45050a = hVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.getAdapterPosition() == -1) {
                    return;
                }
                a aVar = a.this;
                h.this.f45046e.remove(aVar.getAdapterPosition());
                ((GalleryActivity) h.this.f45045d).a0();
                a aVar2 = a.this;
                h.this.notifyItemRemoved(aVar2.getAdapterPosition());
                int size = h.this.f45046e.size();
                TextView textView = ((GalleryActivity) h.this.f45045d).f14962d;
                textView.setText("" + size);
            }
        }

        public a(View view) {
            super(view);
            this.f45047b = (ImageView) view.findViewById(R.id.selectedimage);
            this.f45048c = (ImageView) view.findViewById(R.id.remove_selected_imag);
            this.f45047b.setOnClickListener(this);
            this.f45048c.setOnClickListener(new View$OnClickListenerC0575a(h.this));
            this.f45047b.setOnLongClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (getAdapterPosition() == -1) {
                return;
            }
            Intent intent = new Intent(h.this.f45045d, PickerFullImageActivity.class);
            intent.putExtra("image_uri", String.valueOf(h.this.j(getAdapterPosition())));
            h.this.f45045d.startActivity(intent);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (getAdapterPosition() == -1) {
                return false;
            }
            Intent intent = new Intent(h.this.f45045d, PickerFullImageActivity.class);
            intent.putExtra("image_uri", String.valueOf(h.this.j(getAdapterPosition())));
            h.this.f45045d.startActivity(intent);
            return false;
        }
    }

    public h(Context context, ArrayList<Uri> arrayList) {
        this.f45045d = context;
        this.f45046e = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f45046e.size();
    }

    public Uri j(int i10) {
        return this.f45046e.get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: k */
    public void onBindViewHolder(a aVar, int i10) {
        com.bumptech.glide.b.u(aVar.f45047b.getContext()).r(this.f45046e.get(i10)).c().m(R.drawable.errorimage).I0(aVar.f45047b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: l */
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(this.f45045d).inflate(R.layout.selected_image, viewGroup, false));
    }
}
