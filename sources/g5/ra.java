package g5;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ua f43409a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f43410b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextView f43411c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ IconicsImageView f43412d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ View f43413e;

    public /* synthetic */ ra(ua uaVar, TextView textView, TextView textView2, IconicsImageView iconicsImageView, View view) {
        this.f43409a = uaVar;
        this.f43410b = textView;
        this.f43411c = textView2;
        this.f43412d = iconicsImageView;
        this.f43413e = view;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f43409a.p(this.f43410b, this.f43411c, this.f43412d, this.f43413e, compoundButton, z10);
    }
}
