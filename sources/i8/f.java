package i8;

import android.content.ContentUris;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.imagepicker.GalleryActivity;
import com.cv.lufick.qrgenratorpro.my_qr_db.QRContract;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.ArrayList;
/* compiled from: ImageAdapter.java */
/* loaded from: classes2.dex */
public class f extends RecyclerView.Adapter<a> {

    /* renamed from: d  reason: collision with root package name */
    GalleryActivity f45026d;

    /* renamed from: e  reason: collision with root package name */
    Cursor f45027e;

    /* renamed from: f  reason: collision with root package name */
    Drawable f45028f = new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_image_broken_variant).m(R.color.grey_700).L(64).D(16);

    /* renamed from: g  reason: collision with root package name */
    Drawable f45029g = new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_image_area).m(R.color.grey_700).L(64).D(16);

    /* compiled from: ImageAdapter.java */
    /* loaded from: classes2.dex */
    public class a extends RecyclerView.e0 implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        ImageView f45030b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f45031c;

        /* renamed from: d  reason: collision with root package name */
        MaterialCardView f45032d;

        /* renamed from: e  reason: collision with root package name */
        TextView f45033e;

        /* renamed from: f  reason: collision with root package name */
        RelativeLayout f45034f;

        /* compiled from: ImageAdapter.java */
        /* renamed from: i8.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class View$OnLongClickListenerC0573a implements View.OnLongClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ f f45036a;

            View$OnLongClickListenerC0573a(f fVar) {
                this.f45036a = fVar;
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                a aVar = a.this;
                f.this.f45026d.f14976r.l(true, aVar.getAdapterPosition());
                return false;
            }
        }

        public a(View view) {
            super(view);
            this.f45030b = (ImageView) view.findViewById(R.id.image);
            this.f45032d = (MaterialCardView) view.findViewById(R.id.card_view);
            this.f45031c = (ImageView) view.findViewById(R.id.select_img);
            this.f45034f = (RelativeLayout) view.findViewById(R.id.bottom_view);
            this.f45033e = (TextView) view.findViewById(R.id.total_number_text);
            this.f45030b.setOnClickListener(this);
            this.f45030b.setOnLongClickListener(new View$OnLongClickListenerC0573a(f.this));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Uri j10;
            int adapterPosition = getAdapterPosition();
            if (adapterPosition == -1 || (j10 = f.this.j(getAdapterPosition())) == null) {
                return;
            }
            ArrayList<Uri> arrayList = f.this.f45026d.f14963e;
            if (arrayList != null && arrayList.contains(j10)) {
                f.this.f45026d.b0(j10);
            } else {
                f.this.f45026d.S(j10, true);
            }
            f.this.notifyItemChanged(adapterPosition);
        }
    }

    public f(GalleryActivity galleryActivity, Cursor cursor) {
        this.f45026d = galleryActivity;
        this.f45027e = cursor;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Cursor cursor = this.f45027e;
        if (cursor != null && !cursor.isClosed()) {
            return this.f45027e.getCount();
        }
        return 0;
    }

    public Uri j(int i10) {
        try {
            Cursor cursor = this.f45027e;
            if (cursor == null || cursor.isClosed()) {
                return null;
            }
            this.f45027e.moveToPosition(i10);
            Cursor cursor2 = this.f45027e;
            return ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cursor2.getLong(cursor2.getColumnIndex(QRContract.Columns._ID)));
        } catch (Exception e10) {
            Log.e(getClass().getSimpleName(), "Error:", e10);
            return null;
        }
    }

    public String k(int i10) {
        try {
            Cursor cursor = this.f45027e;
            if (cursor == null || cursor.isClosed()) {
                return null;
            }
            this.f45027e.moveToPosition(i10);
            Cursor cursor2 = this.f45027e;
            return cursor2.getString(cursor2.getColumnIndex("date_modified"));
        } catch (Exception e10) {
            Log.e(getClass().getSimpleName(), "Error:", e10);
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: l */
    public void onBindViewHolder(a aVar, int i10) {
        Uri j10 = j(i10);
        com.bumptech.glide.b.u(aVar.f45030b.getContext()).r(j10).m0(w4.F0(k(i10))).o(this.f45028f).I0(aVar.f45030b);
        aVar.f45031c.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_check_circle).k(com.lufick.globalappsmodule.theme.b.f30219c));
        ArrayList<Uri> arrayList = this.f45026d.f14963e;
        if (arrayList != null && arrayList.indexOf(j10) >= 0) {
            aVar.f45032d.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30219c);
            MaterialCardView materialCardView = aVar.f45032d;
            materialCardView.setStrokeWidth(ih.c.a(materialCardView.getContext(), 2.0f));
            aVar.f45034f.setVisibility(0);
            return;
        }
        aVar.f45032d.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30230n);
        MaterialCardView materialCardView2 = aVar.f45032d;
        materialCardView2.setStrokeWidth(ih.c.a(materialCardView2.getContext(), 1.0f));
        aVar.f45034f.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(this.f45026d).inflate(R.layout.image_list, viewGroup, false));
    }

    public void n(Cursor cursor) {
        if (cursor != null) {
            this.f45027e = cursor;
            notifyDataSetChanged();
        }
    }
}
