package com.microsoft.identity.common.java.controllers;

import com.microsoft.identity.common.java.commands.BaseCommand;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class CommandResultCache {
    private static final int DEFAULT_ITEM_COUNT = 250;
    private final Object cacheLock;
    private final Map<BaseCommand, CommandResultCacheItem> mCache;

    /* renamed from: com.microsoft.identity.common.java.controllers.CommandResultCache$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends LinkedHashMap<BaseCommand, CommandResultCacheItem> {
        final /* synthetic */ int val$maxItemCount;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i10, float f10, boolean z10, int i11) {
            super(i10, f10, z10);
            this.val$maxItemCount = i11;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<BaseCommand, CommandResultCacheItem> entry) {
            if (size() > this.val$maxItemCount) {
                return true;
            }
            return false;
        }
    }

    public CommandResultCache() {
        this(250);
    }

    public void clear() {
        synchronized (this.cacheLock) {
            this.mCache.clear();
        }
    }

    public CommandResult get(BaseCommand baseCommand) {
        synchronized (this.cacheLock) {
            CommandResultCacheItem commandResultCacheItem = this.mCache.get(baseCommand);
            if (commandResultCacheItem == null) {
                return null;
            }
            if (commandResultCacheItem.isExpired()) {
                this.mCache.remove(baseCommand);
                return null;
            }
            return commandResultCacheItem.getValue();
        }
    }

    public int getSize() {
        int size;
        synchronized (this.cacheLock) {
            size = this.mCache.size();
        }
        return size;
    }

    public void put(BaseCommand baseCommand, CommandResult commandResult) {
        synchronized (this.cacheLock) {
            this.mCache.put(baseCommand, new CommandResultCacheItem(commandResult));
        }
    }

    public CommandResultCache(int i10) {
        this.cacheLock = new Object();
        this.mCache = new AnonymousClass1(i10 + 1, 0.75f, true, i10);
    }
}
