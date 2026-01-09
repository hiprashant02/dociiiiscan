package com.microsoft.identity.common.internal.util;

import com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.util.ported.Predicate;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class SharedPreferenceLongStorage extends AbstractSharedPrefNameValueStorage<Long> {

    /* renamed from: com.microsoft.identity.common.internal.util.SharedPreferenceLongStorage$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements Iterator<Map.Entry<String, Long>> {
        final Iterator<Map.Entry<String, String>> iterator;
        Map.Entry<String, Long> nextEntry = null;
        final /* synthetic */ Predicate val$keyFilter;

        AnonymousClass1(Predicate predicate) {
            this.val$keyFilter = predicate;
            this.iterator = SharedPreferenceLongStorage.this.mManager.getAllFilteredByKey(predicate);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextEntry != null) {
                return true;
            }
            if (!this.iterator.hasNext()) {
                return false;
            }
            do {
                Map.Entry<String, String> next = this.iterator.next();
                try {
                    this.nextEntry = new AbstractMap.SimpleEntry(next.getKey(), Long.valueOf(Long.parseLong(next.getValue())));
                } catch (NumberFormatException unused) {
                    this.nextEntry = null;
                }
                if (this.nextEntry != null) {
                    break;
                }
            } while (this.iterator.hasNext());
            if (this.nextEntry != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Removal of elements is not supported");
        }

        @Override // java.util.Iterator
        public Map.Entry<String, Long> next() {
            if (this.nextEntry == null && !hasNext()) {
                throw new NoSuchElementException();
            }
            Map.Entry<String, Long> entry = this.nextEntry;
            this.nextEntry = null;
            return entry;
        }
    }

    public SharedPreferenceLongStorage(@NonNull IMultiTypeNameValueStorage iMultiTypeNameValueStorage) {
        super(iMultiTypeNameValueStorage);
        if (iMultiTypeNameValueStorage != null) {
            return;
        }
        throw new NullPointerException("mManager is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    @NonNull
    public Map<String, Long> getAll() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : this.mManager.getAll().entrySet()) {
            try {
                hashMap.put(entry.getKey(), Long.valueOf(Long.parseLong(entry.getValue())));
            } catch (NumberFormatException unused) {
            }
        }
        return hashMap;
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public Iterator<Map.Entry<String, Long>> getAllFilteredByKey(@NonNull Predicate<String> predicate) {
        if (predicate != null) {
            return new AnonymousClass1(predicate);
        }
        throw new NullPointerException("keyFilter is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public Long get(@NonNull String str) {
        if (str != null) {
            return Long.valueOf(this.mManager.getLong(str));
        }
        throw new NullPointerException("name is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public void put(@NonNull String str, Long l10) {
        if (str == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (l10 == null) {
            this.mManager.putString(str, null);
        } else {
            this.mManager.putLong(str, l10.longValue());
        }
    }
}
