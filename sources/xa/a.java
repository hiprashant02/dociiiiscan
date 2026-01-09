package xa;

import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Chip f54696a;

    public /* synthetic */ a(Chip chip) {
        this.f54696a = chip;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        Chip.b(this.f54696a, compoundButton, z10);
    }
}
