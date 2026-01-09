package g5;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ua f43360a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f43361b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextView f43362c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ IconicsImageView f43363d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ View f43364e;

    public /* synthetic */ qa(ua uaVar, TextView textView, TextView textView2, IconicsImageView iconicsImageView, View view) {
        this.f43360a = uaVar;
        this.f43361b = textView;
        this.f43362c = textView2;
        this.f43363d = iconicsImageView;
        this.f43364e = view;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f43360a.o(this.f43361b, this.f43362c, this.f43363d, this.f43364e, compoundButton, z10);
    }
}
