package l4;

import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.helper.c3;
import com.cv.lufick.common.model.q;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements c3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f48238a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BSMenu f48239b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f48240c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q f48241d;

    public /* synthetic */ d(i iVar, BSMenu bSMenu, int i10, q qVar) {
        this.f48238a = iVar;
        this.f48239b = bSMenu;
        this.f48240c = i10;
        this.f48241d = qVar;
    }

    @Override // com.cv.lufick.common.helper.c3
    public final void a(boolean z10) {
        this.f48238a.s(this.f48239b, this.f48240c, this.f48241d, z10);
    }
}
