package z4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import com.cv.docscanner.R;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: FileListCompactBindingImpl.java */
/* loaded from: classes2.dex */
public class b extends a {
    private static final SparseIntArray Q;
    private final LinearLayout O;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.top_header, 2);
        sparseIntArray.put(R.id.icon_frame_parent, 3);
        sparseIntArray.put(R.id.card_view, 4);
        sparseIntArray.put(R.id.thumbnail, 5);
        sparseIntArray.put(R.id.lock_image_view, 6);
        sparseIntArray.put(R.id.properties, 7);
        sparseIntArray.put(R.id.content, 8);
        sparseIntArray.put(R.id.text_first_line, 9);
        sparseIntArray.put(R.id.relative_layout, 10);
        sparseIntArray.put(R.id.text_second_line_one, 11);
        sparseIntArray.put(R.id.text_second_line_two, 12);
        sparseIntArray.put(R.id.sync_icon, 13);
        sparseIntArray.put(R.id.note_icon, 14);
        sparseIntArray.put(R.id.favourite_star, 15);
        sparseIntArray.put(R.id.new_identity, 16);
        sparseIntArray.put(R.id.multi_selection_row_layout, 17);
        sparseIntArray.put(R.id.disabled_view, 18);
    }

    public b(e eVar, View view) {
        this(eVar, view, ViewDataBinding.n(eVar, view, 19, null, Q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void g() {
        synchronized (this) {
            this.P = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean k() {
        synchronized (this) {
            if (this.P != 0) {
                return true;
            }
            return false;
        }
    }

    public void s() {
        synchronized (this) {
            this.P = 1L;
        }
        q();
    }

    private b(e eVar, View view, Object[] objArr) {
        super(eVar, view, 0, (MaterialCardView) objArr[4], (RelativeLayout) objArr[8], (RelativeLayout) objArr[18], (IconicsImageView) objArr[15], (MaterialCardView) objArr[0], (RelativeLayout) objArr[3], (ImageView) objArr[6], (RelativeLayout) objArr[17], (IconicsImageView) objArr[16], (IconicsImageView) objArr[14], (IconicsImageView) objArr[7], (RelativeLayout) objArr[10], (IconicsImageView) objArr[13], (TextView) objArr[9], (TextView) objArr[11], (TextView) objArr[12], (ImageView) objArr[5], (RelativeLayout) objArr[2]);
        this.P = -1L;
        this.A.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.O = linearLayout;
        linearLayout.setTag(null);
        r(view);
        s();
    }
}
