package com.box.androidsdk.content.models;

import com.box.androidsdk.content.models.BoxJsonObject;
import com.eclipsesource.json.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
/* loaded from: classes.dex */
public abstract class BoxIterator<E extends BoxJsonObject> extends BoxJsonObject implements Iterable<E> {
    public static final String FIELD_ENTRIES = "entries";
    public static final String FIELD_LIMIT = "limit";
    public static final String FIELD_OFFSET = "offset";
    public static final String FIELD_ORDER = "order";
    public static final String FIELD_TOTAL_COUNT = "total_count";
    private static final long serialVersionUID = 8036181424029520417L;

    public BoxIterator() {
    }

    @Override // com.box.androidsdk.content.models.BoxJsonObject
    public void createFromJson(d dVar) {
        super.createFromJson(dVar);
    }

    public Long fullSize() {
        return getPropertyAsLong(FIELD_TOTAL_COUNT);
    }

    public E get(int i10) {
        return getAs(getObjectCreator(), i10);
    }

    public E getAs(BoxJsonObject.BoxJsonObjectCreator<E> boxJsonObjectCreator, int i10) {
        return getEntries().get(i10);
    }

    public ArrayList<E> getEntries() {
        return (ArrayList<E>) getPropertyAsJsonObjectArray(getObjectCreator(), FIELD_ENTRIES);
    }

    protected abstract BoxJsonObject.BoxJsonObjectCreator<E> getObjectCreator();

    public ArrayList<BoxOrder> getSortOrders() {
        return getPropertyAsJsonObjectArray(BoxJsonObject.getBoxJsonObjectCreator(BoxOrder.class), "order");
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        if (getEntries() == null) {
            return Collections.emptyList().iterator();
        }
        return getEntries().iterator();
    }

    public Long limit() {
        return getPropertyAsLong(FIELD_LIMIT);
    }

    public Long offset() {
        return getPropertyAsLong("offset");
    }

    public int size() {
        if (getEntries() == null) {
            return 0;
        }
        return getEntries().size();
    }

    public BoxIterator(d dVar) {
        super(dVar);
    }
}
