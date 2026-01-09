package z5;

import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.cloudsystem.FSFileModel;
import java.util.Comparator;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return CloudFileSystem.a((FSFileModel) obj, (FSFileModel) obj2);
    }
}
