package i8;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.imagepicker.GalleryActivity;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
/* compiled from: GalleryAdapter.java */
/* loaded from: classes2.dex */
public class a extends RecyclerView.Adapter<View$OnClickListenerC0572a> {

    /* renamed from: h  reason: collision with root package name */
    public static int f44984h = -1;

    /* renamed from: d  reason: collision with root package name */
    Context f44985d;

    /* renamed from: e  reason: collision with root package name */
    Cursor f44986e;

    /* renamed from: f  reason: collision with root package name */
    Drawable f44987f = new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_image_broken_variant).m(R.color.grey_700).L(64).D(16);

    /* renamed from: g  reason: collision with root package name */
    Drawable f44988g = new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_image_area).m(R.color.grey_700).L(64).D(16);

    /* compiled from: GalleryAdapter.java */
    /* renamed from: i8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC0572a extends RecyclerView.e0 implements View.OnClickListener, View.OnLongClickListener {

        /* renamed from: b  reason: collision with root package name */
        TextView f44989b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44990c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f44991d;

        public View$OnClickListenerC0572a(View view) {
            super(view);
            this.f44989b = (TextView) view.findViewById(R.id.textBucket);
            this.f44990c = (ImageView) view.findViewById(R.id.imageBucket);
            this.f44991d = (ImageView) view.findViewById(R.id.gallery_frame);
            view.setOnClickListener(this);
            view.setOnLongClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (getAdapterPosition() == -1) {
                return;
            }
            int i10 = a.f44984h;
            if (i10 >= 0) {
                a.this.notifyItemChanged(i10);
            }
            int adapterPosition = getAdapterPosition();
            a.f44984h = adapterPosition;
            a.this.notifyItemChanged(adapterPosition);
            a aVar = a.this;
            ((GalleryActivity) aVar.f44985d).Y(aVar.j(getAdapterPosition()));
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return false;
        }
    }

    public a(Context context, Cursor cursor) {
        this.f44985d = context;
        this.f44986e = cursor;
    }

    private Uri k(int i10) {
        this.f44986e.moveToPosition(i10);
        Cursor cursor = this.f44986e;
        String string = cursor.getString(cursor.getColumnIndex("custom_cover_photo"));
        if (!TextUtils.isEmpty(string)) {
            return Uri.parse(string);
        }
        return null;
    }

    private String l(int i10) {
        this.f44986e.moveToPosition(i10);
        Cursor cursor = this.f44986e;
        return cursor.getString(cursor.getColumnIndex("bucket_display_name"));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Cursor cursor = this.f44986e;
        if (cursor != null && !cursor.isClosed()) {
            return this.f44986e.getCount();
        }
        return 0;
    }

    public long j(int i10) {
        this.f44986e.moveToPosition(i10);
        Cursor cursor = this.f44986e;
        return cursor.getLong(cursor.getColumnIndex("bucket_id"));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: m */
    public void onBindViewHolder(View$OnClickListenerC0572a view$OnClickListenerC0572a, int i10) {
        view$OnClickListenerC0572a.f44989b.setText(l(i10));
        if (f44984h == i10) {
            view$OnClickListenerC0572a.f44989b.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
        } else {
            view$OnClickListenerC0572a.f44989b.setTextColor(com.lufick.globalappsmodule.theme.b.f30221e);
        }
        com.bumptech.glide.b.u(view$OnClickListenerC0572a.f44990c.getContext()).r(k(i10)).c().o(this.f44987f).e0(this.f44988g).I0(view$OnClickListenerC0572a.f44990c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public View$OnClickListenerC0572a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new View$OnClickListenerC0572a(LayoutInflater.from(this.f44985d).inflate(R.layout.buket_list, viewGroup, false));
    }

    public void o(Cursor cursor) {
        if (cursor != null) {
            this.f44986e = cursor;
            notifyDataSetChanged();
        }
    }
}
