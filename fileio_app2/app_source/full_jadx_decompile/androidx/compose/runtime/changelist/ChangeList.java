package androidx.compose.runtime.changelist;
/* compiled from: ChangeList.kt */
@kotlin.Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\"\u0010\u000b\u001a\u00020\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0006J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u001e\u0010\u001c\u001a\u00020\n2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001e2\u0006\u0010\u001f\u001a\u00020 J(\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'J\u0006\u0010)\u001a\u00020\nJ\u0016\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0019J\u001b\u0010,\u001a\u00020\n2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0-¢\u0006\u0002\u0010.J\"\u0010/\u001a\u00020\n2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\n012\u0006\u00103\u001a\u000202J\u0006\u00104\u001a\u00020\nJ\u0006\u00105\u001a\u00020\nJ\u000e\u00106\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u00107\u001a\u00020\nJ\u001a\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 J\u0016\u0010:\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010&\u001a\u00020;J\u001e\u0010:\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010&\u001a\u00020;2\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u0006J\u001e\u0010@\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u0006J\u001e\u0010B\u001a\u00020\n2\u0006\u00103\u001a\u00020C2\u0006\u0010$\u001a\u00020%2\u0006\u0010D\u001a\u00020'J\u000e\u0010E\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020FJ\u0006\u0010G\u001a\u00020\nJ\u0016\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0006J\u0006\u0010K\u001a\u00020\nJ\u0014\u0010L\u001a\u00020\n2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\n0NJ\u0006\u0010O\u001a\u00020\nJ\u000e\u0010P\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u0006J \u0010Q\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u0006J\u0010\u0010S\u001a\u00020\n2\b\u0010T\u001a\u0004\u0018\u00010\u001bJ>\u0010U\u001a\u00020\n\"\u0004\b\u0000\u0010V\"\u0004\b\u0001\u0010W2\u0006\u0010\u001a\u001a\u0002HW2\u001d\u0010X\u001a\u0019\u0012\u0004\u0012\u0002HV\u0012\u0004\u0012\u0002HW\u0012\u0004\u0012\u00020\n0Y¢\u0006\u0002\bZ¢\u0006\u0002\u0010[J\u0018\u0010\\\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010R\u001a\u00020\u0006J\u000e\u0010]\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u0006J\u0010\u0010^\u001a\u00020\n2\b\u0010_\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020aH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006c"}, d2 = {"Landroidx/compose/runtime/changelist/ChangeList;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "()V", "operations", "Landroidx/compose/runtime/changelist/Operations;", "size", "", "getSize", "()I", "clear", "", "executeAndFlushAllPendingChanges", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "isEmpty", "", "isNotEmpty", "pushAdvanceSlotsBy", "distance", "pushAppendValue", "anchor", "Landroidx/compose/runtime/Anchor;", "value", "", "pushCopyNodesToNewAnchorLocation", "nodes", "", "effectiveNodeIndex", "Landroidx/compose/runtime/internal/IntRef;", "pushCopySlotTableToAnchorLocation", "resolvedState", "Landroidx/compose/runtime/MovableContentState;", "parentContext", "Landroidx/compose/runtime/CompositionContext;", "from", "Landroidx/compose/runtime/MovableContentStateReference;", "to", "pushDeactivateCurrentGroup", "pushDetermineMovableContentNodeIndex", "effectiveNodeIndexOut", "pushDowns", "", "([Ljava/lang/Object;)V", "pushEndCompositionScope", "action", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composition;", "composition", "pushEndCurrentGroup", "pushEndMovableContentPlacement", "pushEnsureGroupStarted", "pushEnsureRootStarted", "pushExecuteOperationsIn", "changeList", "pushInsertSlots", "Landroidx/compose/runtime/SlotTable;", "fixups", "Landroidx/compose/runtime/changelist/FixupList;", "pushMoveCurrentGroup", "offset", "pushMoveNode", "count", "pushReleaseMovableGroupAtCurrent", "Landroidx/compose/runtime/ControlledComposition;", "reference", "pushRemember", "Landroidx/compose/runtime/RememberObserver;", "pushRemoveCurrentGroup", "pushRemoveNode", "removeFrom", "moveCount", "pushResetSlots", "pushSideEffect", "effect", "Lkotlin/Function0;", "pushSkipToEndOfCurrentGroup", "pushTrimValues", "pushUpdateAnchoredValue", "groupSlotIndex", "pushUpdateAuxData", "data", "pushUpdateNode", "T", "V", "block", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "pushUpdateValue", "pushUps", "pushUseNode", "node", "toDebugString", "", "linePrefix", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ChangeList extends androidx.compose.runtime.changelist.OperationsDebugStringFormattable {
    public static final int $stable = 8;
    private final androidx.compose.runtime.changelist.Operations operations;

    static {
            return
    }

    public ChangeList() {
            r1 = this;
            r1.<init>()
            androidx.compose.runtime.changelist.Operations r0 = new androidx.compose.runtime.changelist.Operations
            r0.<init>()
            r1.operations = r0
            return
    }

    public static /* synthetic */ void pushExecuteOperationsIn$default(androidx.compose.runtime.changelist.ChangeList r0, androidx.compose.runtime.changelist.ChangeList r1, androidx.compose.runtime.internal.IntRef r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.pushExecuteOperationsIn(r1, r2)
            return
    }

    public final void clear() {
            r1 = this;
            androidx.compose.runtime.changelist.Operations r0 = r1.operations
            r0.clear()
            return
    }

    public final void executeAndFlushAllPendingChanges(androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
            r1 = this;
            androidx.compose.runtime.changelist.Operations r0 = r1.operations
            r0.executeAndFlushAllPendingOperations(r2, r3, r4)
            return
    }

    public final int getSize() {
            r1 = this;
            androidx.compose.runtime.changelist.Operations r0 = r1.operations
            int r0 = r0.getSize()
            return r0
    }

    public final boolean isEmpty() {
            r1 = this;
            androidx.compose.runtime.changelist.Operations r0 = r1.operations
            boolean r0 = r0.isEmpty()
            return r0
    }

    public final boolean isNotEmpty() {
            r1 = this;
            androidx.compose.runtime.changelist.Operations r0 = r1.operations
            boolean r0 = r0.isNotEmpty()
            return r0
    }

    public final void pushAdvanceSlotsBy(int r13) {
            r12 = this;
            androidx.compose.runtime.changelist.Operations r0 = r12.operations
            androidx.compose.runtime.changelist.Operation$AdvanceSlotsBy r1 = androidx.compose.runtime.changelist.Operation.AdvanceSlotsBy.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$AdvanceSlotsBy r3 = androidx.compose.runtime.changelist.Operation.AdvanceSlotsBy.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            r4 = 1
            if (r13 != r2) goto L36
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L36
            r13 = r4
            goto L37
        L36:
            r13 = r3
        L37:
            if (r13 != 0) goto Le0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r5 = r3
            r6 = r5
        L44:
            java.lang.String r7 = ", "
            if (r5 >= r2) goto L66
            int r8 = r4 << r5
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto L63
            if (r6 <= 0) goto L56
            r13.append(r7)
        L56:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
            java.lang.String r7 = r1.mo3345intParamNamew8GmfQM(r7)
            r13.append(r7)
            int r6 = r6 + 1
        L63:
            int r5 = r5 + 1
            goto L44
        L66:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r8 = r1.getObjects()
            r9 = r3
        L79:
            if (r3 >= r8) goto L99
            int r10 = r4 << r3
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r10 = r10 & r11
            if (r10 == 0) goto L96
            if (r6 <= 0) goto L89
            r5.append(r7)
        L89:
            int r10 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r10 = r1.mo3346objectParamName31yXWZQ(r10)
            r5.append(r10)
            int r9 = r9 + 1
        L96:
            int r3 = r3 + 1
            goto L79
        L99:
            java.lang.String r0 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while pushing "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " int arguments ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r1 = ") and "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r9)
            java.lang.String r1 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        Le0:
            return
    }

    public final void pushAppendValue(androidx.compose.runtime.Anchor r12, java.lang.Object r13) {
            r11 = this;
            androidx.compose.runtime.changelist.Operations r0 = r11.operations
            androidx.compose.runtime.changelist.Operation$AppendValue r1 = androidx.compose.runtime.changelist.Operation.AppendValue.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$AppendValue r3 = androidx.compose.runtime.changelist.Operation.AppendValue.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$AppendValue r12 = androidx.compose.runtime.changelist.Operation.AppendValue.INSTANCE
            r12 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            r13 = r12
            goto L40
        L3f:
            r13 = r3
        L40:
            if (r13 != 0) goto Le9
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r4 = r3
            r5 = r4
        L4d:
            java.lang.String r6 = ", "
            if (r4 >= r2) goto L6f
            int r7 = r12 << r4
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto L6c
            if (r5 <= 0) goto L5f
            r13.append(r6)
        L5f:
            int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            java.lang.String r6 = r1.mo3345intParamNamew8GmfQM(r6)
            r13.append(r6)
            int r5 = r5 + 1
        L6c:
            int r4 = r4 + 1
            goto L4d
        L6f:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r1.getObjects()
            r8 = r3
        L82:
            if (r3 >= r7) goto La2
            int r9 = r12 << r3
            int r10 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r9 = r9 & r10
            if (r9 == 0) goto L9f
            if (r5 <= 0) goto L92
            r4.append(r6)
        L92:
            int r9 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r9 = r1.mo3346objectParamName31yXWZQ(r9)
            r4.append(r9)
            int r8 = r8 + 1
        L9f:
            int r3 = r3 + 1
            goto L82
        La2:
            java.lang.String r12 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " int arguments ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r13 = r0.append(r13)
            java.lang.String r0 = ") and "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r8)
            java.lang.String r0 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ")."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r12)
        Le9:
            return
    }

    public final void pushCopyNodesToNewAnchorLocation(java.util.List<? extends java.lang.Object> r12, androidx.compose.runtime.internal.IntRef r13) {
            r11 = this;
            r0 = r12
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf2
            androidx.compose.runtime.changelist.Operations r0 = r11.operations
            androidx.compose.runtime.changelist.Operation$CopyNodesToNewAnchorLocation r1 = androidx.compose.runtime.changelist.Operation.CopyNodesToNewAnchorLocation.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$CopyNodesToNewAnchorLocation r3 = androidx.compose.runtime.changelist.Operation.CopyNodesToNewAnchorLocation.INSTANCE
            r3 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$CopyNodesToNewAnchorLocation r12 = androidx.compose.runtime.changelist.Operation.CopyNodesToNewAnchorLocation.INSTANCE
            r12 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L48
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L48
            r13 = r3
            goto L49
        L48:
            r13 = r12
        L49:
            if (r13 != 0) goto Lf2
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r4 = r12
            r5 = r4
        L56:
            java.lang.String r6 = ", "
            if (r4 >= r2) goto L78
            int r7 = r3 << r4
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto L75
            if (r5 <= 0) goto L68
            r13.append(r6)
        L68:
            int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            java.lang.String r6 = r1.mo3345intParamNamew8GmfQM(r6)
            r13.append(r6)
            int r5 = r5 + 1
        L75:
            int r4 = r4 + 1
            goto L56
        L78:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r1.getObjects()
            r8 = r12
        L8b:
            if (r12 >= r7) goto Lab
            int r9 = r3 << r12
            int r10 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r9 = r9 & r10
            if (r9 == 0) goto La8
            if (r5 <= 0) goto L9b
            r4.append(r6)
        L9b:
            int r9 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            java.lang.String r9 = r1.mo3346objectParamName31yXWZQ(r9)
            r4.append(r9)
            int r8 = r8 + 1
        La8:
            int r12 = r12 + 1
            goto L8b
        Lab:
            java.lang.String r12 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " int arguments ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r13 = r0.append(r13)
            java.lang.String r0 = ") and "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r8)
            java.lang.String r0 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ")."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r12)
        Lf2:
            return
    }

    public final void pushCopySlotTableToAnchorLocation(androidx.compose.runtime.MovableContentState r10, androidx.compose.runtime.CompositionContext r11, androidx.compose.runtime.MovableContentStateReference r12, androidx.compose.runtime.MovableContentStateReference r13) {
            r9 = this;
            androidx.compose.runtime.changelist.Operations r0 = r9.operations
            androidx.compose.runtime.changelist.Operation$CopySlotTableToAnchorLocation r1 = androidx.compose.runtime.changelist.Operation.CopySlotTableToAnchorLocation.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$CopySlotTableToAnchorLocation r3 = androidx.compose.runtime.changelist.Operation.CopySlotTableToAnchorLocation.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r10)
            androidx.compose.runtime.changelist.Operation$CopySlotTableToAnchorLocation r10 = androidx.compose.runtime.changelist.Operation.CopySlotTableToAnchorLocation.INSTANCE
            r10 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r10)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r11)
            androidx.compose.runtime.changelist.Operation$CopySlotTableToAnchorLocation r11 = androidx.compose.runtime.changelist.Operation.CopySlotTableToAnchorLocation.INSTANCE
            r11 = 3
            int r11 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r11)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r11, r13)
            androidx.compose.runtime.changelist.Operation$CopySlotTableToAnchorLocation r11 = androidx.compose.runtime.changelist.Operation.CopySlotTableToAnchorLocation.INSTANCE
            r11 = 2
            int r11 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r11)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r11, r12)
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r12 = r1.getInts()
            int r12 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r12)
            if (r11 != r12) goto L53
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r12 = r1.getObjects()
            int r12 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r12)
            if (r11 != r12) goto L53
            r11 = r10
            goto L54
        L53:
            r11 = r3
        L54:
            if (r11 != 0) goto Lfd
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            int r12 = r1.getInts()
            r13 = r3
            r2 = r13
        L61:
            java.lang.String r4 = ", "
            if (r13 >= r12) goto L83
            int r5 = r10 << r13
            int r6 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r5 = r5 & r6
            if (r5 == 0) goto L80
            if (r2 <= 0) goto L73
            r11.append(r4)
        L73:
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r13)
            java.lang.String r4 = r1.mo3345intParamNamew8GmfQM(r4)
            r11.append(r4)
            int r2 = r2 + 1
        L80:
            int r13 = r13 + 1
            goto L61
        L83:
            java.lang.String r11 = r11.toString()
            java.lang.String r12 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r5 = r1.getObjects()
            r6 = r3
        L96:
            if (r3 >= r5) goto Lb6
            int r7 = r10 << r3
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto Lb3
            if (r2 <= 0) goto La6
            r13.append(r4)
        La6:
            int r7 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r7 = r1.mo3346objectParamName31yXWZQ(r7)
            r13.append(r7)
            int r6 = r6 + 1
        Lb3:
            int r3 = r3 + 1
            goto L96
        Lb6:
            java.lang.String r10 = r13.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Error while pushing "
            r12.<init>(r13)
            java.lang.StringBuilder r12 = r12.append(r1)
            java.lang.String r13 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r12 = r12.append(r2)
            java.lang.String r13 = " int arguments ("
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r11 = r12.append(r11)
            java.lang.String r12 = ") and "
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r6)
            java.lang.String r12 = " object arguments ("
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r10 = r11.append(r10)
            java.lang.String r11 = ")."
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r10)
        Lfd:
            return
    }

    public final void pushDeactivateCurrentGroup() {
            r2 = this;
            androidx.compose.runtime.changelist.Operations r0 = r2.operations
            androidx.compose.runtime.changelist.Operation$DeactivateCurrentGroup r1 = androidx.compose.runtime.changelist.Operation.DeactivateCurrentGroup.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.push(r1)
            return
    }

    public final void pushDetermineMovableContentNodeIndex(androidx.compose.runtime.internal.IntRef r12, androidx.compose.runtime.Anchor r13) {
            r11 = this;
            androidx.compose.runtime.changelist.Operations r0 = r11.operations
            androidx.compose.runtime.changelist.Operation$DetermineMovableContentNodeIndex r1 = androidx.compose.runtime.changelist.Operation.DetermineMovableContentNodeIndex.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$DetermineMovableContentNodeIndex r3 = androidx.compose.runtime.changelist.Operation.DetermineMovableContentNodeIndex.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$DetermineMovableContentNodeIndex r12 = androidx.compose.runtime.changelist.Operation.DetermineMovableContentNodeIndex.INSTANCE
            r12 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            r13 = r12
            goto L40
        L3f:
            r13 = r3
        L40:
            if (r13 != 0) goto Le9
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r4 = r3
            r5 = r4
        L4d:
            java.lang.String r6 = ", "
            if (r4 >= r2) goto L6f
            int r7 = r12 << r4
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto L6c
            if (r5 <= 0) goto L5f
            r13.append(r6)
        L5f:
            int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            java.lang.String r6 = r1.mo3345intParamNamew8GmfQM(r6)
            r13.append(r6)
            int r5 = r5 + 1
        L6c:
            int r4 = r4 + 1
            goto L4d
        L6f:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r1.getObjects()
            r8 = r3
        L82:
            if (r3 >= r7) goto La2
            int r9 = r12 << r3
            int r10 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r9 = r9 & r10
            if (r9 == 0) goto L9f
            if (r5 <= 0) goto L92
            r4.append(r6)
        L92:
            int r9 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r9 = r1.mo3346objectParamName31yXWZQ(r9)
            r4.append(r9)
            int r8 = r8 + 1
        L9f:
            int r3 = r3 + 1
            goto L82
        La2:
            java.lang.String r12 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " int arguments ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r13 = r0.append(r13)
            java.lang.String r0 = ") and "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r8)
            java.lang.String r0 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ")."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r12)
        Le9:
            return
    }

    public final void pushDowns(java.lang.Object[] r13) {
            r12 = this;
            int r0 = r13.length
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L7
            r0 = r2
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 != 0) goto Le8
            androidx.compose.runtime.changelist.Operations r0 = r12.operations
            androidx.compose.runtime.changelist.Operation$Downs r3 = androidx.compose.runtime.changelist.Operation.Downs.INSTANCE
            androidx.compose.runtime.changelist.Operation r3 = (androidx.compose.runtime.changelist.Operation) r3
            r0.pushOp(r3)
            androidx.compose.runtime.changelist.Operations r4 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$Downs r5 = androidx.compose.runtime.changelist.Operation.Downs.INSTANCE
            int r5 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r1)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r4, r5, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r4 = r3.getInts()
            int r4 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r4)
            if (r13 != r4) goto L3e
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r4 = r3.getObjects()
            int r4 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r4)
            if (r13 != r4) goto L3e
            r13 = r2
            goto L3f
        L3e:
            r13 = r1
        L3f:
            if (r13 != 0) goto Le8
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r4 = r3.getInts()
            r5 = r1
            r6 = r5
        L4c:
            java.lang.String r7 = ", "
            if (r5 >= r4) goto L6e
            int r8 = r2 << r5
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto L6b
            if (r6 <= 0) goto L5e
            r13.append(r7)
        L5e:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
            java.lang.String r7 = r3.mo3345intParamNamew8GmfQM(r7)
            r13.append(r7)
            int r6 = r6 + 1
        L6b:
            int r5 = r5 + 1
            goto L4c
        L6e:
            java.lang.String r13 = r13.toString()
            java.lang.String r4 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r8 = r3.getObjects()
            r9 = r1
        L81:
            if (r1 >= r8) goto La1
            int r10 = r2 << r1
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r10 = r10 & r11
            if (r10 == 0) goto L9e
            if (r6 <= 0) goto L91
            r5.append(r7)
        L91:
            int r10 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r1)
            java.lang.String r10 = r3.mo3346objectParamName31yXWZQ(r10)
            r5.append(r10)
            int r9 = r9 + 1
        L9e:
            int r1 = r1 + 1
            goto L81
        La1:
            java.lang.String r0 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " int arguments ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r1 = ") and "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r9)
            java.lang.String r1 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        Le8:
            return
    }

    public final void pushEndCompositionScope(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.Composition, kotlin.Unit> r12, androidx.compose.runtime.Composition r13) {
            r11 = this;
            androidx.compose.runtime.changelist.Operations r0 = r11.operations
            androidx.compose.runtime.changelist.Operation$EndCompositionScope r1 = androidx.compose.runtime.changelist.Operation.EndCompositionScope.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$EndCompositionScope r3 = androidx.compose.runtime.changelist.Operation.EndCompositionScope.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$EndCompositionScope r12 = androidx.compose.runtime.changelist.Operation.EndCompositionScope.INSTANCE
            r12 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            r13 = r12
            goto L40
        L3f:
            r13 = r3
        L40:
            if (r13 != 0) goto Le9
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r4 = r3
            r5 = r4
        L4d:
            java.lang.String r6 = ", "
            if (r4 >= r2) goto L6f
            int r7 = r12 << r4
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto L6c
            if (r5 <= 0) goto L5f
            r13.append(r6)
        L5f:
            int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            java.lang.String r6 = r1.mo3345intParamNamew8GmfQM(r6)
            r13.append(r6)
            int r5 = r5 + 1
        L6c:
            int r4 = r4 + 1
            goto L4d
        L6f:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r1.getObjects()
            r8 = r3
        L82:
            if (r3 >= r7) goto La2
            int r9 = r12 << r3
            int r10 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r9 = r9 & r10
            if (r9 == 0) goto L9f
            if (r5 <= 0) goto L92
            r4.append(r6)
        L92:
            int r9 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r9 = r1.mo3346objectParamName31yXWZQ(r9)
            r4.append(r9)
            int r8 = r8 + 1
        L9f:
            int r3 = r3 + 1
            goto L82
        La2:
            java.lang.String r12 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " int arguments ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r13 = r0.append(r13)
            java.lang.String r0 = ") and "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r8)
            java.lang.String r0 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ")."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r12)
        Le9:
            return
    }

    public final void pushEndCurrentGroup() {
            r2 = this;
            androidx.compose.runtime.changelist.Operations r0 = r2.operations
            androidx.compose.runtime.changelist.Operation$EndCurrentGroup r1 = androidx.compose.runtime.changelist.Operation.EndCurrentGroup.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.push(r1)
            return
    }

    public final void pushEndMovableContentPlacement() {
            r2 = this;
            androidx.compose.runtime.changelist.Operations r0 = r2.operations
            androidx.compose.runtime.changelist.Operation$EndMovableContentPlacement r1 = androidx.compose.runtime.changelist.Operation.EndMovableContentPlacement.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.push(r1)
            return
    }

    public final void pushEnsureGroupStarted(androidx.compose.runtime.Anchor r13) {
            r12 = this;
            androidx.compose.runtime.changelist.Operations r0 = r12.operations
            androidx.compose.runtime.changelist.Operation$EnsureGroupStarted r1 = androidx.compose.runtime.changelist.Operation.EnsureGroupStarted.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$EnsureGroupStarted r3 = androidx.compose.runtime.changelist.Operation.EnsureGroupStarted.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            r4 = 1
            if (r13 != r2) goto L36
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L36
            r13 = r4
            goto L37
        L36:
            r13 = r3
        L37:
            if (r13 != 0) goto Le0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r5 = r3
            r6 = r5
        L44:
            java.lang.String r7 = ", "
            if (r5 >= r2) goto L66
            int r8 = r4 << r5
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto L63
            if (r6 <= 0) goto L56
            r13.append(r7)
        L56:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
            java.lang.String r7 = r1.mo3345intParamNamew8GmfQM(r7)
            r13.append(r7)
            int r6 = r6 + 1
        L63:
            int r5 = r5 + 1
            goto L44
        L66:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r8 = r1.getObjects()
            r9 = r3
        L79:
            if (r3 >= r8) goto L99
            int r10 = r4 << r3
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r10 = r10 & r11
            if (r10 == 0) goto L96
            if (r6 <= 0) goto L89
            r5.append(r7)
        L89:
            int r10 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r10 = r1.mo3346objectParamName31yXWZQ(r10)
            r5.append(r10)
            int r9 = r9 + 1
        L96:
            int r3 = r3 + 1
            goto L79
        L99:
            java.lang.String r0 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while pushing "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " int arguments ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r1 = ") and "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r9)
            java.lang.String r1 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        Le0:
            return
    }

    public final void pushEnsureRootStarted() {
            r2 = this;
            androidx.compose.runtime.changelist.Operations r0 = r2.operations
            androidx.compose.runtime.changelist.Operation$EnsureRootGroupStarted r1 = androidx.compose.runtime.changelist.Operation.EnsureRootGroupStarted.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.push(r1)
            return
    }

    public final void pushExecuteOperationsIn(androidx.compose.runtime.changelist.ChangeList r12, androidx.compose.runtime.internal.IntRef r13) {
            r11 = this;
            boolean r0 = r12.isNotEmpty()
            if (r0 == 0) goto Lef
            androidx.compose.runtime.changelist.Operations r0 = r11.operations
            androidx.compose.runtime.changelist.Operation$ApplyChangeList r1 = androidx.compose.runtime.changelist.Operation.ApplyChangeList.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$ApplyChangeList r3 = androidx.compose.runtime.changelist.Operation.ApplyChangeList.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$ApplyChangeList r12 = androidx.compose.runtime.changelist.Operation.ApplyChangeList.INSTANCE
            r12 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L45
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L45
            r13 = r12
            goto L46
        L45:
            r13 = r3
        L46:
            if (r13 != 0) goto Lef
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r4 = r3
            r5 = r4
        L53:
            java.lang.String r6 = ", "
            if (r4 >= r2) goto L75
            int r7 = r12 << r4
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto L72
            if (r5 <= 0) goto L65
            r13.append(r6)
        L65:
            int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            java.lang.String r6 = r1.mo3345intParamNamew8GmfQM(r6)
            r13.append(r6)
            int r5 = r5 + 1
        L72:
            int r4 = r4 + 1
            goto L53
        L75:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r1.getObjects()
            r8 = r3
        L88:
            if (r3 >= r7) goto La8
            int r9 = r12 << r3
            int r10 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r9 = r9 & r10
            if (r9 == 0) goto La5
            if (r5 <= 0) goto L98
            r4.append(r6)
        L98:
            int r9 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r9 = r1.mo3346objectParamName31yXWZQ(r9)
            r4.append(r9)
            int r8 = r8 + 1
        La5:
            int r3 = r3 + 1
            goto L88
        La8:
            java.lang.String r12 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " int arguments ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r13 = r0.append(r13)
            java.lang.String r0 = ") and "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r8)
            java.lang.String r0 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ")."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r12)
        Lef:
            return
    }

    public final void pushInsertSlots(androidx.compose.runtime.Anchor r12, androidx.compose.runtime.SlotTable r13) {
            r11 = this;
            androidx.compose.runtime.changelist.Operations r0 = r11.operations
            androidx.compose.runtime.changelist.Operation$InsertSlots r1 = androidx.compose.runtime.changelist.Operation.InsertSlots.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$InsertSlots r3 = androidx.compose.runtime.changelist.Operation.InsertSlots.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$InsertSlots r12 = androidx.compose.runtime.changelist.Operation.InsertSlots.INSTANCE
            r12 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            r13 = r12
            goto L40
        L3f:
            r13 = r3
        L40:
            if (r13 != 0) goto Le9
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r4 = r3
            r5 = r4
        L4d:
            java.lang.String r6 = ", "
            if (r4 >= r2) goto L6f
            int r7 = r12 << r4
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto L6c
            if (r5 <= 0) goto L5f
            r13.append(r6)
        L5f:
            int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            java.lang.String r6 = r1.mo3345intParamNamew8GmfQM(r6)
            r13.append(r6)
            int r5 = r5 + 1
        L6c:
            int r4 = r4 + 1
            goto L4d
        L6f:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r1.getObjects()
            r8 = r3
        L82:
            if (r3 >= r7) goto La2
            int r9 = r12 << r3
            int r10 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r9 = r9 & r10
            if (r9 == 0) goto L9f
            if (r5 <= 0) goto L92
            r4.append(r6)
        L92:
            int r9 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r9 = r1.mo3346objectParamName31yXWZQ(r9)
            r4.append(r9)
            int r8 = r8 + 1
        L9f:
            int r3 = r3 + 1
            goto L82
        La2:
            java.lang.String r12 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " int arguments ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r13 = r0.append(r13)
            java.lang.String r0 = ") and "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r8)
            java.lang.String r0 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ")."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r12)
        Le9:
            return
    }

    public final void pushInsertSlots(androidx.compose.runtime.Anchor r11, androidx.compose.runtime.SlotTable r12, androidx.compose.runtime.changelist.FixupList r13) {
            r10 = this;
            androidx.compose.runtime.changelist.Operations r0 = r10.operations
            androidx.compose.runtime.changelist.Operation$InsertSlotsWithFixups r1 = androidx.compose.runtime.changelist.Operation.InsertSlotsWithFixups.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$InsertSlotsWithFixups r3 = androidx.compose.runtime.changelist.Operation.InsertSlotsWithFixups.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r11)
            androidx.compose.runtime.changelist.Operation$InsertSlotsWithFixups r11 = androidx.compose.runtime.changelist.Operation.InsertSlotsWithFixups.INSTANCE
            r11 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r11)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$InsertSlotsWithFixups r12 = androidx.compose.runtime.changelist.Operation.InsertSlotsWithFixups.INSTANCE
            r12 = 2
            int r12 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r12, r13)
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r13 = r1.getInts()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            if (r12 != r13) goto L49
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r13 = r1.getObjects()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            if (r12 != r13) goto L49
            r12 = r11
            goto L4a
        L49:
            r12 = r3
        L4a:
            if (r12 != 0) goto Lf3
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            int r13 = r1.getInts()
            r2 = r3
            r4 = r2
        L57:
            java.lang.String r5 = ", "
            if (r2 >= r13) goto L79
            int r6 = r11 << r2
            int r7 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r6 = r6 & r7
            if (r6 == 0) goto L76
            if (r4 <= 0) goto L69
            r12.append(r5)
        L69:
            int r5 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r2)
            java.lang.String r5 = r1.mo3345intParamNamew8GmfQM(r5)
            r12.append(r5)
            int r4 = r4 + 1
        L76:
            int r2 = r2 + 1
            goto L57
        L79:
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r13)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r6 = r1.getObjects()
            r7 = r3
        L8c:
            if (r3 >= r6) goto Lac
            int r8 = r11 << r3
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto La9
            if (r4 <= 0) goto L9c
            r2.append(r5)
        L9c:
            int r8 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r8 = r1.mo3346objectParamName31yXWZQ(r8)
            r2.append(r8)
            int r7 = r7 + 1
        La9:
            int r3 = r3 + 1
            goto L8c
        Lac:
            java.lang.String r11 = r2.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Error while pushing "
            r13.<init>(r0)
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.String r0 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r4)
            java.lang.String r0 = " int arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ") and "
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r12 = r12.append(r7)
            java.lang.String r13 = " object arguments ("
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r11 = r12.append(r11)
            java.lang.String r12 = ")."
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r11 = r11.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r11)
        Lf3:
            return
    }

    public final void pushMoveCurrentGroup(int r13) {
            r12 = this;
            androidx.compose.runtime.changelist.Operations r0 = r12.operations
            androidx.compose.runtime.changelist.Operation$MoveCurrentGroup r1 = androidx.compose.runtime.changelist.Operation.MoveCurrentGroup.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$MoveCurrentGroup r3 = androidx.compose.runtime.changelist.Operation.MoveCurrentGroup.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            r4 = 1
            if (r13 != r2) goto L36
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L36
            r13 = r4
            goto L37
        L36:
            r13 = r3
        L37:
            if (r13 != 0) goto Le0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r5 = r3
            r6 = r5
        L44:
            java.lang.String r7 = ", "
            if (r5 >= r2) goto L66
            int r8 = r4 << r5
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto L63
            if (r6 <= 0) goto L56
            r13.append(r7)
        L56:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
            java.lang.String r7 = r1.mo3345intParamNamew8GmfQM(r7)
            r13.append(r7)
            int r6 = r6 + 1
        L63:
            int r5 = r5 + 1
            goto L44
        L66:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r8 = r1.getObjects()
            r9 = r3
        L79:
            if (r3 >= r8) goto L99
            int r10 = r4 << r3
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r10 = r10 & r11
            if (r10 == 0) goto L96
            if (r6 <= 0) goto L89
            r5.append(r7)
        L89:
            int r10 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r10 = r1.mo3346objectParamName31yXWZQ(r10)
            r5.append(r10)
            int r9 = r9 + 1
        L96:
            int r3 = r3 + 1
            goto L79
        L99:
            java.lang.String r0 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while pushing "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " int arguments ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r1 = ") and "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r9)
            java.lang.String r1 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        Le0:
            return
    }

    public final void pushMoveNode(int r11, int r12, int r13) {
            r10 = this;
            androidx.compose.runtime.changelist.Operations r0 = r10.operations
            androidx.compose.runtime.changelist.Operation$MoveNode r1 = androidx.compose.runtime.changelist.Operation.MoveNode.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$MoveNode r3 = androidx.compose.runtime.changelist.Operation.MoveNode.INSTANCE
            r3 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r4, r11)
            androidx.compose.runtime.changelist.Operation$MoveNode r11 = androidx.compose.runtime.changelist.Operation.MoveNode.INSTANCE
            r11 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r11)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$MoveNode r12 = androidx.compose.runtime.changelist.Operation.MoveNode.INSTANCE
            r12 = 2
            int r12 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r12, r13)
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r13 = r1.getInts()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            if (r12 != r13) goto L49
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r13 = r1.getObjects()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            if (r12 != r13) goto L49
            r12 = r3
            goto L4a
        L49:
            r12 = r11
        L4a:
            if (r12 != 0) goto Lf3
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            int r13 = r1.getInts()
            r2 = r11
            r4 = r2
        L57:
            java.lang.String r5 = ", "
            if (r2 >= r13) goto L79
            int r6 = r3 << r2
            int r7 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r6 = r6 & r7
            if (r6 == 0) goto L76
            if (r4 <= 0) goto L69
            r12.append(r5)
        L69:
            int r5 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r2)
            java.lang.String r5 = r1.mo3345intParamNamew8GmfQM(r5)
            r12.append(r5)
            int r4 = r4 + 1
        L76:
            int r2 = r2 + 1
            goto L57
        L79:
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r13)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r6 = r1.getObjects()
            r7 = r11
        L8c:
            if (r11 >= r6) goto Lac
            int r8 = r3 << r11
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto La9
            if (r4 <= 0) goto L9c
            r2.append(r5)
        L9c:
            int r8 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r11)
            java.lang.String r8 = r1.mo3346objectParamName31yXWZQ(r8)
            r2.append(r8)
            int r7 = r7 + 1
        La9:
            int r11 = r11 + 1
            goto L8c
        Lac:
            java.lang.String r11 = r2.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Error while pushing "
            r13.<init>(r0)
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.String r0 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r4)
            java.lang.String r0 = " int arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ") and "
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r12 = r12.append(r7)
            java.lang.String r13 = " object arguments ("
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r11 = r12.append(r11)
            java.lang.String r12 = ")."
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r11 = r11.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r11)
        Lf3:
            return
    }

    public final void pushReleaseMovableGroupAtCurrent(androidx.compose.runtime.ControlledComposition r11, androidx.compose.runtime.CompositionContext r12, androidx.compose.runtime.MovableContentStateReference r13) {
            r10 = this;
            androidx.compose.runtime.changelist.Operations r0 = r10.operations
            androidx.compose.runtime.changelist.Operation$ReleaseMovableGroupAtCurrent r1 = androidx.compose.runtime.changelist.Operation.ReleaseMovableGroupAtCurrent.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$ReleaseMovableGroupAtCurrent r3 = androidx.compose.runtime.changelist.Operation.ReleaseMovableGroupAtCurrent.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r11)
            androidx.compose.runtime.changelist.Operation$ReleaseMovableGroupAtCurrent r11 = androidx.compose.runtime.changelist.Operation.ReleaseMovableGroupAtCurrent.INSTANCE
            r11 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r11)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$ReleaseMovableGroupAtCurrent r12 = androidx.compose.runtime.changelist.Operation.ReleaseMovableGroupAtCurrent.INSTANCE
            r12 = 2
            int r12 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r12, r13)
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r13 = r1.getInts()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            if (r12 != r13) goto L49
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r13 = r1.getObjects()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            if (r12 != r13) goto L49
            r12 = r11
            goto L4a
        L49:
            r12 = r3
        L4a:
            if (r12 != 0) goto Lf3
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            int r13 = r1.getInts()
            r2 = r3
            r4 = r2
        L57:
            java.lang.String r5 = ", "
            if (r2 >= r13) goto L79
            int r6 = r11 << r2
            int r7 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r6 = r6 & r7
            if (r6 == 0) goto L76
            if (r4 <= 0) goto L69
            r12.append(r5)
        L69:
            int r5 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r2)
            java.lang.String r5 = r1.mo3345intParamNamew8GmfQM(r5)
            r12.append(r5)
            int r4 = r4 + 1
        L76:
            int r2 = r2 + 1
            goto L57
        L79:
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r13)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r6 = r1.getObjects()
            r7 = r3
        L8c:
            if (r3 >= r6) goto Lac
            int r8 = r11 << r3
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto La9
            if (r4 <= 0) goto L9c
            r2.append(r5)
        L9c:
            int r8 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r8 = r1.mo3346objectParamName31yXWZQ(r8)
            r2.append(r8)
            int r7 = r7 + 1
        La9:
            int r3 = r3 + 1
            goto L8c
        Lac:
            java.lang.String r11 = r2.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Error while pushing "
            r13.<init>(r0)
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.String r0 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r4)
            java.lang.String r0 = " int arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ") and "
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r12 = r12.append(r7)
            java.lang.String r13 = " object arguments ("
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r11 = r12.append(r11)
            java.lang.String r12 = ")."
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r11 = r11.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r11)
        Lf3:
            return
    }

    public final void pushRemember(androidx.compose.runtime.RememberObserver r13) {
            r12 = this;
            androidx.compose.runtime.changelist.Operations r0 = r12.operations
            androidx.compose.runtime.changelist.Operation$Remember r1 = androidx.compose.runtime.changelist.Operation.Remember.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$Remember r3 = androidx.compose.runtime.changelist.Operation.Remember.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            r4 = 1
            if (r13 != r2) goto L36
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L36
            r13 = r4
            goto L37
        L36:
            r13 = r3
        L37:
            if (r13 != 0) goto Le0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r5 = r3
            r6 = r5
        L44:
            java.lang.String r7 = ", "
            if (r5 >= r2) goto L66
            int r8 = r4 << r5
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto L63
            if (r6 <= 0) goto L56
            r13.append(r7)
        L56:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
            java.lang.String r7 = r1.mo3345intParamNamew8GmfQM(r7)
            r13.append(r7)
            int r6 = r6 + 1
        L63:
            int r5 = r5 + 1
            goto L44
        L66:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r8 = r1.getObjects()
            r9 = r3
        L79:
            if (r3 >= r8) goto L99
            int r10 = r4 << r3
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r10 = r10 & r11
            if (r10 == 0) goto L96
            if (r6 <= 0) goto L89
            r5.append(r7)
        L89:
            int r10 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r10 = r1.mo3346objectParamName31yXWZQ(r10)
            r5.append(r10)
            int r9 = r9 + 1
        L96:
            int r3 = r3 + 1
            goto L79
        L99:
            java.lang.String r0 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while pushing "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " int arguments ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r1 = ") and "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r9)
            java.lang.String r1 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        Le0:
            return
    }

    public final void pushRemoveCurrentGroup() {
            r2 = this;
            androidx.compose.runtime.changelist.Operations r0 = r2.operations
            androidx.compose.runtime.changelist.Operation$RemoveCurrentGroup r1 = androidx.compose.runtime.changelist.Operation.RemoveCurrentGroup.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.push(r1)
            return
    }

    public final void pushRemoveNode(int r12, int r13) {
            r11 = this;
            androidx.compose.runtime.changelist.Operations r0 = r11.operations
            androidx.compose.runtime.changelist.Operation$RemoveNode r1 = androidx.compose.runtime.changelist.Operation.RemoveNode.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$RemoveNode r3 = androidx.compose.runtime.changelist.Operation.RemoveNode.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$RemoveNode r12 = androidx.compose.runtime.changelist.Operation.RemoveNode.INSTANCE
            r12 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r12)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L3f
            r13 = r12
            goto L40
        L3f:
            r13 = r3
        L40:
            if (r13 != 0) goto Le9
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r4 = r3
            r5 = r4
        L4d:
            java.lang.String r6 = ", "
            if (r4 >= r2) goto L6f
            int r7 = r12 << r4
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto L6c
            if (r5 <= 0) goto L5f
            r13.append(r6)
        L5f:
            int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            java.lang.String r6 = r1.mo3345intParamNamew8GmfQM(r6)
            r13.append(r6)
            int r5 = r5 + 1
        L6c:
            int r4 = r4 + 1
            goto L4d
        L6f:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r1.getObjects()
            r8 = r3
        L82:
            if (r3 >= r7) goto La2
            int r9 = r12 << r3
            int r10 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r9 = r9 & r10
            if (r9 == 0) goto L9f
            if (r5 <= 0) goto L92
            r4.append(r6)
        L92:
            int r9 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r9 = r1.mo3346objectParamName31yXWZQ(r9)
            r4.append(r9)
            int r8 = r8 + 1
        L9f:
            int r3 = r3 + 1
            goto L82
        La2:
            java.lang.String r12 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " int arguments ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r13 = r0.append(r13)
            java.lang.String r0 = ") and "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r8)
            java.lang.String r0 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ")."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r12)
        Le9:
            return
    }

    public final void pushResetSlots() {
            r2 = this;
            androidx.compose.runtime.changelist.Operations r0 = r2.operations
            androidx.compose.runtime.changelist.Operation$ResetSlots r1 = androidx.compose.runtime.changelist.Operation.ResetSlots.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.push(r1)
            return
    }

    public final void pushSideEffect(kotlin.jvm.functions.Function0<kotlin.Unit> r13) {
            r12 = this;
            androidx.compose.runtime.changelist.Operations r0 = r12.operations
            androidx.compose.runtime.changelist.Operation$SideEffect r1 = androidx.compose.runtime.changelist.Operation.SideEffect.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$SideEffect r3 = androidx.compose.runtime.changelist.Operation.SideEffect.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            r4 = 1
            if (r13 != r2) goto L36
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L36
            r13 = r4
            goto L37
        L36:
            r13 = r3
        L37:
            if (r13 != 0) goto Le0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r5 = r3
            r6 = r5
        L44:
            java.lang.String r7 = ", "
            if (r5 >= r2) goto L66
            int r8 = r4 << r5
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto L63
            if (r6 <= 0) goto L56
            r13.append(r7)
        L56:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
            java.lang.String r7 = r1.mo3345intParamNamew8GmfQM(r7)
            r13.append(r7)
            int r6 = r6 + 1
        L63:
            int r5 = r5 + 1
            goto L44
        L66:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r8 = r1.getObjects()
            r9 = r3
        L79:
            if (r3 >= r8) goto L99
            int r10 = r4 << r3
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r10 = r10 & r11
            if (r10 == 0) goto L96
            if (r6 <= 0) goto L89
            r5.append(r7)
        L89:
            int r10 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r10 = r1.mo3346objectParamName31yXWZQ(r10)
            r5.append(r10)
            int r9 = r9 + 1
        L96:
            int r3 = r3 + 1
            goto L79
        L99:
            java.lang.String r0 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while pushing "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " int arguments ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r1 = ") and "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r9)
            java.lang.String r1 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        Le0:
            return
    }

    public final void pushSkipToEndOfCurrentGroup() {
            r2 = this;
            androidx.compose.runtime.changelist.Operations r0 = r2.operations
            androidx.compose.runtime.changelist.Operation$SkipToEndOfCurrentGroup r1 = androidx.compose.runtime.changelist.Operation.SkipToEndOfCurrentGroup.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.push(r1)
            return
    }

    public final void pushTrimValues(int r13) {
            r12 = this;
            androidx.compose.runtime.changelist.Operations r0 = r12.operations
            androidx.compose.runtime.changelist.Operation$TrimParentValues r1 = androidx.compose.runtime.changelist.Operation.TrimParentValues.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$TrimParentValues r3 = androidx.compose.runtime.changelist.Operation.TrimParentValues.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            r4 = 1
            if (r13 != r2) goto L36
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L36
            r13 = r4
            goto L37
        L36:
            r13 = r3
        L37:
            if (r13 != 0) goto Le0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r5 = r3
            r6 = r5
        L44:
            java.lang.String r7 = ", "
            if (r5 >= r2) goto L66
            int r8 = r4 << r5
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto L63
            if (r6 <= 0) goto L56
            r13.append(r7)
        L56:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
            java.lang.String r7 = r1.mo3345intParamNamew8GmfQM(r7)
            r13.append(r7)
            int r6 = r6 + 1
        L63:
            int r5 = r5 + 1
            goto L44
        L66:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r8 = r1.getObjects()
            r9 = r3
        L79:
            if (r3 >= r8) goto L99
            int r10 = r4 << r3
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r10 = r10 & r11
            if (r10 == 0) goto L96
            if (r6 <= 0) goto L89
            r5.append(r7)
        L89:
            int r10 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r10 = r1.mo3346objectParamName31yXWZQ(r10)
            r5.append(r10)
            int r9 = r9 + 1
        L96:
            int r3 = r3 + 1
            goto L79
        L99:
            java.lang.String r0 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while pushing "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " int arguments ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r1 = ") and "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r9)
            java.lang.String r1 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        Le0:
            return
    }

    public final void pushUpdateAnchoredValue(java.lang.Object r11, androidx.compose.runtime.Anchor r12, int r13) {
            r10 = this;
            androidx.compose.runtime.changelist.Operations r0 = r10.operations
            androidx.compose.runtime.changelist.Operation$UpdateAnchoredValue r1 = androidx.compose.runtime.changelist.Operation.UpdateAnchoredValue.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$UpdateAnchoredValue r3 = androidx.compose.runtime.changelist.Operation.UpdateAnchoredValue.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r11)
            androidx.compose.runtime.changelist.Operation$UpdateAnchoredValue r11 = androidx.compose.runtime.changelist.Operation.UpdateAnchoredValue.INSTANCE
            r11 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r11)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$UpdateAnchoredValue r12 = androidx.compose.runtime.changelist.Operation.UpdateAnchoredValue.INSTANCE
            int r12 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r12, r13)
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r13 = r1.getInts()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            if (r12 != r13) goto L48
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r13 = r1.getObjects()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            if (r12 != r13) goto L48
            r12 = r11
            goto L49
        L48:
            r12 = r3
        L49:
            if (r12 != 0) goto Lf2
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            int r13 = r1.getInts()
            r2 = r3
            r4 = r2
        L56:
            java.lang.String r5 = ", "
            if (r2 >= r13) goto L78
            int r6 = r11 << r2
            int r7 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r6 = r6 & r7
            if (r6 == 0) goto L75
            if (r4 <= 0) goto L68
            r12.append(r5)
        L68:
            int r5 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r2)
            java.lang.String r5 = r1.mo3345intParamNamew8GmfQM(r5)
            r12.append(r5)
            int r4 = r4 + 1
        L75:
            int r2 = r2 + 1
            goto L56
        L78:
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r13)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r6 = r1.getObjects()
            r7 = r3
        L8b:
            if (r3 >= r6) goto Lab
            int r8 = r11 << r3
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto La8
            if (r4 <= 0) goto L9b
            r2.append(r5)
        L9b:
            int r8 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r8 = r1.mo3346objectParamName31yXWZQ(r8)
            r2.append(r8)
            int r7 = r7 + 1
        La8:
            int r3 = r3 + 1
            goto L8b
        Lab:
            java.lang.String r11 = r2.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Error while pushing "
            r13.<init>(r0)
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.String r0 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r4)
            java.lang.String r0 = " int arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ") and "
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r12 = r12.append(r7)
            java.lang.String r13 = " object arguments ("
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r11 = r12.append(r11)
            java.lang.String r12 = ")."
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r11 = r11.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r11)
        Lf2:
            return
    }

    public final void pushUpdateAuxData(java.lang.Object r13) {
            r12 = this;
            androidx.compose.runtime.changelist.Operations r0 = r12.operations
            androidx.compose.runtime.changelist.Operation$UpdateAuxData r1 = androidx.compose.runtime.changelist.Operation.UpdateAuxData.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$UpdateAuxData r3 = androidx.compose.runtime.changelist.Operation.UpdateAuxData.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            r4 = 1
            if (r13 != r2) goto L36
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L36
            r13 = r4
            goto L37
        L36:
            r13 = r3
        L37:
            if (r13 != 0) goto Le0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r5 = r3
            r6 = r5
        L44:
            java.lang.String r7 = ", "
            if (r5 >= r2) goto L66
            int r8 = r4 << r5
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto L63
            if (r6 <= 0) goto L56
            r13.append(r7)
        L56:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
            java.lang.String r7 = r1.mo3345intParamNamew8GmfQM(r7)
            r13.append(r7)
            int r6 = r6 + 1
        L63:
            int r5 = r5 + 1
            goto L44
        L66:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r8 = r1.getObjects()
            r9 = r3
        L79:
            if (r3 >= r8) goto L99
            int r10 = r4 << r3
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r10 = r10 & r11
            if (r10 == 0) goto L96
            if (r6 <= 0) goto L89
            r5.append(r7)
        L89:
            int r10 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r10 = r1.mo3346objectParamName31yXWZQ(r10)
            r5.append(r10)
            int r9 = r9 + 1
        L96:
            int r3 = r3 + 1
            goto L79
        L99:
            java.lang.String r0 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while pushing "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " int arguments ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r1 = ") and "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r9)
            java.lang.String r1 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        Le0:
            return
    }

    public final <T, V> void pushUpdateNode(V r12, kotlin.jvm.functions.Function2<? super T, ? super V, kotlin.Unit> r13) {
            r11 = this;
            androidx.compose.runtime.changelist.Operations r0 = r11.operations
            androidx.compose.runtime.changelist.Operation$UpdateNode r1 = androidx.compose.runtime.changelist.Operation.UpdateNode.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$UpdateNode r3 = androidx.compose.runtime.changelist.Operation.UpdateNode.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$UpdateNode r12 = androidx.compose.runtime.changelist.Operation.UpdateNode.INSTANCE
            r12 = 1
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r12)
            java.lang.String r5 = "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r5)
            r5 = 2
            java.lang.Object r13 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r13, r5)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L4b
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L4b
            r13 = r12
            goto L4c
        L4b:
            r13 = r3
        L4c:
            if (r13 != 0) goto Lf5
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r4 = r3
            r5 = r4
        L59:
            java.lang.String r6 = ", "
            if (r4 >= r2) goto L7b
            int r7 = r12 << r4
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto L78
            if (r5 <= 0) goto L6b
            r13.append(r6)
        L6b:
            int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            java.lang.String r6 = r1.mo3345intParamNamew8GmfQM(r6)
            r13.append(r6)
            int r5 = r5 + 1
        L78:
            int r4 = r4 + 1
            goto L59
        L7b:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r1.getObjects()
            r8 = r3
        L8e:
            if (r3 >= r7) goto Lae
            int r9 = r12 << r3
            int r10 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r9 = r9 & r10
            if (r9 == 0) goto Lab
            if (r5 <= 0) goto L9e
            r4.append(r6)
        L9e:
            int r9 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r9 = r1.mo3346objectParamName31yXWZQ(r9)
            r4.append(r9)
            int r8 = r8 + 1
        Lab:
            int r3 = r3 + 1
            goto L8e
        Lae:
            java.lang.String r12 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " int arguments ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r13 = r0.append(r13)
            java.lang.String r0 = ") and "
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r13 = r13.append(r8)
            java.lang.String r0 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ")."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r12)
        Lf5:
            return
    }

    public final void pushUpdateValue(java.lang.Object r12, int r13) {
            r11 = this;
            androidx.compose.runtime.changelist.Operations r0 = r11.operations
            androidx.compose.runtime.changelist.Operation$UpdateValue r1 = androidx.compose.runtime.changelist.Operation.UpdateValue.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$UpdateValue r3 = androidx.compose.runtime.changelist.Operation.UpdateValue.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r2, r4, r12)
            androidx.compose.runtime.changelist.Operation$UpdateValue r12 = androidx.compose.runtime.changelist.Operation.UpdateValue.INSTANCE
            int r12 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r12, r13)
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r13 = r1.getInts()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            r2 = 1
            if (r12 != r13) goto L3f
            int r12 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r13 = r1.getObjects()
            int r13 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r13)
            if (r12 != r13) goto L3f
            r12 = r2
            goto L40
        L3f:
            r12 = r3
        L40:
            if (r12 != 0) goto Le9
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            int r13 = r1.getInts()
            r4 = r3
            r5 = r4
        L4d:
            java.lang.String r6 = ", "
            if (r4 >= r13) goto L6f
            int r7 = r2 << r4
            int r8 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r7 = r7 & r8
            if (r7 == 0) goto L6c
            if (r5 <= 0) goto L5f
            r12.append(r6)
        L5f:
            int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            java.lang.String r6 = r1.mo3345intParamNamew8GmfQM(r6)
            r12.append(r6)
            int r5 = r5 + 1
        L6c:
            int r4 = r4 + 1
            goto L4d
        L6f:
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r13)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r1.getObjects()
            r8 = r3
        L82:
            if (r3 >= r7) goto La2
            int r9 = r2 << r3
            int r10 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r9 = r9 & r10
            if (r9 == 0) goto L9f
            if (r5 <= 0) goto L92
            r4.append(r6)
        L92:
            int r9 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r9 = r1.mo3346objectParamName31yXWZQ(r9)
            r4.append(r9)
            int r8 = r8 + 1
        L9f:
            int r3 = r3 + 1
            goto L82
        La2:
            java.lang.String r0 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r13.<init>(r2)
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.String r1 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r5)
            java.lang.String r1 = " int arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r12 = r13.append(r12)
            java.lang.String r13 = ") and "
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r12 = r12.append(r8)
            java.lang.String r13 = " object arguments ("
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r12 = r12.append(r0)
            java.lang.String r13 = ")."
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r12)
        Le9:
            return
    }

    public final void pushUps(int r13) {
            r12 = this;
            androidx.compose.runtime.changelist.Operations r0 = r12.operations
            androidx.compose.runtime.changelist.Operation$Ups r1 = androidx.compose.runtime.changelist.Operation.Ups.INSTANCE
            androidx.compose.runtime.changelist.Operation r1 = (androidx.compose.runtime.changelist.Operation) r1
            r0.pushOp(r1)
            androidx.compose.runtime.changelist.Operations r2 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r0)
            androidx.compose.runtime.changelist.Operation$Ups r3 = androidx.compose.runtime.changelist.Operation.Ups.INSTANCE
            r3 = 0
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r2, r4, r13)
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            int r2 = r1.getInts()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            r4 = 1
            if (r13 != r2) goto L36
            int r13 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            int r2 = r1.getObjects()
            int r2 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r0, r2)
            if (r13 != r2) goto L36
            r13 = r4
            goto L37
        L36:
            r13 = r3
        L37:
            if (r13 != 0) goto Le0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            int r2 = r1.getInts()
            r5 = r3
            r6 = r5
        L44:
            java.lang.String r7 = ", "
            if (r5 >= r2) goto L66
            int r8 = r4 << r5
            int r9 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r0)
            r8 = r8 & r9
            if (r8 == 0) goto L63
            if (r6 <= 0) goto L56
            r13.append(r7)
        L56:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
            java.lang.String r7 = r1.mo3345intParamNamew8GmfQM(r7)
            r13.append(r7)
            int r6 = r6 + 1
        L63:
            int r5 = r5 + 1
            goto L44
        L66:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r8 = r1.getObjects()
            r9 = r3
        L79:
            if (r3 >= r8) goto L99
            int r10 = r4 << r3
            int r11 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r0)
            r10 = r10 & r11
            if (r10 == 0) goto L96
            if (r6 <= 0) goto L89
            r5.append(r7)
        L89:
            int r10 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
            java.lang.String r10 = r1.mo3346objectParamName31yXWZQ(r10)
            r5.append(r10)
            int r9 = r9 + 1
        L96:
            int r3 = r3 + 1
            goto L79
        L99:
            java.lang.String r0 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while pushing "
            r2.<init>(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = " int arguments ("
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r13 = r1.append(r13)
            java.lang.String r1 = ") and "
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r9)
            java.lang.String r1 = " object arguments ("
            java.lang.StringBuilder r13 = r13.append(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ")."
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        Le0:
            return
    }

    public final void pushUseNode(java.lang.Object r2) {
            r1 = this;
            boolean r2 = r2 instanceof androidx.compose.runtime.ComposeNodeLifecycleCallback
            if (r2 == 0) goto Ld
            androidx.compose.runtime.changelist.Operations r2 = r1.operations
            androidx.compose.runtime.changelist.Operation$UseCurrentNode r0 = androidx.compose.runtime.changelist.Operation.UseCurrentNode.INSTANCE
            androidx.compose.runtime.changelist.Operation r0 = (androidx.compose.runtime.changelist.Operation) r0
            r2.push(r0)
        Ld:
            return
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public java.lang.String toDebugString(java.lang.String r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "ChangeList instance containing "
            r0.append(r1)
            int r1 = r2.getSize()
            r0.append(r1)
            java.lang.String r1 = " operations"
            r0.append(r1)
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L2d
            java.lang.String r1 = ":\n"
            r0.append(r1)
            androidx.compose.runtime.changelist.Operations r1 = r2.operations
            java.lang.String r3 = r1.toDebugString(r3)
            r0.append(r3)
        L2d:
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            return r3
    }
}
