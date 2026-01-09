package org.apache.harmony.awt.datatransfer;

import java.awt.Point;
import java.awt.dnd.DragSourceContext;
import java.awt.dnd.DragSourceDragEvent;
import java.awt.dnd.DragSourceDropEvent;
import java.awt.dnd.DragSourceEvent;
/* loaded from: classes5.dex */
public class DragSourceEventProxy implements Runnable {
    public static final int DRAG_ACTION_CHANGED = 3;
    public static final int DRAG_DROP_END = 6;
    public static final int DRAG_ENTER = 1;
    public static final int DRAG_EXIT = 5;
    public static final int DRAG_MOUSE_MOVED = 4;
    public static final int DRAG_OVER = 2;
    private final DragSourceContext context;
    private final int modifiers;
    private final boolean success;
    private final int targetActions;
    private final int type;
    private final int userAction;

    /* renamed from: x  reason: collision with root package name */
    private final int f49707x;

    /* renamed from: y  reason: collision with root package name */
    private final int f49708y;

    public DragSourceEventProxy(DragSourceContext dragSourceContext, int i10, int i11, int i12, Point point, int i13) {
        this.context = dragSourceContext;
        this.type = i10;
        this.userAction = i11;
        this.targetActions = i12;
        this.f49707x = point.x;
        this.f49708y = point.y;
        this.modifiers = i13;
        this.success = false;
    }

    private DragSourceDragEvent newDragSourceDragEvent() {
        return new DragSourceDragEvent(this.context, this.userAction, this.targetActions, this.modifiers, this.f49707x, this.f49708y);
    }

    @Override // java.lang.Runnable
    public void run() {
        switch (this.type) {
            case 1:
                this.context.dragEnter(newDragSourceDragEvent());
                return;
            case 2:
                this.context.dragOver(newDragSourceDragEvent());
                return;
            case 3:
                this.context.dropActionChanged(newDragSourceDragEvent());
                return;
            case 4:
                this.context.dragMouseMoved(newDragSourceDragEvent());
                return;
            case 5:
                this.context.dragExit(new DragSourceEvent(this.context, this.f49707x, this.f49708y));
                return;
            case 6:
                this.context.dragExit(new DragSourceDropEvent(this.context, this.userAction, this.success, this.f49707x, this.f49708y));
                return;
            default:
                return;
        }
    }

    public DragSourceEventProxy(DragSourceContext dragSourceContext, int i10, int i11, boolean z10, Point point, int i12) {
        this.context = dragSourceContext;
        this.type = i10;
        this.userAction = i11;
        this.targetActions = i11;
        this.f49707x = point.x;
        this.f49708y = point.y;
        this.modifiers = i12;
        this.success = z10;
    }
}
