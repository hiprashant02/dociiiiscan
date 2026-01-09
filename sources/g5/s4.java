package g5;

import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class s4 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.q f43419a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43420b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TRANSFER_TYPE f43421c;

    public /* synthetic */ s4(com.cv.lufick.common.model.q qVar, ArrayList arrayList, TRANSFER_TYPE transfer_type) {
        this.f43419a = qVar;
        this.f43420b = arrayList;
        this.f43421c = transfer_type;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return g5.l(this.f43419a, this.f43420b, this.f43421c);
    }
}
