package yj;

import java.util.AbstractCollection;
import java.util.Collection;
/* compiled from: AbstractMutableCollection.kt */
/* loaded from: classes5.dex */
public abstract class d<E> extends AbstractCollection<E> implements Collection<E>, kk.b {
    public abstract int a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }
}
