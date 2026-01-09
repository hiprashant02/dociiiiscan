package org.bouncycastle.crypto;

import java.security.Permission;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes5.dex */
public class d extends Permission {

    /* renamed from: a  reason: collision with root package name */
    private final Set<String> f49875a;

    public d(String str) {
        super(str);
        HashSet hashSet = new HashSet();
        this.f49875a = hashSet;
        hashSet.add(str);
    }

    public boolean equals(Object obj) {
        if ((obj instanceof d) && this.f49875a.equals(((d) obj).f49875a)) {
            return true;
        }
        return false;
    }

    @Override // java.security.Permission
    public String getActions() {
        return this.f49875a.toString();
    }

    public int hashCode() {
        return this.f49875a.hashCode();
    }

    @Override // java.security.Permission
    public boolean implies(Permission permission) {
        if (permission instanceof d) {
            d dVar = (d) permission;
            if (getName().equals(dVar.getName()) || this.f49875a.containsAll(dVar.f49875a)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
