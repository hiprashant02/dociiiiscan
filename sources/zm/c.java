package zm;

import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;
import oo.j;
/* loaded from: classes5.dex */
public class c extends BasicPermission {

    /* renamed from: a  reason: collision with root package name */
    private final String f56838a;

    /* renamed from: b  reason: collision with root package name */
    private final int f56839b;

    public c(String str, String str2) {
        super(str, str2);
        this.f56838a = str2;
        this.f56839b = a(str2);
    }

    private int a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(j.f(str), " ,");
        int i10 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.equals("threadlocalecimplicitlyca")) {
                i10 |= 1;
            } else if (nextToken.equals("ecimplicitlyca")) {
                i10 |= 2;
            } else if (nextToken.equals("threadlocaldhdefaultparams")) {
                i10 |= 4;
            } else if (nextToken.equals("dhdefaultparams")) {
                i10 |= 8;
            } else if (nextToken.equals("acceptableeccurves")) {
                i10 |= 16;
            } else if (nextToken.equals("additionalecparameters")) {
                i10 |= 32;
            } else if (nextToken.equals("all")) {
                i10 |= 63;
            }
        }
        if (i10 != 0) {
            return i10;
        }
        throw new IllegalArgumentException("unknown permissions passed to mask");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f56839b == cVar.f56839b && getName().equals(cVar.getName())) {
            return true;
        }
        return false;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public String getActions() {
        return this.f56838a;
    }

    public int hashCode() {
        return getName().hashCode() + this.f56839b;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof c) || !getName().equals(permission.getName())) {
            return false;
        }
        int i10 = this.f56839b;
        int i11 = ((c) permission).f56839b;
        if ((i10 & i11) != i11) {
            return false;
        }
        return true;
    }
}
