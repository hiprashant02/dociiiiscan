package com.box.androidsdk.content.auth;

import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.box.androidsdk.content.auth.a;
import com.box.androidsdk.content.auth.c;
import com.box.sdk.android.R$id;
import com.box.sdk.android.R$layout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
/* compiled from: ChooseAuthenticationFragment.java */
/* loaded from: classes.dex */
public class d extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    private ListView f9372a;

    /* compiled from: ChooseAuthenticationFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (adapterView.getAdapter() instanceof com.box.androidsdk.content.auth.a) {
                c.h item = ((com.box.androidsdk.content.auth.a) adapterView.getAdapter()).getItem(i10);
                if (item instanceof a.C0153a) {
                    if (d.this.getActivity() instanceof b) {
                        ((b) d.this.getActivity()).f();
                    }
                } else if (d.this.getActivity() instanceof b) {
                    ((b) d.this.getActivity()).b(item);
                }
            }
        }
    }

    /* compiled from: ChooseAuthenticationFragment.java */
    /* loaded from: classes.dex */
    public interface b {
        void b(c.h hVar);

        void f();
    }

    public static d a(Context context) {
        return new d();
    }

    public ArrayList<c.h> b() {
        if (getArguments() != null && getArguments().getCharSequenceArrayList("boxAuthenticationInfos") != null) {
            ArrayList<CharSequence> charSequenceArrayList = getArguments().getCharSequenceArrayList("boxAuthenticationInfos");
            ArrayList<c.h> arrayList = new ArrayList<>(charSequenceArrayList.size());
            Iterator<CharSequence> it2 = charSequenceArrayList.iterator();
            while (it2.hasNext()) {
                c.h hVar = new c.h();
                hVar.createFromJson(it2.next().toString());
                arrayList.add(hVar);
            }
            return arrayList;
        }
        Map<String, c.h> s10 = c.o().s(getActivity());
        if (s10 != null) {
            ArrayList<c.h> arrayList2 = new ArrayList<>(s10.size());
            for (String str : s10.keySet()) {
                arrayList2.add(s10.get(str));
            }
            return arrayList2;
        }
        return null;
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList<c.h> b10 = b();
        View inflate = layoutInflater.inflate(R$layout.boxsdk_choose_auth_activity, (ViewGroup) null);
        ListView listView = (ListView) inflate.findViewById(R$id.boxsdk_accounts_list);
        this.f9372a = listView;
        if (b10 == null) {
            getActivity().getFragmentManager().beginTransaction().remove(this).commit();
        } else {
            listView.setAdapter((ListAdapter) new com.box.androidsdk.content.auth.a(getActivity(), R$layout.boxsdk_list_item_account, b10));
            this.f9372a.setOnItemClickListener(new a());
        }
        return inflate;
    }
}
