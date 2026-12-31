package androidx.compose.runtime.changelist;
/* compiled from: FixupList.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ&\u0010\f\u001a\u00020\u000b2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u000bJ\"\u0010\u0014\u001a\u00020\u000b2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016J>\u0010!\u001a\u00020\u000b\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010#2\u0006\u0010$\u001a\u0002H\"2\u001d\u0010%\u001a\u0019\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u00020\u000b0&¢\u0006\u0002\b'¢\u0006\u0002\u0010(R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006)"}, d2 = {"Landroidx/compose/runtime/changelist/FixupList;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "()V", "operations", "Landroidx/compose/runtime/changelist/Operations;", "pendingOperations", "size", "", "getSize", "()I", "clear", "", "createAndInsertNode", "factory", "Lkotlin/Function0;", "", "insertIndex", "groupAnchor", "Landroidx/compose/runtime/Anchor;", "endNodeInsert", "executeAndFlushAllPendingFixups", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "isEmpty", "", "isNotEmpty", "toDebugString", "", "linePrefix", "updateNode", "V", "T", "value", "block", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FixupList extends androidx.compose.runtime.changelist.OperationsDebugStringFormattable {
    public static final int $stable = 8;
    private final androidx.compose.runtime.changelist.Operations operations;
    private final androidx.compose.runtime.changelist.Operations pendingOperations;

    static {
            return
    }

    public FixupList() {
            r1 = this;
            r1.<init>()
            androidx.compose.runtime.changelist.Operations r0 = new androidx.compose.runtime.changelist.Operations
            r0.<init>()
            r1.operations = r0
            androidx.compose.runtime.changelist.Operations r0 = new androidx.compose.runtime.changelist.Operations
            r0.<init>()
            r1.pendingOperations = r0
            return
    }

    public final void clear() {
            r1 = this;
            androidx.compose.runtime.changelist.Operations r0 = r1.pendingOperations
            r0.clear()
            androidx.compose.runtime.changelist.Operations r0 = r1.operations
            r0.clear()
            return
    }

    public final void createAndInsertNode(kotlin.jvm.functions.Function0<? extends java.lang.Object> r20, int r21, androidx.compose.runtime.Anchor r22) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            androidx.compose.runtime.changelist.Operations r3 = r0.operations
            androidx.compose.runtime.changelist.Operation$InsertNodeFixup r4 = androidx.compose.runtime.changelist.Operation.InsertNodeFixup.INSTANCE
            androidx.compose.runtime.changelist.Operation r4 = (androidx.compose.runtime.changelist.Operation) r4
            r3.pushOp(r4)
            androidx.compose.runtime.changelist.Operations r5 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r3)
            androidx.compose.runtime.changelist.Operation$InsertNodeFixup r6 = androidx.compose.runtime.changelist.Operation.InsertNodeFixup.INSTANCE
            r6 = 0
            int r7 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r6)
            r8 = r20
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r5, r7, r8)
            androidx.compose.runtime.changelist.Operation$InsertNodeFixup r7 = androidx.compose.runtime.changelist.Operation.InsertNodeFixup.INSTANCE
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r6)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r5, r7, r1)
            androidx.compose.runtime.changelist.Operation$InsertNodeFixup r7 = androidx.compose.runtime.changelist.Operation.InsertNodeFixup.INSTANCE
            r7 = 1
            int r8 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r7)
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r5, r8, r2)
            int r5 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r3)
            int r8 = r4.getInts()
            int r8 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r3, r8)
            if (r5 != r8) goto L50
            int r5 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r3)
            int r8 = r4.getObjects()
            int r8 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r3, r8)
            if (r5 != r8) goto L50
            r5 = r7
            goto L51
        L50:
            r5 = r6
        L51:
            java.lang.String r8 = ")."
            java.lang.String r9 = " object arguments ("
            java.lang.String r10 = ") and "
            java.lang.String r11 = " int arguments ("
            java.lang.String r12 = ". Not all arguments were provided. Missing "
            java.lang.String r13 = "Error while pushing "
            java.lang.String r14 = ", "
            java.lang.String r15 = "StringBuilder().apply(builderAction).toString()"
            if (r5 != 0) goto L107
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r6 = r4.getInts()
            r1 = 0
            r2 = 0
        L6e:
            if (r2 >= r6) goto L90
            int r17 = r7 << r2
            int r18 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r3)
            r17 = r17 & r18
            if (r17 == 0) goto L8c
            if (r1 <= 0) goto L7f
            r5.append(r14)
        L7f:
            int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r2)
            java.lang.String r7 = r4.mo3345intParamNamew8GmfQM(r7)
            r5.append(r7)
            int r1 = r1 + 1
        L8c:
            int r2 = r2 + 1
            r7 = 1
            goto L6e
        L90:
            java.lang.String r2 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r15)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r6 = r4.getObjects()
            r0 = 0
            r7 = 0
        La2:
            if (r7 >= r6) goto Lcc
            r17 = 1
            int r18 = r17 << r7
            int r17 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r3)
            r17 = r18 & r17
            if (r17 == 0) goto Lc5
            if (r1 <= 0) goto Lb5
            r5.append(r14)
        Lb5:
            r17 = r3
            int r3 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r7)
            java.lang.String r3 = r4.mo3346objectParamName31yXWZQ(r3)
            r5.append(r3)
            int r0 = r0 + 1
            goto Lc7
        Lc5:
            r17 = r3
        Lc7:
            int r7 = r7 + 1
            r3 = r17
            goto La2
        Lcc:
            java.lang.String r3 = r5.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r15)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r13)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.StringBuilder r4 = r4.append(r12)
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.StringBuilder r1 = r1.append(r11)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
        L107:
            r0 = r19
            androidx.compose.runtime.changelist.Operations r1 = r0.pendingOperations
            androidx.compose.runtime.changelist.Operation$PostInsertNodeFixup r2 = androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup.INSTANCE
            androidx.compose.runtime.changelist.Operation r2 = (androidx.compose.runtime.changelist.Operation) r2
            r1.pushOp(r2)
            androidx.compose.runtime.changelist.Operations r3 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r1)
            androidx.compose.runtime.changelist.Operation$PostInsertNodeFixup r4 = androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup.INSTANCE
            r4 = 0
            int r5 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
            r6 = r21
            androidx.compose.runtime.changelist.Operations.WriteScope.m3421setIntA6tL2VI(r3, r5, r6)
            androidx.compose.runtime.changelist.Operation$PostInsertNodeFixup r5 = androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup.INSTANCE
            int r5 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r4)
            r6 = r22
            androidx.compose.runtime.changelist.Operations.WriteScope.m3422setObjectDKhxnng(r3, r5, r6)
            int r3 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r1)
            int r5 = r2.getInts()
            int r5 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r1, r5)
            if (r3 != r5) goto L14b
            int r3 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r1)
            int r5 = r2.getObjects()
            int r5 = androidx.compose.runtime.changelist.Operations.access$createExpectedArgMask(r1, r5)
            if (r3 != r5) goto L14b
            r3 = 1
            goto L14c
        L14b:
            r3 = r4
        L14c:
            if (r3 != 0) goto L1f4
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r5 = r2.getInts()
            r6 = r4
            r7 = r6
        L159:
            if (r6 >= r5) goto L17d
            r16 = 1
            int r17 = r16 << r6
            int r16 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r1)
            r16 = r17 & r16
            if (r16 == 0) goto L179
            if (r7 <= 0) goto L16c
            r3.append(r14)
        L16c:
            int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r6)
            java.lang.String r4 = r2.mo3345intParamNamew8GmfQM(r4)
            r3.append(r4)
            int r7 = r7 + 1
        L179:
            int r6 = r6 + 1
            r4 = 0
            goto L159
        L17d:
            java.lang.String r3 = r3.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r15)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = r2.getObjects()
            r0 = 0
            r6 = 0
        L18f:
            if (r6 >= r5) goto L1b9
            r16 = 1
            int r17 = r16 << r6
            int r18 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r1)
            r17 = r17 & r18
            if (r17 == 0) goto L1b2
            if (r7 <= 0) goto L1a2
            r4.append(r14)
        L1a2:
            r17 = r1
            int r1 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r6)
            java.lang.String r1 = r2.mo3346objectParamName31yXWZQ(r1)
            r4.append(r1)
            int r0 = r0 + 1
            goto L1b4
        L1b2:
            r17 = r1
        L1b4:
            int r6 = r6 + 1
            r1 = r17
            goto L18f
        L1b9:
            java.lang.String r1 = r4.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r15)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r13)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.StringBuilder r2 = r2.append(r12)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.StringBuilder r2 = r2.append(r11)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r10)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
        L1f4:
            return
    }

    public final void endNodeInsert() {
            r2 = this;
            androidx.compose.runtime.changelist.Operations r0 = r2.pendingOperations
            boolean r0 = r0.isNotEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r0 = "Cannot end node insertion, there are no pending operations that can be realized."
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Ld:
            androidx.compose.runtime.changelist.Operations r0 = r2.pendingOperations
            androidx.compose.runtime.changelist.Operations r1 = r2.operations
            r0.popInto(r1)
            return
    }

    public final void executeAndFlushAllPendingFixups(androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
            r1 = this;
            androidx.compose.runtime.changelist.Operations r0 = r1.pendingOperations
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r0 = "FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Ld:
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

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public java.lang.String toDebugString(java.lang.String r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "FixupList instance containing "
            r1.<init>(r2)
            int r2 = r3.getSize()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = " operations"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L42
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = ":\n"
            r1.<init>(r2)
            androidx.compose.runtime.changelist.Operations r2 = r3.operations
            java.lang.String r4 = r2.toDebugString(r4)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
        L42:
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            return r4
    }

    public final <V, T> void updateNode(V r12, kotlin.jvm.functions.Function2<? super T, ? super V, kotlin.Unit> r13) {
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
}
