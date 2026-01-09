package lh;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.materialdrawer.R$id;
/* compiled from: BaseViewHolder.java */
/* loaded from: classes2.dex */
public class e extends RecyclerView.e0 {

    /* renamed from: b  reason: collision with root package name */
    protected View f48543b;

    /* renamed from: c  reason: collision with root package name */
    protected ImageView f48544c;

    /* renamed from: d  reason: collision with root package name */
    protected TextView f48545d;

    /* renamed from: e  reason: collision with root package name */
    protected TextView f48546e;

    public e(View view) {
        super(view);
        this.f48543b = view;
        this.f48544c = (ImageView) view.findViewById(R$id.material_drawer_icon);
        this.f48545d = (TextView) view.findViewById(R$id.material_drawer_name);
        this.f48546e = (TextView) view.findViewById(R$id.material_drawer_description);
    }
}
