package androidx.compose.runtime.changelist;
/* compiled from: Operations.kt */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0004\b\u0000\u0018\u0000 J2\u00020\u0001:\u0003JKLB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J&\u0010\u001c\u001a\u00020\u00162\u001b\u0010\u001d\u001a\u0017\u0012\b\u0012\u00060\u001fR\u00020\u0000\u0012\u0004\u0012\u00020\u00160\u001e¢\u0006\u0002\b H\u0086\bJ\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010\"\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\"\u0010#\u001a\u00020\u00162\n\u0010$\u001a\u0006\u0012\u0002\b\u00030%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)J&\u0010*\u001a\u00020\u00162\u001b\u0010+\u001a\u0017\u0012\b\u0012\u00060\u001fR\u00020\u0000\u0012\u0004\u0012\u00020\u00160\u001e¢\u0006\u0002\b H\u0086\bJ\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020-J\b\u0010/\u001a\u00020\rH\u0002J\u0006\u00100\u001a\u00020\u0016J\u000e\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0000J\u000e\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\rJ7\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\r2\u0017\u00105\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00160\u001e¢\u0006\u0002\b H\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001J\u0010\u00107\u001a\u00020\u00162\u0006\u00104\u001a\u00020\rH\u0007J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u000209H\u0016J\b\u0010;\u001a\u000209H\u0017J\u001a\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020>H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u001e\u0010A\u001a\u00020\u00062\n\u0010=\u001a\u0006\u0012\u0002\b\u00030BH\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010@J\u0018\u0010D\u001a\u000209*\u00060\u001fR\u00020\u00002\u0006\u0010:\u001a\u000209H\u0002J\u0016\u0010E\u001a\u000209*\u0004\u0018\u00010\t2\u0006\u0010:\u001a\u000209H\u0002J\f\u0010F\u001a\u000209*\u000209H\u0002J \u0010G\u001a\u000209\"\u0004\b\u0000\u0010H*\b\u0012\u0004\u0012\u0002HH0I2\u0006\u0010:\u001a\u000209H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006M"}, d2 = {"Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "()V", "intArgs", "", "intArgsSize", "", "objectArgs", "", "", "[Ljava/lang/Object;", "objectArgsSize", "opCodes", "Landroidx/compose/runtime/changelist/Operation;", "[Landroidx/compose/runtime/changelist/Operation;", "opCodesSize", "pushedIntMask", "pushedObjectMask", "size", "getSize", "()I", "clear", "", "createExpectedArgMask", "paramCount", "determineNewSize", "currentSize", "requiredSize", "drain", "sink", "Lkotlin/Function1;", "Landroidx/compose/runtime/changelist/Operations$OpIterator;", "Lkotlin/ExtensionFunctionType;", "ensureIntArgsSizeAtLeast", "ensureObjectArgsSizeAtLeast", "executeAndFlushAllPendingOperations", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "forEach", "action", "isEmpty", "", "isNotEmpty", "peekOperation", "pop", "popInto", "other", "push", "operation", "args", "Landroidx/compose/runtime/changelist/Operations$WriteScope;", "pushOp", "toDebugString", "", "linePrefix", "toString", "topIntIndexOf", "parameter", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "topIntIndexOf-w8GmfQM", "(I)I", "topObjectIndexOf", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "topObjectIndexOf-31yXWZQ", "currentOpToDebugString", "formatOpArgumentToString", "indent", "toCollectionString", "T", "", "Companion", "OpIterator", "WriteScope", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Operations extends androidx.compose.runtime.changelist.OperationsDebugStringFormattable {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.changelist.Operations.Companion Companion = null;
    public static final int InitialCapacity = 16;
    private static final int MaxResizeAmount = 1024;
    private int[] intArgs;
    private int intArgsSize;
    private java.lang.Object[] objectArgs;
    private int objectArgsSize;
    private androidx.compose.runtime.changelist.Operation[] opCodes;
    private int opCodesSize;
    private int pushedIntMask;
    private int pushedObjectMask;

    /* compiled from: Operations.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/changelist/Operations$Companion;", "", "()V", "InitialCapacity", "", "MaxResizeAmount", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

    /* compiled from: Operations.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/changelist/Operations$OpIterator;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "(Landroidx/compose/runtime/changelist/Operations;)V", "intIdx", "", "objIdx", "opIdx", "operation", "Landroidx/compose/runtime/changelist/Operation;", "getOperation", "()Landroidx/compose/runtime/changelist/Operation;", "getInt", "parameter", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getInt-w8GmfQM", "(I)I", "getObject", "T", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "getObject-31yXWZQ", "(I)Ljava/lang/Object;", "next", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public final class OpIterator implements androidx.compose.runtime.changelist.OperationArgContainer {
        private int intIdx;
        private int objIdx;
        private int opIdx;
        final /* synthetic */ androidx.compose.runtime.changelist.Operations this$0;

        public OpIterator(androidx.compose.runtime.changelist.Operations r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // androidx.compose.runtime.changelist.OperationArgContainer
        /* renamed from: getInt-w8GmfQM */
        public int mo3409getIntw8GmfQM(int r3) {
                r2 = this;
                androidx.compose.runtime.changelist.Operations r0 = r2.this$0
                int[] r0 = androidx.compose.runtime.changelist.Operations.access$getIntArgs$p(r0)
                int r1 = r2.intIdx
                int r1 = r1 + r3
                r3 = r0[r1]
                return r3
        }

        @Override // androidx.compose.runtime.changelist.OperationArgContainer
        /* renamed from: getObject-31yXWZQ */
        public <T> T mo3410getObject31yXWZQ(int r3) {
                r2 = this;
                androidx.compose.runtime.changelist.Operations r0 = r2.this$0
                java.lang.Object[] r0 = androidx.compose.runtime.changelist.Operations.access$getObjectArgs$p(r0)
                int r1 = r2.objIdx
                int r1 = r1 + r3
                r3 = r0[r1]
                return r3
        }

        public final androidx.compose.runtime.changelist.Operation getOperation() {
                r2 = this;
                androidx.compose.runtime.changelist.Operations r0 = r2.this$0
                androidx.compose.runtime.changelist.Operation[] r0 = androidx.compose.runtime.changelist.Operations.access$getOpCodes$p(r0)
                int r1 = r2.opIdx
                r0 = r0[r1]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                return r0
        }

        public final boolean next() {
                r4 = this;
                int r0 = r4.opIdx
                androidx.compose.runtime.changelist.Operations r1 = r4.this$0
                int r1 = androidx.compose.runtime.changelist.Operations.access$getOpCodesSize$p(r1)
                r2 = 0
                if (r0 < r1) goto Lc
                return r2
            Lc:
                androidx.compose.runtime.changelist.Operation r0 = r4.getOperation()
                int r1 = r4.intIdx
                int r3 = r0.getInts()
                int r1 = r1 + r3
                r4.intIdx = r1
                int r1 = r4.objIdx
                int r0 = r0.getObjects()
                int r1 = r1 + r0
                r4.objIdx = r1
                int r0 = r4.opIdx
                r1 = 1
                int r0 = r0 + r1
                r4.opIdx = r0
                androidx.compose.runtime.changelist.Operations r3 = r4.this$0
                int r3 = androidx.compose.runtime.changelist.Operations.access$getOpCodesSize$p(r3)
                if (r0 >= r3) goto L31
                r2 = r1
            L31:
                return r2
        }
    }

    /* compiled from: Operations.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u001a\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u001b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001c2\u0006\u0010\u0017\u001a\u0002H\u001bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"Landroidx/compose/runtime/changelist/Operations$WriteScope;", "", "stack", "Landroidx/compose/runtime/changelist/Operations;", "constructor-impl", "(Landroidx/compose/runtime/changelist/Operations;)Landroidx/compose/runtime/changelist/Operations;", "operation", "Landroidx/compose/runtime/changelist/Operation;", "getOperation-impl", "(Landroidx/compose/runtime/changelist/Operations;)Landroidx/compose/runtime/changelist/Operation;", "equals", "", "other", "equals-impl", "(Landroidx/compose/runtime/changelist/Operations;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroidx/compose/runtime/changelist/Operations;)I", "setInt", "", "parameter", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "value", "setInt-A6tL2VI", "(Landroidx/compose/runtime/changelist/Operations;II)V", "setObject", "T", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "setObject-DKhxnng", "(Landroidx/compose/runtime/changelist/Operations;ILjava/lang/Object;)V", "toString", "", "toString-impl", "(Landroidx/compose/runtime/changelist/Operations;)Ljava/lang/String;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class WriteScope {
        private final androidx.compose.runtime.changelist.Operations stack;

        private /* synthetic */ WriteScope(androidx.compose.runtime.changelist.Operations r1) {
                r0 = this;
                r0.<init>()
                r0.stack = r1
                return
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.runtime.changelist.Operations.WriteScope m3415boximpl(androidx.compose.runtime.changelist.Operations r1) {
                androidx.compose.runtime.changelist.Operations$WriteScope r0 = new androidx.compose.runtime.changelist.Operations$WriteScope
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static androidx.compose.runtime.changelist.Operations m3416constructorimpl(androidx.compose.runtime.changelist.Operations r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m3417equalsimpl(androidx.compose.runtime.changelist.Operations r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.runtime.changelist.Operations.WriteScope
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.runtime.changelist.Operations$WriteScope r3 = (androidx.compose.runtime.changelist.Operations.WriteScope) r3
                androidx.compose.runtime.changelist.Operations r3 = r3.m3424unboximpl()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 != 0) goto L13
                return r1
            L13:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m3418equalsimpl0(androidx.compose.runtime.changelist.Operations r0, androidx.compose.runtime.changelist.Operations r1) {
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                return r0
        }

        /* renamed from: getOperation-impl  reason: not valid java name */
        public static final androidx.compose.runtime.changelist.Operation m3419getOperationimpl(androidx.compose.runtime.changelist.Operations r0) {
                androidx.compose.runtime.changelist.Operation r0 = androidx.compose.runtime.changelist.Operations.access$peekOperation(r0)
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m3420hashCodeimpl(androidx.compose.runtime.changelist.Operations r0) {
                int r0 = r0.hashCode()
                return r0
        }

        /* renamed from: setInt-A6tL2VI  reason: not valid java name */
        public static final void m3421setIntA6tL2VI(androidx.compose.runtime.changelist.Operations r3, int r4, int r5) {
                r0 = 1
                int r1 = r0 << r4
                int r2 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r3)
                r2 = r2 & r1
                if (r2 != 0) goto Lb
                goto Lc
            Lb:
                r0 = 0
            Lc:
                if (r0 != 0) goto L28
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "Already pushed argument "
                r0.<init>(r2)
                androidx.compose.runtime.changelist.Operation r2 = m3419getOperationimpl(r3)
                java.lang.String r2 = r2.mo3345intParamNamew8GmfQM(r4)
                java.lang.StringBuilder r0 = r0.append(r2)
                java.lang.String r0 = r0.toString()
                androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
            L28:
                int r0 = androidx.compose.runtime.changelist.Operations.access$getPushedIntMask$p(r3)
                r0 = r0 | r1
                androidx.compose.runtime.changelist.Operations.access$setPushedIntMask$p(r3, r0)
                int[] r0 = androidx.compose.runtime.changelist.Operations.access$getIntArgs$p(r3)
                int r3 = androidx.compose.runtime.changelist.Operations.m3411access$topIntIndexOfw8GmfQM(r3, r4)
                r0[r3] = r5
                return
        }

        /* renamed from: setObject-DKhxnng  reason: not valid java name */
        public static final <T> void m3422setObjectDKhxnng(androidx.compose.runtime.changelist.Operations r3, int r4, T r5) {
                r0 = 1
                int r1 = r0 << r4
                int r2 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r3)
                r2 = r2 & r1
                if (r2 != 0) goto Lb
                goto Lc
            Lb:
                r0 = 0
            Lc:
                if (r0 != 0) goto L28
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "Already pushed argument "
                r0.<init>(r2)
                androidx.compose.runtime.changelist.Operation r2 = m3419getOperationimpl(r3)
                java.lang.String r2 = r2.mo3346objectParamName31yXWZQ(r4)
                java.lang.StringBuilder r0 = r0.append(r2)
                java.lang.String r0 = r0.toString()
                androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
            L28:
                int r0 = androidx.compose.runtime.changelist.Operations.access$getPushedObjectMask$p(r3)
                r0 = r0 | r1
                androidx.compose.runtime.changelist.Operations.access$setPushedObjectMask$p(r3, r0)
                java.lang.Object[] r0 = androidx.compose.runtime.changelist.Operations.access$getObjectArgs$p(r3)
                int r3 = androidx.compose.runtime.changelist.Operations.m3412access$topObjectIndexOf31yXWZQ(r3, r4)
                r0[r3] = r5
                return
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m3423toStringimpl(androidx.compose.runtime.changelist.Operations r2) {
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "WriteScope(stack="
                r0.<init>(r1)
                java.lang.StringBuilder r2 = r0.append(r2)
                r0 = 41
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r2 = r2.toString()
                return r2
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                androidx.compose.runtime.changelist.Operations r0 = r1.stack
                boolean r2 = m3417equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                androidx.compose.runtime.changelist.Operations r0 = r1.stack
                int r0 = m3420hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                androidx.compose.runtime.changelist.Operations r0 = r1.stack
                java.lang.String r0 = m3423toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ androidx.compose.runtime.changelist.Operations m3424unboximpl() {
                r1 = this;
                androidx.compose.runtime.changelist.Operations r0 = r1.stack
                return r0
        }
    }

    static {
            androidx.compose.runtime.changelist.Operations$Companion r0 = new androidx.compose.runtime.changelist.Operations$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.changelist.Operations.Companion = r0
            r0 = 8
            androidx.compose.runtime.changelist.Operations.$stable = r0
            return
    }

    public Operations() {
            r2 = this;
            r2.<init>()
            r0 = 16
            androidx.compose.runtime.changelist.Operation[] r1 = new androidx.compose.runtime.changelist.Operation[r0]
            r2.opCodes = r1
            int[] r1 = new int[r0]
            r2.intArgs = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.objectArgs = r0
            return
    }

    public static final /* synthetic */ int access$createExpectedArgMask(androidx.compose.runtime.changelist.Operations r0, int r1) {
            int r0 = r0.createExpectedArgMask(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$formatOpArgumentToString(androidx.compose.runtime.changelist.Operations r0, java.lang.Object r1, java.lang.String r2) {
            java.lang.String r0 = r0.formatOpArgumentToString(r1, r2)
            return r0
    }

    public static final /* synthetic */ int[] access$getIntArgs$p(androidx.compose.runtime.changelist.Operations r0) {
            int[] r0 = r0.intArgs
            return r0
    }

    public static final /* synthetic */ java.lang.Object[] access$getObjectArgs$p(androidx.compose.runtime.changelist.Operations r0) {
            java.lang.Object[] r0 = r0.objectArgs
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.changelist.Operation[] access$getOpCodes$p(androidx.compose.runtime.changelist.Operations r0) {
            androidx.compose.runtime.changelist.Operation[] r0 = r0.opCodes
            return r0
    }

    public static final /* synthetic */ int access$getOpCodesSize$p(androidx.compose.runtime.changelist.Operations r0) {
            int r0 = r0.opCodesSize
            return r0
    }

    public static final /* synthetic */ int access$getPushedIntMask$p(androidx.compose.runtime.changelist.Operations r0) {
            int r0 = r0.pushedIntMask
            return r0
    }

    public static final /* synthetic */ int access$getPushedObjectMask$p(androidx.compose.runtime.changelist.Operations r0) {
            int r0 = r0.pushedObjectMask
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.changelist.Operation access$peekOperation(androidx.compose.runtime.changelist.Operations r0) {
            androidx.compose.runtime.changelist.Operation r0 = r0.peekOperation()
            return r0
    }

    public static final /* synthetic */ void access$setPushedIntMask$p(androidx.compose.runtime.changelist.Operations r0, int r1) {
            r0.pushedIntMask = r1
            return
    }

    public static final /* synthetic */ void access$setPushedObjectMask$p(androidx.compose.runtime.changelist.Operations r0, int r1) {
            r0.pushedObjectMask = r1
            return
    }

    /* renamed from: access$topIntIndexOf-w8GmfQM  reason: not valid java name */
    public static final /* synthetic */ int m3411access$topIntIndexOfw8GmfQM(androidx.compose.runtime.changelist.Operations r0, int r1) {
            int r0 = r0.m3413topIntIndexOfw8GmfQM(r1)
            return r0
    }

    /* renamed from: access$topObjectIndexOf-31yXWZQ  reason: not valid java name */
    public static final /* synthetic */ int m3412access$topObjectIndexOf31yXWZQ(androidx.compose.runtime.changelist.Operations r0, int r1) {
            int r0 = r0.m3414topObjectIndexOf31yXWZQ(r1)
            return r0
    }

    private final int createExpectedArgMask(int r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto L9
        L4:
            int r2 = 32 - r2
            r0 = -1
            int r2 = r0 >>> r2
        L9:
            return r2
    }

    private final java.lang.String currentOpToDebugString(androidx.compose.runtime.changelist.Operations.OpIterator r17, java.lang.String r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            androidx.compose.runtime.changelist.Operation r3 = r17.getOperation()
            int r4 = r3.getInts()
            if (r4 != 0) goto L1c
            int r4 = r3.getObjects()
            if (r4 != 0) goto L1c
            java.lang.String r1 = r3.getName()
            goto Lb6
        L1c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r3.getName()
            r4.append(r5)
            r5 = 40
            r4.append(r5)
            java.lang.String r5 = r0.indent(r2)
            int r6 = r3.getInts()
            r7 = 1
            r9 = 0
        L37:
            java.lang.String r10 = " = "
            java.lang.String r11 = ", "
            java.lang.String r12 = "append('\\n')"
            r13 = 10
            if (r9 >= r6) goto L6a
            int r14 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r9)
            java.lang.String r15 = r3.mo3345intParamNamew8GmfQM(r14)
            if (r7 != 0) goto L4f
            r4.append(r11)
            goto L50
        L4f:
            r7 = 0
        L50:
            java.lang.StringBuilder r11 = r4.append(r13)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)
            r4.append(r5)
            r4.append(r15)
            r4.append(r10)
            int r10 = r1.mo3409getIntw8GmfQM(r14)
            r4.append(r10)
            int r9 = r9 + 1
            goto L37
        L6a:
            int r6 = r3.getObjects()
            r9 = 0
        L6f:
            if (r9 >= r6) goto L9e
            int r14 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r9)
            java.lang.String r15 = r3.mo3346objectParamName31yXWZQ(r14)
            if (r7 != 0) goto L7f
            r4.append(r11)
            goto L80
        L7f:
            r7 = 0
        L80:
            java.lang.StringBuilder r8 = r4.append(r13)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r12)
            r4.append(r5)
            r4.append(r15)
            r4.append(r10)
            java.lang.Object r8 = r1.mo3410getObject31yXWZQ(r14)
            java.lang.String r8 = r0.formatOpArgumentToString(r8, r5)
            r4.append(r8)
            int r9 = r9 + 1
            goto L6f
        L9e:
            java.lang.StringBuilder r1 = r4.append(r13)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)
            r4.append(r2)
            java.lang.String r1 = ")"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
        Lb6:
            return r1
    }

    private final int determineNewSize(int r2, int r3) {
            r1 = this;
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
            int r2 = r2 + r0
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r3)
            return r2
    }

    private final void ensureIntArgsSizeAtLeast(int r3) {
            r2 = this;
            int[] r0 = r2.intArgs
            int r1 = r0.length
            if (r3 <= r1) goto L14
            int r3 = r2.determineNewSize(r1, r3)
            int[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r2.intArgs = r3
        L14:
            return
    }

    private final void ensureObjectArgsSizeAtLeast(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.objectArgs
            int r1 = r0.length
            if (r3 <= r1) goto L14
            int r3 = r2.determineNewSize(r1, r3)
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r2.objectArgs = r3
        L14:
            return
    }

    private final java.lang.String formatOpArgumentToString(java.lang.Object r2, java.lang.String r3) {
            r1 = this;
            if (r2 != 0) goto L5
            java.lang.String r2 = "null"
            goto L6a
        L5:
            boolean r0 = r2 instanceof java.lang.Object[]
            if (r0 == 0) goto L14
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Iterable r2 = kotlin.collections.ArraysKt.asIterable(r2)
            java.lang.String r2 = r1.toCollectionString(r2, r3)
            goto L6a
        L14:
            boolean r0 = r2 instanceof int[]
            if (r0 == 0) goto L23
            int[] r2 = (int[]) r2
            java.lang.Iterable r2 = kotlin.collections.ArraysKt.asIterable(r2)
            java.lang.String r2 = r1.toCollectionString(r2, r3)
            goto L6a
        L23:
            boolean r0 = r2 instanceof long[]
            if (r0 == 0) goto L32
            long[] r2 = (long[]) r2
            java.lang.Iterable r2 = kotlin.collections.ArraysKt.asIterable(r2)
            java.lang.String r2 = r1.toCollectionString(r2, r3)
            goto L6a
        L32:
            boolean r0 = r2 instanceof float[]
            if (r0 == 0) goto L41
            float[] r2 = (float[]) r2
            java.lang.Iterable r2 = kotlin.collections.ArraysKt.asIterable(r2)
            java.lang.String r2 = r1.toCollectionString(r2, r3)
            goto L6a
        L41:
            boolean r0 = r2 instanceof double[]
            if (r0 == 0) goto L50
            double[] r2 = (double[]) r2
            java.lang.Iterable r2 = kotlin.collections.ArraysKt.asIterable(r2)
            java.lang.String r2 = r1.toCollectionString(r2, r3)
            goto L6a
        L50:
            boolean r0 = r2 instanceof java.lang.Iterable
            if (r0 == 0) goto L5b
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.String r2 = r1.toCollectionString(r2, r3)
            goto L6a
        L5b:
            boolean r0 = r2 instanceof androidx.compose.runtime.changelist.OperationsDebugStringFormattable
            if (r0 == 0) goto L66
            androidx.compose.runtime.changelist.OperationsDebugStringFormattable r2 = (androidx.compose.runtime.changelist.OperationsDebugStringFormattable) r2
            java.lang.String r2 = r2.toDebugString(r3)
            goto L6a
        L66:
            java.lang.String r2 = r2.toString()
        L6a:
            return r2
    }

    private final java.lang.String indent(java.lang.String r2) {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r0 = "    "
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    private final androidx.compose.runtime.changelist.Operation peekOperation() {
            r2 = this;
            androidx.compose.runtime.changelist.Operation[] r0 = r2.opCodes
            int r1 = r2.opCodesSize
            int r1 = r1 + (-1)
            r0 = r0[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
    }

    private final <T> java.lang.String toCollectionString(java.lang.Iterable<? extends T> r11, java.lang.String r12) {
            r10 = this;
            java.lang.String r0 = ", "
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.String r0 = "["
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r0 = "]"
            r4 = r0
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            androidx.compose.runtime.changelist.Operations$toCollectionString$1 r0 = new androidx.compose.runtime.changelist.Operations$toCollectionString$1
            r0.<init>(r10, r12)
            r7 = r0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = 24
            r9 = 0
            r5 = 0
            r6 = 0
            r1 = r11
            java.lang.String r11 = kotlin.collections.CollectionsKt.joinToString$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r11
    }

    /* renamed from: topIntIndexOf-w8GmfQM  reason: not valid java name */
    private final int m3413topIntIndexOfw8GmfQM(int r3) {
            r2 = this;
            int r0 = r2.intArgsSize
            androidx.compose.runtime.changelist.Operation r1 = r2.peekOperation()
            int r1 = r1.getInts()
            int r0 = r0 - r1
            int r0 = r0 + r3
            return r0
    }

    /* renamed from: topObjectIndexOf-31yXWZQ  reason: not valid java name */
    private final int m3414topObjectIndexOf31yXWZQ(int r3) {
            r2 = this;
            int r0 = r2.objectArgsSize
            androidx.compose.runtime.changelist.Operation r1 = r2.peekOperation()
            int r1 = r1.getObjects()
            int r0 = r0 - r1
            int r0 = r0 + r3
            return r0
    }

    public final void clear() {
            r4 = this;
            r0 = 0
            r4.opCodesSize = r0
            r4.intArgsSize = r0
            java.lang.Object[] r1 = r4.objectArgs
            r2 = 0
            int r3 = r4.objectArgsSize
            kotlin.collections.ArraysKt.fill(r1, r2, r0, r3)
            r4.objectArgsSize = r0
            return
    }

    public final void drain(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.changelist.Operations.OpIterator, kotlin.Unit> r3) {
            r2 = this;
            boolean r0 = r2.isNotEmpty()
            if (r0 == 0) goto L14
            androidx.compose.runtime.changelist.Operations$OpIterator r0 = new androidx.compose.runtime.changelist.Operations$OpIterator
            r0.<init>(r2)
        Lb:
            r3.invoke(r0)
            boolean r1 = r0.next()
            if (r1 != 0) goto Lb
        L14:
            r2.clear()
            return
    }

    public final void executeAndFlushAllPendingOperations(androidx.compose.runtime.Applier<?> r4, androidx.compose.runtime.SlotWriter r5, androidx.compose.runtime.RememberManager r6) {
            r3 = this;
            boolean r0 = r3.isNotEmpty()
            if (r0 == 0) goto L1b
            androidx.compose.runtime.changelist.Operations$OpIterator r0 = new androidx.compose.runtime.changelist.Operations$OpIterator
            r0.<init>(r3)
        Lb:
            androidx.compose.runtime.changelist.Operation r1 = r0.getOperation()
            r2 = r0
            androidx.compose.runtime.changelist.OperationArgContainer r2 = (androidx.compose.runtime.changelist.OperationArgContainer) r2
            r1.execute(r2, r4, r5, r6)
            boolean r1 = r0.next()
            if (r1 != 0) goto Lb
        L1b:
            r3.clear()
            return
    }

    public final void forEach(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.changelist.Operations.OpIterator, kotlin.Unit> r3) {
            r2 = this;
            boolean r0 = r2.isNotEmpty()
            if (r0 == 0) goto L14
            androidx.compose.runtime.changelist.Operations$OpIterator r0 = new androidx.compose.runtime.changelist.Operations$OpIterator
            r0.<init>(r2)
        Lb:
            r3.invoke(r0)
            boolean r1 = r0.next()
            if (r1 != 0) goto Lb
        L14:
            return
    }

    public final int getSize() {
            r1 = this;
            int r0 = r1.opCodesSize
            return r0
    }

    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.getSize()
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean isNotEmpty() {
            r1 = this;
            int r0 = r1.getSize()
            if (r0 == 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final void pop() {
            r7 = this;
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L44
            androidx.compose.runtime.changelist.Operation[] r0 = r7.opCodes
            int r1 = r7.opCodesSize
            int r1 = r1 + (-1)
            r7.opCodesSize = r1
            r0 = r0[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.runtime.changelist.Operation[] r1 = r7.opCodes
            int r2 = r7.opCodesSize
            r3 = 0
            r1[r2] = r3
            int r1 = r0.getObjects()
            r2 = 0
            r4 = r2
        L20:
            if (r4 >= r1) goto L2f
            java.lang.Object[] r5 = r7.objectArgs
            int r6 = r7.objectArgsSize
            int r6 = r6 + (-1)
            r7.objectArgsSize = r6
            r5[r6] = r3
            int r4 = r4 + 1
            goto L20
        L2f:
            int r0 = r0.getInts()
            r1 = r2
        L34:
            if (r1 >= r0) goto L43
            int[] r3 = r7.intArgs
            int r4 = r7.intArgsSize
            int r4 = r4 + (-1)
            r7.intArgsSize = r4
            r3[r4] = r2
            int r1 = r1 + 1
            goto L34
        L43:
            return
        L44:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "Cannot pop(), because the stack is empty."
            r0.<init>(r1)
            throw r0
    }

    public final void popInto(androidx.compose.runtime.changelist.Operations r11) {
            r10 = this;
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto L69
            androidx.compose.runtime.changelist.Operation[] r0 = r10.opCodes
            int r1 = r10.opCodesSize
            int r1 = r1 + (-1)
            r10.opCodesSize = r1
            r0 = r0[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.runtime.changelist.Operation[] r1 = r10.opCodes
            int r2 = r10.opCodesSize
            r3 = 0
            r1[r2] = r3
            r11.pushOp(r0)
            int r1 = r10.objectArgsSize
            int r2 = r11.objectArgsSize
            int r4 = r0.getObjects()
            r5 = 0
            r6 = r5
        L27:
            if (r6 >= r4) goto L3a
            int r2 = r2 + (-1)
            int r1 = r1 + (-1)
            java.lang.Object[] r7 = r11.objectArgs
            java.lang.Object[] r8 = r10.objectArgs
            r9 = r8[r1]
            r7[r2] = r9
            r8[r1] = r3
            int r6 = r6 + 1
            goto L27
        L3a:
            int r1 = r10.intArgsSize
            int r2 = r11.intArgsSize
            int r3 = r0.getInts()
            r4 = r5
        L43:
            if (r4 >= r3) goto L56
            int r2 = r2 + (-1)
            int r1 = r1 + (-1)
            int[] r6 = r11.intArgs
            int[] r7 = r10.intArgs
            r8 = r7[r1]
            r6[r2] = r8
            r7[r1] = r5
            int r4 = r4 + 1
            goto L43
        L56:
            int r11 = r10.objectArgsSize
            int r1 = r0.getObjects()
            int r11 = r11 - r1
            r10.objectArgsSize = r11
            int r11 = r10.intArgsSize
            int r0 = r0.getInts()
            int r11 = r11 - r0
            r10.intArgsSize = r11
            return
        L69:
            java.util.NoSuchElementException r11 = new java.util.NoSuchElementException
            java.lang.String r0 = "Cannot pop(), because the stack is empty."
            r11.<init>(r0)
            throw r11
    }

    public final void push(androidx.compose.runtime.changelist.Operation r3) {
            r2 = this;
            int r0 = r3.getInts()
            if (r0 != 0) goto Le
            int r0 = r3.getObjects()
            if (r0 != 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 != 0) goto L45
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot push "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = " without arguments because it expects "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.getInts()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " ints and "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.getObjects()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " objects."
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L45:
            r2.pushOp(r3)
            return
    }

    public final void push(androidx.compose.runtime.changelist.Operation r11, kotlin.jvm.functions.Function1<? super androidx.compose.runtime.changelist.Operations.WriteScope, kotlin.Unit> r12) {
            r10 = this;
            r10.pushOp(r11)
            androidx.compose.runtime.changelist.Operations r0 = androidx.compose.runtime.changelist.Operations.WriteScope.m3416constructorimpl(r10)
            androidx.compose.runtime.changelist.Operations$WriteScope r0 = androidx.compose.runtime.changelist.Operations.WriteScope.m3415boximpl(r0)
            r12.invoke(r0)
            int r12 = access$getPushedIntMask$p(r10)
            int r0 = r11.getInts()
            int r0 = access$createExpectedArgMask(r10, r0)
            r1 = 0
            r2 = 1
            if (r12 != r0) goto L2e
            int r12 = access$getPushedObjectMask$p(r10)
            int r0 = r11.getObjects()
            int r0 = access$createExpectedArgMask(r10, r0)
            if (r12 != r0) goto L2e
            r12 = r2
            goto L2f
        L2e:
            r12 = r1
        L2f:
            if (r12 != 0) goto Ld8
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            int r0 = r11.getInts()
            r3 = r1
            r4 = r3
        L3c:
            java.lang.String r5 = ", "
            if (r3 >= r0) goto L5e
            int r6 = r2 << r3
            int r7 = access$getPushedIntMask$p(r10)
            r6 = r6 & r7
            if (r6 == 0) goto L5b
            if (r4 <= 0) goto L4e
            r12.append(r5)
        L4e:
            int r5 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
            java.lang.String r5 = r11.mo3345intParamNamew8GmfQM(r5)
            r12.append(r5)
            int r4 = r4 + 1
        L5b:
            int r3 = r3 + 1
            goto L3c
        L5e:
            java.lang.String r12 = r12.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r6 = r11.getObjects()
            r7 = r1
        L71:
            if (r1 >= r6) goto L91
            int r8 = r2 << r1
            int r9 = access$getPushedObjectMask$p(r10)
            r8 = r8 & r9
            if (r8 == 0) goto L8e
            if (r4 <= 0) goto L81
            r3.append(r5)
        L81:
            int r8 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r1)
            java.lang.String r8 = r11.mo3346objectParamName31yXWZQ(r8)
            r3.append(r8)
            int r7 = r7 + 1
        L8e:
            int r1 = r1 + 1
            goto L71
        L91:
            java.lang.String r1 = r3.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            java.lang.StringBuilder r11 = r0.append(r11)
            java.lang.String r0 = ". Not all arguments were provided. Missing "
            java.lang.StringBuilder r11 = r11.append(r0)
            java.lang.StringBuilder r11 = r11.append(r4)
            java.lang.String r0 = " int arguments ("
            java.lang.StringBuilder r11 = r11.append(r0)
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r12 = ") and "
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r7)
            java.lang.String r12 = " object arguments ("
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r1)
            java.lang.String r12 = ")."
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r11 = r11.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r11)
        Ld8:
            return
    }

    public final void pushOp(androidx.compose.runtime.changelist.Operation r4) {
            r3 = this;
            r0 = 0
            r3.pushedIntMask = r0
            r3.pushedObjectMask = r0
            int r0 = r3.opCodesSize
            androidx.compose.runtime.changelist.Operation[] r1 = r3.opCodes
            int r1 = r1.length
            if (r0 != r1) goto L24
            r1 = 1024(0x400, float:1.435E-42)
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            androidx.compose.runtime.changelist.Operation[] r1 = r3.opCodes
            int r2 = r3.opCodesSize
            int r2 = r2 + r0
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            androidx.compose.runtime.changelist.Operation[] r0 = (androidx.compose.runtime.changelist.Operation[]) r0
            r3.opCodes = r0
        L24:
            int r0 = r3.intArgsSize
            int r1 = r4.getInts()
            int r0 = r0 + r1
            r3.ensureIntArgsSizeAtLeast(r0)
            int r0 = r3.objectArgsSize
            int r1 = r4.getObjects()
            int r0 = r0 + r1
            r3.ensureObjectArgsSizeAtLeast(r0)
            androidx.compose.runtime.changelist.Operation[] r0 = r3.opCodes
            int r1 = r3.opCodesSize
            int r2 = r1 + 1
            r3.opCodesSize = r2
            r0[r1] = r4
            int r0 = r3.intArgsSize
            int r1 = r4.getInts()
            int r0 = r0 + r1
            r3.intArgsSize = r0
            int r0 = r3.objectArgsSize
            int r4 = r4.getObjects()
            int r0 = r0 + r4
            r3.objectArgsSize = r0
            return
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public java.lang.String toDebugString(java.lang.String r6) {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            boolean r1 = r5.isNotEmpty()
            if (r1 == 0) goto L3f
            androidx.compose.runtime.changelist.Operations$OpIterator r1 = new androidx.compose.runtime.changelist.Operations$OpIterator
            r1.<init>(r5)
            r2 = 1
        L11:
            r0.append(r6)
            int r3 = r2 + 1
            r0.append(r2)
            java.lang.String r2 = ". "
            r0.append(r2)
            java.lang.String r2 = r5.currentOpToDebugString(r1, r6)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r4 = "append(value)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            r4 = 10
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r4 = "append('\\n')"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            boolean r2 = r1.next()
            if (r2 != 0) goto L3d
            goto L3f
        L3d:
            r2 = r3
            goto L11
        L3f:
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            return r6
    }

    @kotlin.Deprecated(message = "toString() will return the default implementation from Any. Did you mean to use toDebugString()?", replaceWith = @kotlin.ReplaceWith(expression = "toDebugString()", imports = {}))
    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = super.toString()
            return r0
    }
}
