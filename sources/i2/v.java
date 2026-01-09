package i2;

import androidx.lifecycle.LiveData;
import androidx.work.WorkInfo;
import i2.u;
import java.util.List;
/* compiled from: WorkSpecDao.kt */
/* loaded from: classes.dex */
public interface v {
    int A();

    void B(String str, int i10);

    void a(String str);

    List<u> b(long j10);

    void c(String str, int i10);

    List<u> d();

    void delete(String str);

    List<String> e(String str);

    WorkInfo.State f(String str);

    u g(String str);

    void h(u uVar);

    int i(String str);

    List<String> j(String str);

    List<androidx.work.f> k(String str);

    List<u> l(int i10);

    int m();

    int n(String str, long j10);

    List<u.b> o(String str);

    List<u> p(int i10);

    int q(WorkInfo.State state, String str);

    void r(u uVar);

    void s(String str, androidx.work.f fVar);

    LiveData<List<u.c>> t(String str);

    void u(String str, long j10);

    List<u> v();

    boolean w();

    List<u> x();

    int y(String str);

    int z(String str);
}
