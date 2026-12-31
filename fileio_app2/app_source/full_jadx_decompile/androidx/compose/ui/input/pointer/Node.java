package androidx.compose.ui.input.pointer;
/* compiled from: HitPathTracker.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J.\u0010\u0016\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0017\u0010!\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0#H\u0082\bJ.\u0010$\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bH\u0016J\u001a\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\r2\u0006\u0010'\u001a\u00020\rH\u0002J\u0006\u0010(\u001a\u00020\u001dJ\u001e\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00000-H\u0016J\b\u0010.\u001a\u00020/H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Landroidx/compose/ui/input/pointer/Node;", "Landroidx/compose/ui/input/pointer/NodeParent;", "modifierNode", "Landroidx/compose/ui/Modifier$Node;", "(Landroidx/compose/ui/Modifier$Node;)V", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "hasExited", "", "isIn", "getModifierNode", "()Landroidx/compose/ui/Modifier$Node;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerIds", "Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "getPointerIds", "()Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "relevantChanges", "Landroidx/collection/LongSparseArray;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "wasIn", "buildCache", "changes", "parentCoordinates", "internalPointerEvent", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "isInBounds", "cleanUpHits", "", "clearCache", "dispatchCancel", "dispatchFinalEventPass", "dispatchIfNeeded", "block", "Lkotlin/Function0;", "dispatchMainEventPass", "hasPositionChanged", "oldEvent", "newEvent", "markIsIn", "removeInvalidPointerIdsAndChanges", "pointerIdValue", "", "hitNodes", "Landroidx/collection/MutableObjectList;", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Node extends androidx.compose.ui.input.pointer.NodeParent {
    public static final int $stable = 8;
    private androidx.compose.ui.layout.LayoutCoordinates coordinates;
    private boolean hasExited;
    private boolean isIn;
    private final androidx.compose.ui.Modifier.Node modifierNode;
    private androidx.compose.ui.input.pointer.PointerEvent pointerEvent;
    private final androidx.compose.ui.input.pointer.util.PointerIdArray pointerIds;
    private final androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> relevantChanges;
    private boolean wasIn;

    static {
            return
    }

    public Node(androidx.compose.ui.Modifier.Node r2) {
            r1 = this;
            r1.<init>()
            r1.modifierNode = r2
            androidx.compose.ui.input.pointer.util.PointerIdArray r2 = new androidx.compose.ui.input.pointer.util.PointerIdArray
            r2.<init>()
            r1.pointerIds = r2
            androidx.collection.LongSparseArray r2 = new androidx.collection.LongSparseArray
            r0 = 2
            r2.<init>(r0)
            r1.relevantChanges = r2
            r2 = 1
            r1.isIn = r2
            r1.hasExited = r2
            return
    }

    private final void clearCache() {
            r1 = this;
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r0 = r1.relevantChanges
            r0.clear()
            r0 = 0
            r1.coordinates = r0
            return
    }

    private final boolean dispatchIfNeeded(kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r2 = this;
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r0 = r2.relevantChanges
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto La
            return r1
        La:
            androidx.compose.ui.Modifier$Node r0 = r2.modifierNode
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L13
            return r1
        L13:
            r3.invoke()
            r3 = 1
            return r3
    }

    private final boolean hasPositionChanged(androidx.compose.ui.input.pointer.PointerEvent r9, androidx.compose.ui.input.pointer.PointerEvent r10) {
            r8 = this;
            r0 = 1
            if (r9 == 0) goto L49
            java.util.List r1 = r9.getChanges()
            int r1 = r1.size()
            java.util.List r2 = r10.getChanges()
            int r2 = r2.size()
            if (r1 == r2) goto L16
            goto L49
        L16:
            java.util.List r1 = r10.getChanges()
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L20:
            if (r3 >= r1) goto L48
            java.util.List r4 = r9.getChanges()
            java.lang.Object r4 = r4.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
            java.util.List r5 = r10.getChanges()
            java.lang.Object r5 = r5.get(r3)
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            long r6 = r4.m5046getPositionF1C5BW0()
            long r4 = r5.m5046getPositionF1C5BW0()
            boolean r4 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r6, r4)
            if (r4 != 0) goto L45
            return r0
        L45:
            int r3 = r3 + 1
            goto L20
        L48:
            return r2
        L49:
            return r0
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public boolean buildCache(androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r37, androidx.compose.ui.layout.LayoutCoordinates r38, androidx.compose.ui.input.pointer.InternalPointerEvent r39, boolean r40) {
            r36 = this;
            r0 = r36
            r1 = r37
            r2 = r38
            r3 = r39
            boolean r4 = super.buildCache(r37, r38, r39, r40)
            androidx.compose.ui.Modifier$Node r5 = r0.modifierNode
            boolean r5 = r5.isAttached()
            r6 = 1
            if (r5 != 0) goto L16
            return r6
        L16:
            androidx.compose.ui.Modifier$Node r5 = r0.modifierNode
            r7 = 16
            int r8 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r7)
            r10 = 0
        L1f:
            r11 = 0
            if (r5 == 0) goto L74
            boolean r12 = r5 instanceof androidx.compose.ui.node.PointerInputModifierNode
            if (r12 == 0) goto L2f
            androidx.compose.ui.node.PointerInputModifierNode r5 = (androidx.compose.ui.node.PointerInputModifierNode) r5
            androidx.compose.ui.layout.LayoutCoordinates r5 = androidx.compose.ui.node.PointerInputModifierNodeKt.getLayoutCoordinates(r5)
            r0.coordinates = r5
            goto L6f
        L2f:
            int r12 = r5.getKindSet$ui_release()
            r12 = r12 & r8
            if (r12 == 0) goto L6f
            boolean r12 = r5 instanceof androidx.compose.ui.node.DelegatingNode
            if (r12 == 0) goto L6f
            r12 = r5
            androidx.compose.ui.node.DelegatingNode r12 = (androidx.compose.ui.node.DelegatingNode) r12
            androidx.compose.ui.Modifier$Node r12 = r12.getDelegate$ui_release()
            r13 = r11
        L42:
            if (r12 == 0) goto L6c
            int r14 = r12.getKindSet$ui_release()
            r14 = r14 & r8
            if (r14 == 0) goto L67
            int r13 = r13 + 1
            if (r13 != r6) goto L51
            r5 = r12
            goto L67
        L51:
            if (r10 != 0) goto L5a
            androidx.compose.runtime.collection.MutableVector r10 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r14 = new androidx.compose.ui.Modifier.Node[r7]
            r10.<init>(r14, r11)
        L5a:
            if (r5 == 0) goto L62
            if (r10 == 0) goto L61
            r10.add(r5)
        L61:
            r5 = 0
        L62:
            if (r10 == 0) goto L67
            r10.add(r12)
        L67:
            androidx.compose.ui.Modifier$Node r12 = r12.getChild$ui_release()
            goto L42
        L6c:
            if (r13 != r6) goto L6f
            goto L1f
        L6f:
            androidx.compose.ui.Modifier$Node r5 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r10)
            goto L1f
        L74:
            int r5 = r37.size()
            r7 = r11
        L79:
            if (r7 >= r5) goto L14c
            long r12 = r1.keyAt(r7)
            java.lang.Object r8 = r1.valueAt(r7)
            r14 = r8
            androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
            androidx.compose.ui.input.pointer.util.PointerIdArray r8 = r0.pointerIds
            boolean r8 = r8.contains(r12)
            if (r8 == 0) goto L13a
            long r9 = r14.m5047getPreviousPositionF1C5BW0()
            r33 = r7
            long r6 = r14.m5046getPositionF1C5BW0()
            boolean r15 = androidx.compose.ui.geometry.Offset.m3602isValidimpl(r9)
            if (r15 == 0) goto L135
            boolean r15 = androidx.compose.ui.geometry.Offset.m3602isValidimpl(r6)
            if (r15 == 0) goto L135
            java.util.ArrayList r15 = new java.util.ArrayList
            java.util.List r16 = r14.getHistorical()
            int r8 = r16.size()
            r15.<init>(r8)
            java.util.List r8 = r14.getHistorical()
            int r11 = r8.size()
            r34 = r5
            r5 = 0
        Lbc:
            if (r5 >= r11) goto L101
            java.lang.Object r16 = r8.get(r5)
            androidx.compose.ui.input.pointer.HistoricalChange r16 = (androidx.compose.ui.input.pointer.HistoricalChange) r16
            r35 = r4
            long r3 = r16.m4972getPositionF1C5BW0()
            boolean r17 = androidx.compose.ui.geometry.Offset.m3602isValidimpl(r3)
            if (r17 == 0) goto Lf2
            r17 = r8
            androidx.compose.ui.input.pointer.HistoricalChange r8 = new androidx.compose.ui.input.pointer.HistoricalChange
            long r19 = r16.getUptimeMillis()
            r26 = r11
            androidx.compose.ui.layout.LayoutCoordinates r11 = r0.coordinates
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            long r21 = r11.mo5184localPositionOfR5De75A(r2, r3)
            long r23 = r16.m4971getOriginalEventPositionF1C5BW0$ui_release()
            r25 = 0
            r18 = r8
            r18.<init>(r19, r21, r23, r25)
            r15.add(r8)
            goto Lf6
        Lf2:
            r17 = r8
            r26 = r11
        Lf6:
            int r5 = r5 + 1
            r3 = r39
            r8 = r17
            r11 = r26
            r4 = r35
            goto Lbc
        L101:
            r35 = r4
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r3 = r0.relevantChanges
            androidx.compose.ui.layout.LayoutCoordinates r4 = r0.coordinates
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            long r24 = r4.mo5184localPositionOfR5De75A(r2, r9)
            androidx.compose.ui.layout.LayoutCoordinates r4 = r0.coordinates
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            long r19 = r4.mo5184localPositionOfR5De75A(r2, r6)
            r28 = r15
            java.util.List r28 = (java.util.List) r28
            r31 = 731(0x2db, float:1.024E-42)
            r32 = 0
            r15 = 0
            r17 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            androidx.compose.ui.input.pointer.PointerInputChange r4 = androidx.compose.ui.input.pointer.PointerInputChange.m5035copyOHpmEuE$default(r14, r15, r17, r19, r21, r22, r24, r26, r27, r28, r29, r31, r32)
            r3.put(r12, r4)
            goto L140
        L135:
            r35 = r4
            r34 = r5
            goto L140
        L13a:
            r35 = r4
            r34 = r5
            r33 = r7
        L140:
            int r7 = r33 + 1
            r3 = r39
            r5 = r34
            r4 = r35
            r6 = 1
            r11 = 0
            goto L79
        L14c:
            r35 = r4
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r2 = r0.relevantChanges
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L164
            androidx.compose.ui.input.pointer.util.PointerIdArray r1 = r0.pointerIds
            r1.clear()
            androidx.compose.runtime.collection.MutableVector r1 = r36.getChildren()
            r1.clear()
            r2 = 1
            return r2
        L164:
            r2 = 1
            androidx.compose.ui.input.pointer.util.PointerIdArray r3 = r0.pointerIds
            int r3 = r3.getSize()
            int r3 = r3 - r2
        L16c:
            r2 = -1
            if (r2 >= r3) goto L183
            androidx.compose.ui.input.pointer.util.PointerIdArray r2 = r0.pointerIds
            long r4 = r2.m5141get_I2yYro(r3)
            boolean r2 = r1.containsKey(r4)
            if (r2 != 0) goto L180
            androidx.compose.ui.input.pointer.util.PointerIdArray r2 = r0.pointerIds
            r2.removeAt(r3)
        L180:
            int r3 = r3 + (-1)
            goto L16c
        L183:
            java.util.ArrayList r1 = new java.util.ArrayList
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r2 = r0.relevantChanges
            int r2 = r2.size()
            r1.<init>(r2)
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r2 = r0.relevantChanges
            int r2 = r2.size()
            r3 = 0
        L195:
            if (r3 >= r2) goto L1a3
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r4 = r0.relevantChanges
            java.lang.Object r4 = r4.valueAt(r3)
            r1.add(r4)
            int r3 = r3 + 1
            goto L195
        L1a3:
            androidx.compose.ui.input.pointer.PointerEvent r2 = new androidx.compose.ui.input.pointer.PointerEvent
            java.util.List r1 = (java.util.List) r1
            r3 = r39
            r2.<init>(r1, r3)
            java.util.List r1 = r2.getChanges()
            int r4 = r1.size()
            r5 = 0
        L1b5:
            if (r5 >= r4) goto L1cd
            java.lang.Object r6 = r1.get(r5)
            r7 = r6
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            long r7 = r7.m5044getIdJ3iCeTQ()
            boolean r7 = r3.m4975activeHoverEvent0FcD4WY(r7)
            if (r7 == 0) goto L1ca
            r9 = r6
            goto L1ce
        L1ca:
            int r5 = r5 + 1
            goto L1b5
        L1cd:
            r9 = 0
        L1ce:
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            if (r9 == 0) goto L28d
            if (r40 != 0) goto L1d8
            r1 = 0
            r0.isIn = r1
            goto L1fb
        L1d8:
            r1 = 0
            boolean r3 = r0.isIn
            if (r3 != 0) goto L1fb
            boolean r3 = r9.getPressed()
            if (r3 != 0) goto L1e9
            boolean r3 = r9.getPreviousPressed()
            if (r3 == 0) goto L1fb
        L1e9:
            androidx.compose.ui.layout.LayoutCoordinates r3 = r0.coordinates
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            long r3 = r3.mo5183getSizeYbymL2g()
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventKt.m4990isOutOfBoundsO0kMr_c(r9, r3)
            r4 = 1
            r3 = r3 ^ r4
            r0.isIn = r3
            goto L1fc
        L1fb:
            r4 = 1
        L1fc:
            boolean r3 = r0.isIn
            boolean r5 = r0.wasIn
            if (r3 == r5) goto L247
            int r3 = r2.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r5 = r5.m5001getMove7fucELk()
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r3, r5)
            if (r3 != 0) goto L232
            int r3 = r2.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r5 = r5.m4999getEnter7fucELk()
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r3, r5)
            if (r3 != 0) goto L232
            int r3 = r2.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r5 = r5.m5000getExit7fucELk()
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r3, r5)
            if (r3 == 0) goto L247
        L232:
            boolean r3 = r0.isIn
            if (r3 == 0) goto L23d
            androidx.compose.ui.input.pointer.PointerEventType$Companion r3 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r3 = r3.m4999getEnter7fucELk()
            goto L243
        L23d:
            androidx.compose.ui.input.pointer.PointerEventType$Companion r3 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r3 = r3.m5000getExit7fucELk()
        L243:
            r2.m4989setTypeEhbLWgg$ui_release(r3)
            goto L28f
        L247:
            int r3 = r2.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r5 = r5.m4999getEnter7fucELk()
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r3, r5)
            if (r3 == 0) goto L269
            boolean r3 = r0.wasIn
            if (r3 == 0) goto L269
            boolean r3 = r0.hasExited
            if (r3 != 0) goto L269
            androidx.compose.ui.input.pointer.PointerEventType$Companion r3 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r3 = r3.m5001getMove7fucELk()
            r2.m4989setTypeEhbLWgg$ui_release(r3)
            goto L28f
        L269:
            int r3 = r2.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r5 = r5.m5000getExit7fucELk()
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r3, r5)
            if (r3 == 0) goto L28f
            boolean r3 = r0.isIn
            if (r3 == 0) goto L28f
            boolean r3 = r9.getPressed()
            if (r3 == 0) goto L28f
            androidx.compose.ui.input.pointer.PointerEventType$Companion r3 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r3 = r3.m5001getMove7fucELk()
            r2.m4989setTypeEhbLWgg$ui_release(r3)
            goto L28f
        L28d:
            r1 = 0
            r4 = 1
        L28f:
            if (r35 != 0) goto L2ac
            int r3 = r2.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r5 = r5.m5001getMove7fucELk()
            boolean r3 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r3, r5)
            if (r3 == 0) goto L2ac
            androidx.compose.ui.input.pointer.PointerEvent r3 = r0.pointerEvent
            boolean r3 = r0.hasPositionChanged(r3, r2)
            if (r3 == 0) goto L2aa
            goto L2ac
        L2aa:
            r6 = r1
            goto L2ad
        L2ac:
            r6 = r4
        L2ad:
            r0.pointerEvent = r2
            return r6
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public void cleanUpHits(androidx.compose.ui.input.pointer.InternalPointerEvent r10) {
            r9 = this;
            super.cleanUpHits(r10)
            androidx.compose.ui.input.pointer.PointerEvent r0 = r9.pointerEvent
            if (r0 != 0) goto L8
            return
        L8:
            boolean r1 = r9.isIn
            r9.wasIn = r1
            java.util.List r1 = r0.getChanges()
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        L16:
            if (r4 >= r2) goto L40
            java.lang.Object r5 = r1.get(r4)
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            boolean r6 = r5.getPressed()
            long r7 = r5.m5044getIdJ3iCeTQ()
            boolean r7 = r10.m4975activeHoverEvent0FcD4WY(r7)
            boolean r8 = r9.isIn
            if (r6 != 0) goto L30
            if (r7 == 0) goto L34
        L30:
            if (r6 != 0) goto L3d
            if (r8 != 0) goto L3d
        L34:
            androidx.compose.ui.input.pointer.util.PointerIdArray r6 = r9.pointerIds
            long r7 = r5.m5044getIdJ3iCeTQ()
            r6.m5142remove0FcD4WY(r7)
        L3d:
            int r4 = r4 + 1
            goto L16
        L40:
            r9.isIn = r3
            int r10 = r0.m4988getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r0 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r0 = r0.m5000getExit7fucELk()
            boolean r10 = androidx.compose.ui.input.pointer.PointerEventType.m4995equalsimpl0(r10, r0)
            r9.hasExited = r10
            return
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public void dispatchCancel() {
            r10 = this;
            androidx.compose.runtime.collection.MutableVector r0 = r10.getChildren()
            int r1 = r0.getSize()
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto L1b
            java.lang.Object[] r0 = r0.getContent()
            r4 = r2
        L11:
            r5 = r0[r4]
            androidx.compose.ui.input.pointer.Node r5 = (androidx.compose.ui.input.pointer.Node) r5
            r5.dispatchCancel()
            int r4 = r4 + r3
            if (r4 < r1) goto L11
        L1b:
            androidx.compose.ui.Modifier$Node r0 = r10.modifierNode
            r1 = 16
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r5 = 0
            r6 = r5
        L25:
            if (r0 == 0) goto L76
            boolean r7 = r0 instanceof androidx.compose.ui.node.PointerInputModifierNode
            if (r7 == 0) goto L31
            androidx.compose.ui.node.PointerInputModifierNode r0 = (androidx.compose.ui.node.PointerInputModifierNode) r0
            r0.onCancelPointerInput()
            goto L71
        L31:
            int r7 = r0.getKindSet$ui_release()
            r7 = r7 & r4
            if (r7 == 0) goto L71
            boolean r7 = r0 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L71
            r7 = r0
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r2
        L44:
            if (r7 == 0) goto L6e
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r4
            if (r9 == 0) goto L69
            int r8 = r8 + 1
            if (r8 != r3) goto L53
            r0 = r7
            goto L69
        L53:
            if (r6 != 0) goto L5c
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r1]
            r6.<init>(r9, r2)
        L5c:
            if (r0 == 0) goto L64
            if (r6 == 0) goto L63
            r6.add(r0)
        L63:
            r0 = r5
        L64:
            if (r6 == 0) goto L69
            r6.add(r7)
        L69:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L44
        L6e:
            if (r8 != r3) goto L71
            goto L25
        L71:
            androidx.compose.ui.Modifier$Node r0 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L25
        L76:
            return
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public boolean dispatchFinalEventPass(androidx.compose.ui.input.pointer.InternalPointerEvent r14) {
            r13 = this;
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r0 = r13.relevantChanges
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto Lb
            goto La2
        Lb:
            androidx.compose.ui.Modifier$Node r0 = r13.modifierNode
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L15
            goto La2
        L15:
            androidx.compose.ui.input.pointer.PointerEvent r0 = r13.pointerEvent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.layout.LayoutCoordinates r2 = r13.coordinates
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            long r2 = r2.mo5183getSizeYbymL2g()
            androidx.compose.ui.Modifier$Node r4 = r13.modifierNode
            r5 = 16
            int r6 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r5)
            r7 = 0
            r8 = r7
        L2d:
            r9 = 1
            if (r4 == 0) goto L81
            boolean r10 = r4 instanceof androidx.compose.ui.node.PointerInputModifierNode
            if (r10 == 0) goto L3c
            androidx.compose.ui.node.PointerInputModifierNode r4 = (androidx.compose.ui.node.PointerInputModifierNode) r4
            androidx.compose.ui.input.pointer.PointerEventPass r9 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r4.mo209onPointerEventH0pRuoY(r0, r9, r2)
            goto L7c
        L3c:
            int r10 = r4.getKindSet$ui_release()
            r10 = r10 & r6
            if (r10 == 0) goto L7c
            boolean r10 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r10 == 0) goto L7c
            r10 = r4
            androidx.compose.ui.node.DelegatingNode r10 = (androidx.compose.ui.node.DelegatingNode) r10
            androidx.compose.ui.Modifier$Node r10 = r10.getDelegate$ui_release()
            r11 = r1
        L4f:
            if (r10 == 0) goto L79
            int r12 = r10.getKindSet$ui_release()
            r12 = r12 & r6
            if (r12 == 0) goto L74
            int r11 = r11 + 1
            if (r11 != r9) goto L5e
            r4 = r10
            goto L74
        L5e:
            if (r8 != 0) goto L67
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r12 = new androidx.compose.ui.Modifier.Node[r5]
            r8.<init>(r12, r1)
        L67:
            if (r4 == 0) goto L6f
            if (r8 == 0) goto L6e
            r8.add(r4)
        L6e:
            r4 = r7
        L6f:
            if (r8 == 0) goto L74
            r8.add(r10)
        L74:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto L4f
        L79:
            if (r11 != r9) goto L7c
            goto L2d
        L7c:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r8)
            goto L2d
        L81:
            androidx.compose.ui.Modifier$Node r0 = r13.modifierNode
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto La1
            androidx.compose.runtime.collection.MutableVector r0 = r13.getChildren()
            int r2 = r0.getSize()
            if (r2 <= 0) goto La1
            java.lang.Object[] r0 = r0.getContent()
        L97:
            r3 = r0[r1]
            androidx.compose.ui.input.pointer.Node r3 = (androidx.compose.ui.input.pointer.Node) r3
            r3.dispatchFinalEventPass(r14)
            int r1 = r1 + r9
            if (r1 < r2) goto L97
        La1:
            r1 = r9
        La2:
            r13.cleanUpHits(r14)
            r13.clearCache()
            return r1
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public boolean dispatchMainEventPass(androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r12, androidx.compose.ui.layout.LayoutCoordinates r13, androidx.compose.ui.input.pointer.InternalPointerEvent r14, boolean r15) {
            r11 = this;
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r12 = r11.relevantChanges
            boolean r12 = r12.isEmpty()
            r13 = 0
            if (r12 == 0) goto Lb
            goto L10c
        Lb:
            androidx.compose.ui.Modifier$Node r12 = r11.modifierNode
            boolean r12 = r12.isAttached()
            if (r12 != 0) goto L15
            goto L10c
        L15:
            androidx.compose.ui.input.pointer.PointerEvent r12 = r11.pointerEvent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)
            androidx.compose.ui.layout.LayoutCoordinates r0 = r11.coordinates
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r0 = r0.mo5183getSizeYbymL2g()
            androidx.compose.ui.Modifier$Node r2 = r11.modifierNode
            r3 = 16
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r5 = 0
            r6 = r5
        L2d:
            r7 = 1
            if (r2 == 0) goto L81
            boolean r8 = r2 instanceof androidx.compose.ui.node.PointerInputModifierNode
            if (r8 == 0) goto L3c
            androidx.compose.ui.node.PointerInputModifierNode r2 = (androidx.compose.ui.node.PointerInputModifierNode) r2
            androidx.compose.ui.input.pointer.PointerEventPass r7 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r2.mo209onPointerEventH0pRuoY(r12, r7, r0)
            goto L7c
        L3c:
            int r8 = r2.getKindSet$ui_release()
            r8 = r8 & r4
            if (r8 == 0) goto L7c
            boolean r8 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto L7c
            r8 = r2
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r13
        L4f:
            if (r8 == 0) goto L79
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r4
            if (r10 == 0) goto L74
            int r9 = r9 + 1
            if (r9 != r7) goto L5e
            r2 = r8
            goto L74
        L5e:
            if (r6 != 0) goto L67
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r3]
            r6.<init>(r10, r13)
        L67:
            if (r2 == 0) goto L6f
            if (r6 == 0) goto L6e
            r6.add(r2)
        L6e:
            r2 = r5
        L6f:
            if (r6 == 0) goto L74
            r6.add(r8)
        L74:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L4f
        L79:
            if (r9 != r7) goto L7c
            goto L2d
        L7c:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L2d
        L81:
            androidx.compose.ui.Modifier$Node r2 = r11.modifierNode
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto La9
            androidx.compose.runtime.collection.MutableVector r2 = r11.getChildren()
            int r4 = r2.getSize()
            if (r4 <= 0) goto La9
            java.lang.Object[] r2 = r2.getContent()
            r6 = r13
        L98:
            r8 = r2[r6]
            androidx.compose.ui.input.pointer.Node r8 = (androidx.compose.ui.input.pointer.Node) r8
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r9 = r11.relevantChanges
            androidx.compose.ui.layout.LayoutCoordinates r10 = r11.coordinates
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            r8.dispatchMainEventPass(r9, r10, r14, r15)
            int r6 = r6 + r7
            if (r6 < r4) goto L98
        La9:
            androidx.compose.ui.Modifier$Node r14 = r11.modifierNode
            boolean r14 = r14.isAttached()
            if (r14 == 0) goto L10b
            androidx.compose.ui.Modifier$Node r14 = r11.modifierNode
            int r15 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r5
        Lb8:
            if (r14 == 0) goto L10b
            boolean r4 = r14 instanceof androidx.compose.ui.node.PointerInputModifierNode
            if (r4 == 0) goto Lc6
            androidx.compose.ui.node.PointerInputModifierNode r14 = (androidx.compose.ui.node.PointerInputModifierNode) r14
            androidx.compose.ui.input.pointer.PointerEventPass r4 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r14.mo209onPointerEventH0pRuoY(r12, r4, r0)
            goto L106
        Lc6:
            int r4 = r14.getKindSet$ui_release()
            r4 = r4 & r15
            if (r4 == 0) goto L106
            boolean r4 = r14 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L106
            r4 = r14
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r6 = r13
        Ld9:
            if (r4 == 0) goto L103
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r15
            if (r8 == 0) goto Lfe
            int r6 = r6 + 1
            if (r6 != r7) goto Le8
            r14 = r4
            goto Lfe
        Le8:
            if (r2 != 0) goto Lf1
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r3]
            r2.<init>(r8, r13)
        Lf1:
            if (r14 == 0) goto Lf9
            if (r2 == 0) goto Lf8
            r2.add(r14)
        Lf8:
            r14 = r5
        Lf9:
            if (r2 == 0) goto Lfe
            r2.add(r4)
        Lfe:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto Ld9
        L103:
            if (r6 != r7) goto L106
            goto Lb8
        L106:
            androidx.compose.ui.Modifier$Node r14 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r2)
            goto Lb8
        L10b:
            r13 = r7
        L10c:
            return r13
    }

    public final androidx.compose.ui.Modifier.Node getModifierNode() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.modifierNode
            return r0
    }

    public final androidx.compose.ui.input.pointer.util.PointerIdArray getPointerIds() {
            r1 = this;
            androidx.compose.ui.input.pointer.util.PointerIdArray r0 = r1.pointerIds
            return r0
    }

    public final void markIsIn() {
            r1 = this;
            r0 = 1
            r1.isIn = r0
            return
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public void removeInvalidPointerIdsAndChanges(long r5, androidx.collection.MutableObjectList<androidx.compose.ui.input.pointer.Node> r7) {
            r4 = this;
            androidx.compose.ui.input.pointer.util.PointerIdArray r0 = r4.pointerIds
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L18
            boolean r0 = r7.contains(r4)
            if (r0 != 0) goto L18
            androidx.compose.ui.input.pointer.util.PointerIdArray r0 = r4.pointerIds
            r0.remove(r5)
            androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r0 = r4.relevantChanges
            r0.remove(r5)
        L18:
            androidx.compose.runtime.collection.MutableVector r0 = r4.getChildren()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L32
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        L27:
            r3 = r0[r2]
            androidx.compose.ui.input.pointer.Node r3 = (androidx.compose.ui.input.pointer.Node) r3
            r3.removeInvalidPointerIdsAndChanges(r5, r7)
            int r2 = r2 + 1
            if (r2 < r1) goto L27
        L32:
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Node(pointerInputFilter="
            r0.<init>(r1)
            androidx.compose.ui.Modifier$Node r1 = r2.modifierNode
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", children="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.runtime.collection.MutableVector r1 = r2.getChildren()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", pointerIds="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.input.pointer.util.PointerIdArray r1 = r2.pointerIds
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
