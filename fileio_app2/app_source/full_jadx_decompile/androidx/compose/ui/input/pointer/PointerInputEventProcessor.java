package androidx.compose.ui.input.pointer;
/* compiled from: PointerInputEventProcessor.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000f\u001a\u00020\u0010J-\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\nø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0006\u0010\u001a\u001a\u00020\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputEventProcessor;", "", "root", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)V", "hitPathTracker", "Landroidx/compose/ui/input/pointer/HitPathTracker;", "hitResult", "Landroidx/compose/ui/node/HitTestResult;", "isProcessing", "", "pointerInputChangeEventProducer", "Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "clearPreviouslyHitModifierNodes", "", "process", "Landroidx/compose/ui/input/pointer/ProcessResult;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerInputEvent;", "positionCalculator", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "isInBounds", "process-BIzXfog", "(Landroidx/compose/ui/input/pointer/PointerInputEvent;Landroidx/compose/ui/input/pointer/PositionCalculator;Z)I", "processCancel", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInputEventProcessor {
    public static final int $stable = 8;
    private final androidx.compose.ui.input.pointer.HitPathTracker hitPathTracker;
    private final androidx.compose.ui.node.HitTestResult hitResult;
    private boolean isProcessing;
    private final androidx.compose.ui.input.pointer.PointerInputChangeEventProducer pointerInputChangeEventProducer;
    private final androidx.compose.ui.node.LayoutNode root;

    static {
            return
    }

    public PointerInputEventProcessor(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            r1.<init>()
            r1.root = r2
            androidx.compose.ui.input.pointer.HitPathTracker r0 = new androidx.compose.ui.input.pointer.HitPathTracker
            androidx.compose.ui.layout.LayoutCoordinates r2 = r2.getCoordinates()
            r0.<init>(r2)
            r1.hitPathTracker = r0
            androidx.compose.ui.input.pointer.PointerInputChangeEventProducer r2 = new androidx.compose.ui.input.pointer.PointerInputChangeEventProducer
            r2.<init>()
            r1.pointerInputChangeEventProducer = r2
            androidx.compose.ui.node.HitTestResult r2 = new androidx.compose.ui.node.HitTestResult
            r2.<init>()
            r1.hitResult = r2
            return
    }

    /* renamed from: process-BIzXfog$default  reason: not valid java name */
    public static /* synthetic */ int m5067processBIzXfog$default(androidx.compose.ui.input.pointer.PointerInputEventProcessor r0, androidx.compose.ui.input.pointer.PointerInputEvent r1, androidx.compose.ui.input.pointer.PositionCalculator r2, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 1
        L5:
            int r0 = r0.m5068processBIzXfog(r1, r2, r3)
            return r0
    }

    public final void clearPreviouslyHitModifierNodes() {
            r1 = this;
            androidx.compose.ui.input.pointer.HitPathTracker r0 = r1.hitPathTracker
            r0.clearPreviouslyHitModifierNodeCache()
            return
    }

    public final androidx.compose.ui.node.LayoutNode getRoot() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.root
            return r0
    }

    /* renamed from: process-BIzXfog  reason: not valid java name */
    public final int m5068processBIzXfog(androidx.compose.ui.input.pointer.PointerInputEvent r19, androidx.compose.ui.input.pointer.PositionCalculator r20, boolean r21) {
            r18 = this;
            r1 = r18
            boolean r0 = r1.isProcessing
            r2 = 0
            if (r0 == 0) goto Lc
            int r0 = androidx.compose.ui.input.pointer.PointerInputEventProcessorKt.ProcessResult(r2, r2)
            return r0
        Lc:
            r0 = 1
            r1.isProcessing = r0     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.input.pointer.PointerInputChangeEventProducer r3 = r1.pointerInputChangeEventProducer     // Catch: java.lang.Throwable -> Le0
            r4 = r19
            r5 = r20
            androidx.compose.ui.input.pointer.InternalPointerEvent r3 = r3.produce(r4, r5)     // Catch: java.lang.Throwable -> Le0
            androidx.collection.LongSparseArray r4 = r3.getChanges()     // Catch: java.lang.Throwable -> Le0
            int r4 = r4.size()     // Catch: java.lang.Throwable -> Le0
            r5 = r2
        L22:
            if (r5 >= r4) goto L40
            androidx.collection.LongSparseArray r6 = r3.getChanges()     // Catch: java.lang.Throwable -> Le0
            java.lang.Object r6 = r6.valueAt(r5)     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6     // Catch: java.lang.Throwable -> Le0
            boolean r7 = r6.getPressed()     // Catch: java.lang.Throwable -> Le0
            if (r7 != 0) goto L3e
            boolean r6 = r6.getPreviousPressed()     // Catch: java.lang.Throwable -> Le0
            if (r6 == 0) goto L3b
            goto L3e
        L3b:
            int r5 = r5 + 1
            goto L22
        L3e:
            r4 = r2
            goto L41
        L40:
            r4 = r0
        L41:
            androidx.collection.LongSparseArray r5 = r3.getChanges()     // Catch: java.lang.Throwable -> Le0
            int r5 = r5.size()     // Catch: java.lang.Throwable -> Le0
            r6 = r2
        L4a:
            if (r6 >= r5) goto L9f
            androidx.collection.LongSparseArray r7 = r3.getChanges()     // Catch: java.lang.Throwable -> Le0
            java.lang.Object r7 = r7.valueAt(r6)     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7     // Catch: java.lang.Throwable -> Le0
            if (r4 != 0) goto L5e
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r7)     // Catch: java.lang.Throwable -> Le0
            if (r8 == 0) goto L9c
        L5e:
            int r8 = r7.m5049getTypeT8wyACA()     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.input.pointer.PointerType$Companion r9 = androidx.compose.ui.input.pointer.PointerType.Companion     // Catch: java.lang.Throwable -> Le0
            int r9 = r9.m5125getTouchT8wyACA()     // Catch: java.lang.Throwable -> Le0
            boolean r14 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r8, r9)     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.node.LayoutNode r10 = r1.root     // Catch: java.lang.Throwable -> Le0
            long r11 = r7.m5046getPositionF1C5BW0()     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.node.HitTestResult r13 = r1.hitResult     // Catch: java.lang.Throwable -> Le0
            r16 = 8
            r17 = 0
            r15 = 0
            androidx.compose.ui.node.LayoutNode.m5323hitTestM_7yMNQ$ui_release$default(r10, r11, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.node.HitTestResult r8 = r1.hitResult     // Catch: java.lang.Throwable -> Le0
            java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> Le0
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> Le0
            if (r8 != 0) goto L9c
            androidx.compose.ui.input.pointer.HitPathTracker r8 = r1.hitPathTracker     // Catch: java.lang.Throwable -> Le0
            long r9 = r7.m5044getIdJ3iCeTQ()     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.node.HitTestResult r11 = r1.hitResult     // Catch: java.lang.Throwable -> Le0
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Throwable -> Le0
            boolean r7 = androidx.compose.ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r7)     // Catch: java.lang.Throwable -> Le0
            r8.m4974addHitPathQJqDSyo(r9, r11, r7)     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.node.HitTestResult r7 = r1.hitResult     // Catch: java.lang.Throwable -> Le0
            r7.clear()     // Catch: java.lang.Throwable -> Le0
        L9c:
            int r6 = r6 + 1
            goto L4a
        L9f:
            androidx.compose.ui.input.pointer.HitPathTracker r4 = r1.hitPathTracker     // Catch: java.lang.Throwable -> Le0
            r4.removeDetachedPointerInputNodes()     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.input.pointer.HitPathTracker r4 = r1.hitPathTracker     // Catch: java.lang.Throwable -> Le0
            r5 = r21
            boolean r4 = r4.dispatchChanges(r3, r5)     // Catch: java.lang.Throwable -> Le0
            boolean r5 = r3.getSuppressMovementConsumption()     // Catch: java.lang.Throwable -> Le0
            if (r5 == 0) goto Lb4
        Lb2:
            r0 = r2
            goto Ld9
        Lb4:
            androidx.collection.LongSparseArray r5 = r3.getChanges()     // Catch: java.lang.Throwable -> Le0
            int r5 = r5.size()     // Catch: java.lang.Throwable -> Le0
            r6 = r2
        Lbd:
            if (r6 >= r5) goto Lb2
            androidx.collection.LongSparseArray r7 = r3.getChanges()     // Catch: java.lang.Throwable -> Le0
            java.lang.Object r7 = r7.valueAt(r6)     // Catch: java.lang.Throwable -> Le0
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7     // Catch: java.lang.Throwable -> Le0
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.positionChangedIgnoreConsumed(r7)     // Catch: java.lang.Throwable -> Le0
            if (r8 == 0) goto Ld6
            boolean r7 = r7.isConsumed()     // Catch: java.lang.Throwable -> Le0
            if (r7 == 0) goto Ld6
            goto Ld9
        Ld6:
            int r6 = r6 + 1
            goto Lbd
        Ld9:
            int r0 = androidx.compose.ui.input.pointer.PointerInputEventProcessorKt.ProcessResult(r4, r0)     // Catch: java.lang.Throwable -> Le0
            r1.isProcessing = r2
            return r0
        Le0:
            r0 = move-exception
            r1.isProcessing = r2
            throw r0
    }

    public final void processCancel() {
            r1 = this;
            boolean r0 = r1.isProcessing
            if (r0 != 0) goto Le
            androidx.compose.ui.input.pointer.PointerInputChangeEventProducer r0 = r1.pointerInputChangeEventProducer
            r0.clear()
            androidx.compose.ui.input.pointer.HitPathTracker r0 = r1.hitPathTracker
            r0.processCancel()
        Le:
            return
    }
}
