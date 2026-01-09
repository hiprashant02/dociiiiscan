package zendesk.support.request;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
/* loaded from: classes5.dex */
public class HeadlessFragment<E> extends Fragment {
    private static final String TAG = "ZendeskHeadlessFragment";
    private E data;

    private E getData() {
        return this.data;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> void install(w wVar, E e10) {
        HeadlessFragment headlessFragment = new HeadlessFragment();
        headlessFragment.setData(e10);
        wVar.q().e(headlessFragment, TAG).i();
    }

    private void setData(E e10) {
        this.data = e10;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        setRetainInstance(true);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> E getData(w wVar) {
        Fragment k02 = wVar.k0(TAG);
        if (k02 instanceof HeadlessFragment) {
            return (E) ((HeadlessFragment) k02).getData();
        }
        return null;
    }
}
