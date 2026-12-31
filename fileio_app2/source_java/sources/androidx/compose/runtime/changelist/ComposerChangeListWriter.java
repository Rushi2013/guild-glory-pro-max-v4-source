package androidx.compose.runtime.changelist;
/* compiled from: ComposerChangeListWriter.kt */
@kotlin.Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u0081\u00012\u00020\u0001:\u0002\u0081\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001J\u001e\u0010(\u001a\u00020$2\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010*2\u0006\u0010+\u001a\u00020,J(\u0010-\u001a\u00020$2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000203J\u0006\u00105\u001a\u00020$J\u0016\u00106\u001a\u00020$2\u0006\u00107\u001a\u00020,2\u0006\u0010%\u001a\u00020&J\"\u00108\u001a\u00020$2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020$0:2\u0006\u0010<\u001a\u00020;J\u0006\u0010=\u001a\u00020$J\u0006\u0010>\u001a\u00020$J\u0006\u0010?\u001a\u00020$J\u0016\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u0012J\u0006\u0010C\u001a\u00020$J\u0010\u0010D\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010E\u001a\u00020$H\u0002J\u0006\u0010F\u001a\u00020$J\u001a\u0010G\u001a\u00020$2\u0006\u0010H\u001a\u00020\u00052\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,J\u0016\u0010I\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u00102\u001a\u00020JJ\u001e\u0010I\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u00102\u001a\u00020J2\u0006\u0010K\u001a\u00020LJ\u000e\u0010M\u001a\u00020$2\u0006\u0010N\u001a\u00020\u0012J\u0010\u0010O\u001a\u00020$2\b\u0010P\u001a\u0004\u0018\u00010\u0001J\u001e\u0010Q\u001a\u00020$2\u0006\u00102\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u0012J\u000e\u0010S\u001a\u00020$2\u0006\u0010T\u001a\u00020\u0012J\u000e\u0010U\u001a\u00020$2\u0006\u0010T\u001a\u00020\u0012J\u0006\u0010V\u001a\u00020$J\b\u0010W\u001a\u00020$H\u0002J\b\u0010X\u001a\u00020$H\u0002J\b\u0010Y\u001a\u00020$H\u0002J\u0012\u0010Z\u001a\u00020$2\b\b\u0002\u0010[\u001a\u00020\fH\u0002J \u0010\\\u001a\u00020$2\u0006\u00104\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u0012H\u0002J\b\u0010]\u001a\u00020$H\u0002J\u0012\u0010^\u001a\u00020$2\b\b\u0002\u0010_\u001a\u00020\fH\u0002J\u0018\u0010`\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0006\u0010a\u001a\u00020$J\u0006\u0010b\u001a\u00020$J\u001e\u0010c\u001a\u00020$2\u0006\u0010<\u001a\u00020d2\u0006\u00100\u001a\u0002012\u0006\u0010e\u001a\u000203J\u000e\u0010f\u001a\u00020$2\u0006\u0010'\u001a\u00020gJ\u0006\u0010h\u001a\u00020$J\u0016\u0010i\u001a\u00020$2\u0006\u0010A\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\u0012J\u0006\u0010j\u001a\u00020$J\u0006\u0010k\u001a\u00020$J\u0014\u0010l\u001a\u00020$2\f\u0010m\u001a\b\u0012\u0004\u0012\u00020$0nJ\u0006\u0010o\u001a\u00020$J\u000e\u0010p\u001a\u00020$2\u0006\u0010R\u001a\u00020\u0012J \u0010q\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010r\u001a\u00020\u0012J\u0010\u0010s\u001a\u00020$2\b\u0010t\u001a\u0004\u0018\u00010\u0001J>\u0010u\u001a\u00020$\"\u0004\b\u0000\u0010v\"\u0004\b\u0001\u0010w2\u0006\u0010'\u001a\u0002Hw2\u001d\u0010x\u001a\u0019\u0012\u0004\u0012\u0002Hv\u0012\u0004\u0012\u0002Hw\u0012\u0004\u0012\u00020$0y¢\u0006\u0002\bz¢\u0006\u0002\u0010{J\u0018\u0010|\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010r\u001a\u00020\u0012J\u0010\u0010}\u001a\u00020$2\b\u0010P\u001a\u0004\u0018\u00010\u0001J\u001f\u0010~\u001a\u00020$2\u0006\u0010\u007f\u001a\u00020\u00052\f\u0010x\u001a\b\u0012\u0004\u0012\u00020$0nH\u0086\bJ\u0018\u0010\u0080\u0001\u001a\u00020$2\f\u0010x\u001a\b\u0012\u0004\u0012\u00020$0nH\u0086\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0082\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/ComposerChangeListWriter;", "", "composer", "Landroidx/compose/runtime/ComposerImpl;", "changeList", "Landroidx/compose/runtime/changelist/ChangeList;", "(Landroidx/compose/runtime/ComposerImpl;Landroidx/compose/runtime/changelist/ChangeList;)V", "getChangeList", "()Landroidx/compose/runtime/changelist/ChangeList;", "setChangeList", "(Landroidx/compose/runtime/changelist/ChangeList;)V", "implicitRootStart", "", "getImplicitRootStart", "()Z", "setImplicitRootStart", "(Z)V", "moveCount", "", "moveFrom", "moveTo", "pastParent", "getPastParent", "pendingDownNodes", "Landroidx/compose/runtime/Stack;", "pendingUps", "reader", "Landroidx/compose/runtime/SlotReader;", "getReader", "()Landroidx/compose/runtime/SlotReader;", "removeFrom", "startedGroup", "startedGroups", "Landroidx/compose/runtime/IntStack;", "writersReaderDelta", "appendValue", "", "anchor", "Landroidx/compose/runtime/Anchor;", "value", "copyNodesToNewAnchorLocation", "nodes", "", "effectiveNodeIndex", "Landroidx/compose/runtime/internal/IntRef;", "copySlotTableToAnchorLocation", "resolvedState", "Landroidx/compose/runtime/MovableContentState;", "parentContext", "Landroidx/compose/runtime/CompositionContext;", "from", "Landroidx/compose/runtime/MovableContentStateReference;", "to", "deactivateCurrentGroup", "determineMovableContentNodeIndex", "effectiveNodeIndexOut", "endCompositionScope", "action", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composition;", "composition", "endCurrentGroup", "endMovableContentPlacement", "endNodeMovement", "endNodeMovementAndDeleteNode", "nodeIndex", "group", "endRoot", "ensureGroupStarted", "ensureRootStarted", "finalizeComposition", "includeOperationsIn", "other", "insertSlots", "Landroidx/compose/runtime/SlotTable;", "fixups", "Landroidx/compose/runtime/changelist/FixupList;", "moveCurrentGroup", "offset", "moveDown", "node", "moveNode", "count", "moveReaderRelativeTo", "location", "moveReaderToAbsolute", "moveUp", "pushApplierOperationPreamble", "pushPendingUpsAndDowns", "pushSlotEditingOperationPreamble", "pushSlotTableOperationPreamble", "useParentSlot", "realizeMoveNode", "realizeNodeMovementOperations", "realizeOperationLocation", "forParent", "realizeRemoveNode", "recordSlotEditing", "releaseMovableContent", "releaseMovableGroupAtCurrent", "Landroidx/compose/runtime/ControlledComposition;", "reference", "remember", "Landroidx/compose/runtime/RememberObserver;", "removeCurrentGroup", "removeNode", "resetSlots", "resetTransientState", "sideEffect", "effect", "Lkotlin/Function0;", "skipToEndOfCurrentGroup", "trimValues", "updateAnchoredValue", "groupSlotIndex", "updateAuxData", "data", "updateNode", "T", "V", "block", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "updateValue", "useNode", "withChangeList", "newChangeList", "withoutImplicitRootStart", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposerChangeListWriter {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.changelist.ComposerChangeListWriter.Companion Companion = null;
    private static final int invalidGroupLocation = -2;
    private androidx.compose.runtime.changelist.ChangeList changeList;
    private final androidx.compose.runtime.ComposerImpl composer;
    private boolean implicitRootStart;
    private int moveCount;
    private int moveFrom;
    private int moveTo;
    private androidx.compose.runtime.Stack<java.lang.Object> pendingDownNodes;
    private int pendingUps;
    private int removeFrom;
    private boolean startedGroup;
    private final androidx.compose.runtime.IntStack startedGroups;
    private int writersReaderDelta;

    /* compiled from: ComposerChangeListWriter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/changelist/ComposerChangeListWriter$Companion;", "", "()V", "invalidGroupLocation", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.runtime.changelist.ComposerChangeListWriter$Companion r0 = new androidx.compose.runtime.changelist.ComposerChangeListWriter$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.changelist.ComposerChangeListWriter.Companion = r0
            r0 = 8
            androidx.compose.runtime.changelist.ComposerChangeListWriter.$stable = r0
            return
    }

    public ComposerChangeListWriter(androidx.compose.runtime.ComposerImpl r1, androidx.compose.runtime.changelist.ChangeList r2) {
            r0 = this;
            r0.<init>()
            r0.composer = r1
            r0.changeList = r2
            androidx.compose.runtime.IntStack r1 = new androidx.compose.runtime.IntStack
            r1.<init>()
            r0.startedGroups = r1
            r1 = 1
            r0.implicitRootStart = r1
            androidx.compose.runtime.Stack r1 = new androidx.compose.runtime.Stack
            r1.<init>()
            r0.pendingDownNodes = r1
            r1 = -1
            r0.removeFrom = r1
            r0.moveFrom = r1
            r0.moveTo = r1
            return
    }

    private final void ensureGroupStarted(androidx.compose.runtime.Anchor r4) {
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 1
            pushSlotTableOperationPreamble$default(r3, r1, r2, r0)
            androidx.compose.runtime.changelist.ChangeList r0 = r3.changeList
            r0.pushEnsureGroupStarted(r4)
            r3.startedGroup = r2
            return
    }

    private final void ensureRootStarted() {
            r3 = this;
            boolean r0 = r3.startedGroup
            if (r0 != 0) goto L15
            boolean r0 = r3.implicitRootStart
            if (r0 == 0) goto L15
            r0 = 0
            r1 = 0
            r2 = 1
            pushSlotTableOperationPreamble$default(r3, r0, r2, r1)
            androidx.compose.runtime.changelist.ChangeList r0 = r3.changeList
            r0.pushEnsureRootStarted()
            r3.startedGroup = r2
        L15:
            return
    }

    private final androidx.compose.runtime.SlotReader getReader() {
            r1 = this;
            androidx.compose.runtime.ComposerImpl r0 = r1.composer
            androidx.compose.runtime.SlotReader r0 = r0.getReader$runtime_release()
            return r0
    }

    public static /* synthetic */ void includeOperationsIn$default(androidx.compose.runtime.changelist.ComposerChangeListWriter r0, androidx.compose.runtime.changelist.ChangeList r1, androidx.compose.runtime.internal.IntRef r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.includeOperationsIn(r1, r2)
            return
    }

    private final void pushApplierOperationPreamble() {
            r0 = this;
            r0.pushPendingUpsAndDowns()
            return
    }

    private final void pushPendingUpsAndDowns() {
            r2 = this;
            int r0 = r2.pendingUps
            if (r0 <= 0) goto Lc
            androidx.compose.runtime.changelist.ChangeList r1 = r2.changeList
            r1.pushUps(r0)
            r0 = 0
            r2.pendingUps = r0
        Lc:
            androidx.compose.runtime.Stack<java.lang.Object> r0 = r2.pendingDownNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L24
            androidx.compose.runtime.changelist.ChangeList r0 = r2.changeList
            androidx.compose.runtime.Stack<java.lang.Object> r1 = r2.pendingDownNodes
            java.lang.Object[] r1 = r1.toArray()
            r0.pushDowns(r1)
            androidx.compose.runtime.Stack<java.lang.Object> r0 = r2.pendingDownNodes
            r0.clear()
        L24:
            return
    }

    private final void pushSlotEditingOperationPreamble() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            realizeOperationLocation$default(r3, r2, r0, r1)
            r3.recordSlotEditing()
            return
    }

    private final void pushSlotTableOperationPreamble(boolean r1) {
            r0 = this;
            r0.realizeOperationLocation(r1)
            return
    }

    static /* synthetic */ void pushSlotTableOperationPreamble$default(androidx.compose.runtime.changelist.ComposerChangeListWriter r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.pushSlotTableOperationPreamble(r1)
            return
    }

    private final void realizeMoveNode(int r2, int r3, int r4) {
            r1 = this;
            r1.pushApplierOperationPreamble()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushMoveNode(r2, r3, r4)
            return
    }

    private final void realizeNodeMovementOperations() {
            r4 = this;
            int r0 = r4.moveCount
            if (r0 <= 0) goto L1d
            int r1 = r4.removeFrom
            r2 = -1
            if (r1 < 0) goto Lf
            r4.realizeRemoveNode(r1, r0)
            r4.removeFrom = r2
            goto L1a
        Lf:
            int r1 = r4.moveTo
            int r3 = r4.moveFrom
            r4.realizeMoveNode(r1, r3, r0)
            r4.moveFrom = r2
            r4.moveTo = r2
        L1a:
            r0 = 0
            r4.moveCount = r0
        L1d:
            return
    }

    private final void realizeOperationLocation(boolean r3) {
            r2 = this;
            if (r3 == 0) goto Lb
            androidx.compose.runtime.SlotReader r3 = r2.getReader()
            int r3 = r3.getParent()
            goto L13
        Lb:
            androidx.compose.runtime.SlotReader r3 = r2.getReader()
            int r3 = r3.getCurrentGroup()
        L13:
            int r0 = r2.writersReaderDelta
            int r0 = r3 - r0
            if (r0 < 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            if (r1 != 0) goto L23
            java.lang.String r1 = "Tried to seek backward"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r1)
        L23:
            if (r0 <= 0) goto L2c
            androidx.compose.runtime.changelist.ChangeList r1 = r2.changeList
            r1.pushAdvanceSlotsBy(r0)
            r2.writersReaderDelta = r3
        L2c:
            return
    }

    static /* synthetic */ void realizeOperationLocation$default(androidx.compose.runtime.changelist.ComposerChangeListWriter r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.realizeOperationLocation(r1)
            return
    }

    private final void realizeRemoveNode(int r2, int r3) {
            r1 = this;
            r1.pushApplierOperationPreamble()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushRemoveNode(r2, r3)
            return
    }

    public final void appendValue(androidx.compose.runtime.Anchor r2, java.lang.Object r3) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushAppendValue(r2, r3)
            return
    }

    public final void copyNodesToNewAnchorLocation(java.util.List<? extends java.lang.Object> r2, androidx.compose.runtime.internal.IntRef r3) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushCopyNodesToNewAnchorLocation(r2, r3)
            return
    }

    public final void copySlotTableToAnchorLocation(androidx.compose.runtime.MovableContentState r2, androidx.compose.runtime.CompositionContext r3, androidx.compose.runtime.MovableContentStateReference r4, androidx.compose.runtime.MovableContentStateReference r5) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushCopySlotTableToAnchorLocation(r2, r3, r4, r5)
            return
    }

    public final void deactivateCurrentGroup() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            pushSlotTableOperationPreamble$default(r3, r2, r0, r1)
            androidx.compose.runtime.changelist.ChangeList r0 = r3.changeList
            r0.pushDeactivateCurrentGroup()
            return
    }

    public final void determineMovableContentNodeIndex(androidx.compose.runtime.internal.IntRef r2, androidx.compose.runtime.Anchor r3) {
            r1 = this;
            r1.pushPendingUpsAndDowns()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushDetermineMovableContentNodeIndex(r2, r3)
            return
    }

    public final void endCompositionScope(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.Composition, kotlin.Unit> r2, androidx.compose.runtime.Composition r3) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushEndCompositionScope(r2, r3)
            return
    }

    public final void endCurrentGroup() {
            r5 = this;
            androidx.compose.runtime.SlotReader r0 = r5.getReader()
            int r0 = r0.getParent()
            androidx.compose.runtime.IntStack r1 = r5.startedGroups
            r2 = -1
            int r1 = r1.peekOr(r2)
            r3 = 1
            r4 = 0
            if (r1 > r0) goto L15
            r1 = r3
            goto L16
        L15:
            r1 = r4
        L16:
            if (r1 != 0) goto L1d
            java.lang.String r1 = "Missed recording an endGroup"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r1)
        L1d:
            androidx.compose.runtime.IntStack r1 = r5.startedGroups
            int r1 = r1.peekOr(r2)
            if (r1 != r0) goto L33
            r0 = 0
            pushSlotTableOperationPreamble$default(r5, r4, r3, r0)
            androidx.compose.runtime.IntStack r0 = r5.startedGroups
            r0.pop()
            androidx.compose.runtime.changelist.ChangeList r0 = r5.changeList
            r0.pushEndCurrentGroup()
        L33:
            return
    }

    public final void endMovableContentPlacement() {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushEndMovableContentPlacement()
            r0 = 0
            r1.writersReaderDelta = r0
            return
    }

    public final void endNodeMovement() {
            r0 = this;
            r0.realizeNodeMovementOperations()
            return
    }

    public final void endNodeMovementAndDeleteNode(int r2, int r3) {
            r1 = this;
            r1.endNodeMovement()
            r1.pushPendingUpsAndDowns()
            androidx.compose.runtime.SlotReader r0 = r1.getReader()
            boolean r0 = r0.isNode(r3)
            if (r0 == 0) goto L12
            r3 = 1
            goto L1a
        L12:
            androidx.compose.runtime.SlotReader r0 = r1.getReader()
            int r3 = r0.nodeCount(r3)
        L1a:
            if (r3 <= 0) goto L1f
            r1.removeNode(r2, r3)
        L1f:
            return
    }

    public final void endRoot() {
            r3 = this;
            boolean r0 = r3.startedGroup
            if (r0 == 0) goto L14
            r0 = 0
            r1 = 1
            r2 = 0
            pushSlotTableOperationPreamble$default(r3, r0, r1, r2)
            pushSlotTableOperationPreamble$default(r3, r0, r1, r2)
            androidx.compose.runtime.changelist.ChangeList r1 = r3.changeList
            r1.pushEndCurrentGroup()
            r3.startedGroup = r0
        L14:
            return
    }

    public final void finalizeComposition() {
            r1 = this;
            r1.pushPendingUpsAndDowns()
            androidx.compose.runtime.IntStack r0 = r1.startedGroups
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L10
            java.lang.String r0 = "Missed recording an endGroup()"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L10:
            return
    }

    public final androidx.compose.runtime.changelist.ChangeList getChangeList() {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            return r0
    }

    public final boolean getImplicitRootStart() {
            r1 = this;
            boolean r0 = r1.implicitRootStart
            return r0
    }

    public final boolean getPastParent() {
            r2 = this;
            androidx.compose.runtime.SlotReader r0 = r2.getReader()
            int r0 = r0.getParent()
            int r1 = r2.writersReaderDelta
            int r0 = r0 - r1
            if (r0 >= 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
    }

    public final void includeOperationsIn(androidx.compose.runtime.changelist.ChangeList r2, androidx.compose.runtime.internal.IntRef r3) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushExecuteOperationsIn(r2, r3)
            return
    }

    public final void insertSlots(androidx.compose.runtime.Anchor r2, androidx.compose.runtime.SlotTable r3) {
            r1 = this;
            r1.pushPendingUpsAndDowns()
            r1.pushSlotEditingOperationPreamble()
            r1.realizeNodeMovementOperations()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushInsertSlots(r2, r3)
            return
    }

    public final void insertSlots(androidx.compose.runtime.Anchor r2, androidx.compose.runtime.SlotTable r3, androidx.compose.runtime.changelist.FixupList r4) {
            r1 = this;
            r1.pushPendingUpsAndDowns()
            r1.pushSlotEditingOperationPreamble()
            r1.realizeNodeMovementOperations()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushInsertSlots(r2, r3, r4)
            return
    }

    public final void moveCurrentGroup(int r2) {
            r1 = this;
            r1.pushSlotEditingOperationPreamble()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushMoveCurrentGroup(r2)
            return
    }

    public final void moveDown(java.lang.Object r2) {
            r1 = this;
            r1.realizeNodeMovementOperations()
            androidx.compose.runtime.Stack<java.lang.Object> r0 = r1.pendingDownNodes
            r0.push(r2)
            return
    }

    public final void moveNode(int r4, int r5, int r6) {
            r3 = this;
            if (r6 <= 0) goto L1f
            int r0 = r3.moveCount
            if (r0 <= 0) goto L16
            int r1 = r3.moveFrom
            int r2 = r4 - r0
            if (r1 != r2) goto L16
            int r1 = r3.moveTo
            int r2 = r5 - r0
            if (r1 != r2) goto L16
            int r0 = r0 + r6
            r3.moveCount = r0
            goto L1f
        L16:
            r3.realizeNodeMovementOperations()
            r3.moveFrom = r4
            r3.moveTo = r5
            r3.moveCount = r6
        L1f:
            return
    }

    public final void moveReaderRelativeTo(int r3) {
            r2 = this;
            int r0 = r2.writersReaderDelta
            androidx.compose.runtime.SlotReader r1 = r2.getReader()
            int r1 = r1.getCurrentGroup()
            int r3 = r3 - r1
            int r0 = r0 + r3
            r2.writersReaderDelta = r0
            return
    }

    public final void moveReaderToAbsolute(int r1) {
            r0 = this;
            r0.writersReaderDelta = r1
            return
    }

    public final void moveUp() {
            r1 = this;
            r1.realizeNodeMovementOperations()
            androidx.compose.runtime.Stack<java.lang.Object> r0 = r1.pendingDownNodes
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L11
            androidx.compose.runtime.Stack<java.lang.Object> r0 = r1.pendingDownNodes
            r0.pop()
            goto L17
        L11:
            int r0 = r1.pendingUps
            int r0 = r0 + 1
            r1.pendingUps = r0
        L17:
            return
    }

    public final void recordSlotEditing() {
            r4 = this;
            androidx.compose.runtime.SlotReader r0 = r4.getReader()
            int r0 = r0.getSize()
            if (r0 <= 0) goto L2c
            androidx.compose.runtime.SlotReader r0 = r4.getReader()
            int r1 = r0.getParent()
            androidx.compose.runtime.IntStack r2 = r4.startedGroups
            r3 = -2
            int r2 = r2.peekOr(r3)
            if (r2 == r1) goto L2c
            r4.ensureRootStarted()
            if (r1 <= 0) goto L2c
            androidx.compose.runtime.Anchor r0 = r0.anchor(r1)
            androidx.compose.runtime.IntStack r2 = r4.startedGroups
            r2.push(r1)
            r4.ensureGroupStarted(r0)
        L2c:
            return
    }

    public final void releaseMovableContent() {
            r1 = this;
            r1.pushPendingUpsAndDowns()
            boolean r0 = r1.startedGroup
            if (r0 == 0) goto Ld
            r1.skipToEndOfCurrentGroup()
            r1.endRoot()
        Ld:
            return
    }

    public final void releaseMovableGroupAtCurrent(androidx.compose.runtime.ControlledComposition r2, androidx.compose.runtime.CompositionContext r3, androidx.compose.runtime.MovableContentStateReference r4) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushReleaseMovableGroupAtCurrent(r2, r3, r4)
            return
    }

    public final void remember(androidx.compose.runtime.RememberObserver r2) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushRemember(r2)
            return
    }

    public final void removeCurrentGroup() {
            r2 = this;
            r2.pushSlotEditingOperationPreamble()
            androidx.compose.runtime.changelist.ChangeList r0 = r2.changeList
            r0.pushRemoveCurrentGroup()
            int r0 = r2.writersReaderDelta
            androidx.compose.runtime.SlotReader r1 = r2.getReader()
            int r1 = r1.getGroupSize()
            int r0 = r0 + r1
            r2.writersReaderDelta = r0
            return
    }

    public final void removeNode(int r3, int r4) {
            r2 = this;
            if (r4 <= 0) goto L2c
            if (r3 < 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 != 0) goto L1b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid remove index "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L1b:
            int r0 = r2.removeFrom
            if (r0 != r3) goto L25
            int r3 = r2.moveCount
            int r3 = r3 + r4
            r2.moveCount = r3
            goto L2c
        L25:
            r2.realizeNodeMovementOperations()
            r2.removeFrom = r3
            r2.moveCount = r4
        L2c:
            return
    }

    public final void resetSlots() {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushResetSlots()
            return
    }

    public final void resetTransientState() {
            r2 = this;
            r0 = 0
            r2.startedGroup = r0
            androidx.compose.runtime.IntStack r1 = r2.startedGroups
            r1.clear()
            r2.writersReaderDelta = r0
            return
    }

    public final void setChangeList(androidx.compose.runtime.changelist.ChangeList r1) {
            r0 = this;
            r0.changeList = r1
            return
    }

    public final void setImplicitRootStart(boolean r1) {
            r0 = this;
            r0.implicitRootStart = r1
            return
    }

    public final void sideEffect(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushSideEffect(r2)
            return
    }

    public final void skipToEndOfCurrentGroup() {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushSkipToEndOfCurrentGroup()
            return
    }

    public final void trimValues(int r2) {
            r1 = this;
            if (r2 <= 0) goto La
            r1.pushSlotEditingOperationPreamble()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushTrimValues(r2)
        La:
            return
    }

    public final void updateAnchoredValue(java.lang.Object r2, androidx.compose.runtime.Anchor r3, int r4) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushUpdateAnchoredValue(r2, r3, r4)
            return
    }

    public final void updateAuxData(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            pushSlotTableOperationPreamble$default(r3, r2, r0, r1)
            androidx.compose.runtime.changelist.ChangeList r0 = r3.changeList
            r0.pushUpdateAuxData(r4)
            return
    }

    public final <T, V> void updateNode(V r2, kotlin.jvm.functions.Function2<? super T, ? super V, kotlin.Unit> r3) {
            r1 = this;
            r1.pushApplierOperationPreamble()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushUpdateNode(r2, r3)
            return
    }

    public final void updateValue(java.lang.Object r2, int r3) {
            r1 = this;
            r0 = 1
            r1.pushSlotTableOperationPreamble(r0)
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushUpdateValue(r2, r3)
            return
    }

    public final void useNode(java.lang.Object r2) {
            r1 = this;
            r1.pushApplierOperationPreamble()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changeList
            r0.pushUseNode(r2)
            return
    }

    public final void withChangeList(androidx.compose.runtime.changelist.ChangeList r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
            r2 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r2.getChangeList()
            r1 = 1
            r2.setChangeList(r3)     // Catch: java.lang.Throwable -> L15
            r4.invoke()     // Catch: java.lang.Throwable -> L15
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.setChangeList(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return
        L15:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.setChangeList(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r3
    }

    public final void withoutImplicitRootStart(kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
            r3 = this;
            boolean r0 = r3.getImplicitRootStart()
            r1 = 0
            r2 = 1
            r3.setImplicitRootStart(r1)     // Catch: java.lang.Throwable -> L16
            r4.invoke()     // Catch: java.lang.Throwable -> L16
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r3.setImplicitRootStart(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return
        L16:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            r3.setImplicitRootStart(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r4
    }
}
