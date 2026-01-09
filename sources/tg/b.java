package tg;

import android.widget.Filter;
import java.util.ArrayList;
import java.util.List;
import sg.l;
import sg.m;
import xg.d;
/* compiled from: ItemFilter.java */
/* loaded from: classes2.dex */
public class b<Model, Item extends l> extends Filter {

    /* renamed from: a  reason: collision with root package name */
    private List<Item> f53063a;

    /* renamed from: b  reason: collision with root package name */
    private CharSequence f53064b;

    /* renamed from: c  reason: collision with root package name */
    private c<?, Item> f53065c;

    /* renamed from: d  reason: collision with root package name */
    protected d<Item> f53066d;

    /* renamed from: e  reason: collision with root package name */
    private m.a<Item> f53067e;

    public b(c<?, Item> cVar) {
        this.f53065c = cVar;
    }

    public CharSequence a() {
        return this.f53064b;
    }

    public b<Model, Item> b(m.a<Item> aVar) {
        this.f53067e = aVar;
        return this;
    }

    public b<Model, Item> c(d<Item> dVar) {
        this.f53066d = dVar;
        return this;
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (this.f53063a == null && (charSequence == null || charSequence.length() == 0)) {
            return filterResults;
        }
        for (sg.d<Item> dVar : this.f53065c.n().B()) {
            dVar.e(charSequence);
        }
        this.f53064b = charSequence;
        if (this.f53063a == null) {
            this.f53063a = new ArrayList(this.f53065c.l());
        }
        if (charSequence != null && charSequence.length() != 0) {
            List<Item> arrayList = new ArrayList<>();
            if (this.f53067e != null) {
                for (Item item : this.f53063a) {
                    if (this.f53067e.a(item, charSequence)) {
                        arrayList.add(item);
                    }
                }
            } else {
                arrayList = this.f53065c.l();
            }
            filterResults.values = arrayList;
            filterResults.count = arrayList.size();
        } else {
            List<Item> list = this.f53063a;
            filterResults.values = list;
            filterResults.count = list.size();
            this.f53063a = null;
            d<Item> dVar2 = this.f53066d;
            if (dVar2 != null) {
                dVar2.A();
            }
        }
        return filterResults;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Object obj = filterResults.values;
        if (obj != null) {
            this.f53065c.J((List) obj, false, null);
        }
        d<Item> dVar = this.f53066d;
        if (dVar != null && this.f53063a != null) {
            dVar.g(charSequence, (List) filterResults.values);
        }
    }
}
