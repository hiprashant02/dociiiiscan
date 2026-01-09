package g5;

import android.widget.CompoundButton;
import android.widget.Switch;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class w1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Switch f43562a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IconicsImageView f43563b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f43564c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f43565d;

    public /* synthetic */ w1(Switch r12, IconicsImageView iconicsImageView, int i10, int i11) {
        this.f43562a = r12;
        this.f43563b = iconicsImageView;
        this.f43564c = i10;
        this.f43565d = i11;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        e2.c0(this.f43562a, this.f43563b, this.f43564c, this.f43565d, compoundButton, z10);
    }
}
