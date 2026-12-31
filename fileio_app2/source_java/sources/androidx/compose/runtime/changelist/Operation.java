package androidx.compose.runtime.changelist;
/* compiled from: Operation.kt */
@kotlin.Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:$\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABB\u001b\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u001a\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\t2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0011J\b\u0010\u0015\u001a\u00020\tH\u0016J(\u0010\u0016\u001a\u00020\u0017*\u00020\u00182\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007\u0082\u0001\"CDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcd\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006e"}, d2 = {"Landroidx/compose/runtime/changelist/Operation;", "", "ints", "", "objects", "(II)V", "getInts", "()I", "name", "", "getName", "()Ljava/lang/String;", "getObjects", "intParamName", "parameter", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "objectParamName", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "objectParamName-31yXWZQ", "toString", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "AdvanceSlotsBy", "AppendValue", "ApplyChangeList", "CopyNodesToNewAnchorLocation", "CopySlotTableToAnchorLocation", "DeactivateCurrentGroup", "DetermineMovableContentNodeIndex", "Downs", "EndCompositionScope", "EndCurrentGroup", "EndMovableContentPlacement", "EnsureGroupStarted", "EnsureRootGroupStarted", "InsertNodeFixup", "InsertSlots", "InsertSlotsWithFixups", "IntParameter", "MoveCurrentGroup", "MoveNode", "ObjectParameter", "PostInsertNodeFixup", "ReleaseMovableGroupAtCurrent", "Remember", "RemoveCurrentGroup", "RemoveNode", "ResetSlots", "SideEffect", "SkipToEndOfCurrentGroup", "TestOperation", "TrimParentValues", "UpdateAnchoredValue", "UpdateAuxData", "UpdateNode", "UpdateValue", "Ups", "UseCurrentNode", "Landroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy;", "Landroidx/compose/runtime/changelist/Operation$AppendValue;", "Landroidx/compose/runtime/changelist/Operation$ApplyChangeList;", "Landroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation;", "Landroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation;", "Landroidx/compose/runtime/changelist/Operation$DeactivateCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex;", "Landroidx/compose/runtime/changelist/Operation$Downs;", "Landroidx/compose/runtime/changelist/Operation$EndCompositionScope;", "Landroidx/compose/runtime/changelist/Operation$EndCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$EndMovableContentPlacement;", "Landroidx/compose/runtime/changelist/Operation$EnsureGroupStarted;", "Landroidx/compose/runtime/changelist/Operation$EnsureRootGroupStarted;", "Landroidx/compose/runtime/changelist/Operation$InsertNodeFixup;", "Landroidx/compose/runtime/changelist/Operation$InsertSlots;", "Landroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups;", "Landroidx/compose/runtime/changelist/Operation$MoveCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$MoveNode;", "Landroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup;", "Landroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent;", "Landroidx/compose/runtime/changelist/Operation$Remember;", "Landroidx/compose/runtime/changelist/Operation$RemoveCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$RemoveNode;", "Landroidx/compose/runtime/changelist/Operation$ResetSlots;", "Landroidx/compose/runtime/changelist/Operation$SideEffect;", "Landroidx/compose/runtime/changelist/Operation$SkipToEndOfCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$TestOperation;", "Landroidx/compose/runtime/changelist/Operation$TrimParentValues;", "Landroidx/compose/runtime/changelist/Operation$UpdateAnchoredValue;", "Landroidx/compose/runtime/changelist/Operation$UpdateAuxData;", "Landroidx/compose/runtime/changelist/Operation$UpdateNode;", "Landroidx/compose/runtime/changelist/Operation$UpdateValue;", "Landroidx/compose/runtime/changelist/Operation$Ups;", "Landroidx/compose/runtime/changelist/Operation$UseCurrentNode;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class Operation {
    public static final int $stable = 0;
    private final int ints;
    private final int objects;

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\r*\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0018\u0010\u0003\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Distance", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getDistance-jn0FJLE", "()I", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class AdvanceSlotsBy extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.AdvanceSlotsBy INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$AdvanceSlotsBy r0 = new androidx.compose.runtime.changelist.Operation$AdvanceSlotsBy
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.AdvanceSlotsBy.INSTANCE = r0
                return
        }

        private AdvanceSlotsBy() {
                r4 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3 = 0
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r2 = 0
                int r2 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r2)
                int r1 = r1.mo3409getIntw8GmfQM(r2)
                r3.advanceBy(r1)
                return
        }

        /* renamed from: getDistance-jn0FJLE  reason: not valid java name */
        public final int m3347getDistancejn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "distance"
                goto L12
            Le:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L12:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$AppendValue;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Anchor", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/Anchor;", "getAnchor-HpuvwBQ", "()I", "Value", "", "getValue-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class AppendValue extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.AppendValue INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$AppendValue r0 = new androidx.compose.runtime.changelist.Operation$AppendValue
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.AppendValue.INSTANCE = r0
                return
        }

        private AppendValue() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 2
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r2, androidx.compose.runtime.Applier<?> r3, androidx.compose.runtime.SlotWriter r4, androidx.compose.runtime.RememberManager r5) {
                r1 = this;
                r3 = 0
                int r3 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
                java.lang.Object r3 = r2.mo3410getObject31yXWZQ(r3)
                androidx.compose.runtime.Anchor r3 = (androidx.compose.runtime.Anchor) r3
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                java.lang.Object r2 = r2.mo3410getObject31yXWZQ(r0)
                boolean r0 = r2 instanceof androidx.compose.runtime.RememberObserverHolder
                if (r0 == 0) goto L22
                r0 = r2
                androidx.compose.runtime.RememberObserverHolder r0 = (androidx.compose.runtime.RememberObserverHolder) r0
                androidx.compose.runtime.RememberObserver r0 = r0.getWrapped()
                r5.remembering(r0)
            L22:
                r4.appendSlot(r3, r2)
                return
        }

        /* renamed from: getAnchor-HpuvwBQ  reason: not valid java name */
        public final int m3348getAnchorHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getValue-HpuvwBQ  reason: not valid java name */
        public final int m3349getValueHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "anchor"
                goto L21
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1d
                java.lang.String r2 = "value"
                goto L21
            L1d:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L21:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$ApplyChangeList;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Changes", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/changelist/ChangeList;", "getChanges-HpuvwBQ", "()I", "EffectiveNodeIndex", "Landroidx/compose/runtime/internal/IntRef;", "getEffectiveNodeIndex-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ApplyChangeList extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.ApplyChangeList INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$ApplyChangeList r0 = new androidx.compose.runtime.changelist.Operation$ApplyChangeList
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.ApplyChangeList.INSTANCE = r0
                return
        }

        private ApplyChangeList() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 2
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r3, androidx.compose.runtime.Applier<?> r4, androidx.compose.runtime.SlotWriter r5, androidx.compose.runtime.RememberManager r6) {
                r2 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                java.lang.Object r0 = r3.mo3410getObject31yXWZQ(r0)
                androidx.compose.runtime.internal.IntRef r0 = (androidx.compose.runtime.internal.IntRef) r0
                r1 = 0
                if (r0 == 0) goto L13
                int r0 = r0.getElement()
                goto L14
            L13:
                r0 = r1
            L14:
                int r1 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r1)
                java.lang.Object r3 = r3.mo3410getObject31yXWZQ(r1)
                androidx.compose.runtime.changelist.ChangeList r3 = (androidx.compose.runtime.changelist.ChangeList) r3
                if (r0 <= 0) goto L28
                androidx.compose.runtime.OffsetApplier r1 = new androidx.compose.runtime.OffsetApplier
                r1.<init>(r4, r0)
                r4 = r1
                androidx.compose.runtime.Applier r4 = (androidx.compose.runtime.Applier) r4
            L28:
                r3.executeAndFlushAllPendingChanges(r4, r5, r6)
                return
        }

        /* renamed from: getChanges-HpuvwBQ  reason: not valid java name */
        public final int m3350getChangesHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getEffectiveNodeIndex-HpuvwBQ  reason: not valid java name */
        public final int m3351getEffectiveNodeIndexHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "changes"
                goto L20
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "effectiveNodeIndex"
                goto L20
            L1c:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L20:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R&\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "EffectiveNodeIndex", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/internal/IntRef;", "getEffectiveNodeIndex-HpuvwBQ", "()I", "Nodes", "", "", "getNodes-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class CopyNodesToNewAnchorLocation extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.CopyNodesToNewAnchorLocation INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$CopyNodesToNewAnchorLocation r0 = new androidx.compose.runtime.changelist.Operation$CopyNodesToNewAnchorLocation
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.CopyNodesToNewAnchorLocation.INSTANCE = r0
                return
        }

        private CopyNodesToNewAnchorLocation() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 2
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r4, androidx.compose.runtime.Applier<?> r5, androidx.compose.runtime.SlotWriter r6, androidx.compose.runtime.RememberManager r7) {
                r3 = this;
                r6 = 0
                int r7 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r6)
                java.lang.Object r7 = r4.mo3410getObject31yXWZQ(r7)
                androidx.compose.runtime.internal.IntRef r7 = (androidx.compose.runtime.internal.IntRef) r7
                int r7 = r7.getElement()
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                java.lang.Object r4 = r4.mo3410getObject31yXWZQ(r0)
                java.util.List r4 = (java.util.List) r4
                int r0 = r4.size()
            L1e:
                if (r6 >= r0) goto L34
                java.lang.Object r1 = r4.get(r6)
                java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r2)
                int r2 = r7 + r6
                r5.insertBottomUp(r2, r1)
                r5.insertTopDown(r2, r1)
                int r6 = r6 + 1
                goto L1e
            L34:
                return
        }

        /* renamed from: getEffectiveNodeIndex-HpuvwBQ  reason: not valid java name */
        public final int m3352getEffectiveNodeIndexHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getNodes-HpuvwBQ  reason: not valid java name */
        public final int m3353getNodesHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "effectiveNodeIndex"
                goto L20
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "nodes"
                goto L20
            L1c:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L20:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R \u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "From", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/MovableContentStateReference;", "getFrom-HpuvwBQ", "()I", "ParentCompositionContext", "Landroidx/compose/runtime/CompositionContext;", "getParentCompositionContext-HpuvwBQ", "ResolvedState", "Landroidx/compose/runtime/MovableContentState;", "getResolvedState-HpuvwBQ", "To", "getTo-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class CopySlotTableToAnchorLocation extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.CopySlotTableToAnchorLocation INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$CopySlotTableToAnchorLocation r0 = new androidx.compose.runtime.changelist.Operation$CopySlotTableToAnchorLocation
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.CopySlotTableToAnchorLocation.INSTANCE = r0
                return
        }

        private CopySlotTableToAnchorLocation() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 4
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r5, androidx.compose.runtime.Applier<?> r6, androidx.compose.runtime.SlotWriter r7, androidx.compose.runtime.RememberManager r8) {
                r4 = this;
                r6 = 2
                int r8 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r6)
                java.lang.Object r8 = r5.mo3410getObject31yXWZQ(r8)
                androidx.compose.runtime.MovableContentStateReference r8 = (androidx.compose.runtime.MovableContentStateReference) r8
                r0 = 3
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                java.lang.Object r0 = r5.mo3410getObject31yXWZQ(r0)
                androidx.compose.runtime.MovableContentStateReference r0 = (androidx.compose.runtime.MovableContentStateReference) r0
                r1 = 1
                int r2 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r1)
                java.lang.Object r2 = r5.mo3410getObject31yXWZQ(r2)
                androidx.compose.runtime.CompositionContext r2 = (androidx.compose.runtime.CompositionContext) r2
                r3 = 0
                int r3 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
                java.lang.Object r5 = r5.mo3410getObject31yXWZQ(r3)
                androidx.compose.runtime.MovableContentState r5 = (androidx.compose.runtime.MovableContentState) r5
                if (r5 != 0) goto L40
                androidx.compose.runtime.MovableContentState r5 = r2.movableContentStateResolve$runtime_release(r8)
                if (r5 == 0) goto L35
                goto L40
            L35:
                java.lang.String r5 = "Could not resolve state for movable content"
                androidx.compose.runtime.ComposerKt.composeRuntimeError(r5)
                kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                r5.<init>()
                throw r5
            L40:
                androidx.compose.runtime.SlotTable r5 = r5.getSlotTable$runtime_release()
                java.util.List r5 = r7.moveIntoGroupFrom(r1, r5, r6)
                androidx.compose.runtime.RecomposeScopeImpl$Companion r6 = androidx.compose.runtime.RecomposeScopeImpl.Companion
                androidx.compose.runtime.ControlledComposition r8 = r0.getComposition$runtime_release()
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r0)
                androidx.compose.runtime.RecomposeScopeOwner r8 = (androidx.compose.runtime.RecomposeScopeOwner) r8
                r6.adoptAnchoredScopes$runtime_release(r7, r5, r8)
                return
        }

        /* renamed from: getFrom-HpuvwBQ  reason: not valid java name */
        public final int m3354getFromHpuvwBQ() {
                r1 = this;
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getParentCompositionContext-HpuvwBQ  reason: not valid java name */
        public final int m3355getParentCompositionContextHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getResolvedState-HpuvwBQ  reason: not valid java name */
        public final int m3356getResolvedStateHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getTo-HpuvwBQ  reason: not valid java name */
        public final int m3357getToHpuvwBQ() {
                r1 = this;
                r0 = 3
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "resolvedState"
                goto L3d
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "resolvedCompositionContext"
                goto L3d
            L1c:
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L2a
                java.lang.String r2 = "from"
                goto L3d
            L2a:
                r0 = 3
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L39
                java.lang.String r2 = "to"
                goto L3d
            L39:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L3d:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$DeactivateCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DeactivateCurrentGroup extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.DeactivateCurrentGroup INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$DeactivateCurrentGroup r0 = new androidx.compose.runtime.changelist.Operation$DeactivateCurrentGroup
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.DeactivateCurrentGroup.INSTANCE = r0
                return
        }

        private DeactivateCurrentGroup() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                androidx.compose.runtime.ComposerKt.deactivateCurrentGroup(r3, r4)
                return
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Anchor", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/Anchor;", "getAnchor-HpuvwBQ", "()I", "EffectiveNodeIndexOut", "Landroidx/compose/runtime/internal/IntRef;", "getEffectiveNodeIndexOut-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DetermineMovableContentNodeIndex extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.DetermineMovableContentNodeIndex INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$DetermineMovableContentNodeIndex r0 = new androidx.compose.runtime.changelist.Operation$DetermineMovableContentNodeIndex
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.DetermineMovableContentNodeIndex.INSTANCE = r0
                return
        }

        private DetermineMovableContentNodeIndex() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 2
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r2, androidx.compose.runtime.Applier<?> r3, androidx.compose.runtime.SlotWriter r4, androidx.compose.runtime.RememberManager r5) {
                r1 = this;
                r5 = 0
                int r5 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r5)
                java.lang.Object r5 = r2.mo3410getObject31yXWZQ(r5)
                androidx.compose.runtime.internal.IntRef r5 = (androidx.compose.runtime.internal.IntRef) r5
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                java.lang.Object r2 = r2.mo3410getObject31yXWZQ(r0)
                androidx.compose.runtime.Anchor r2 = (androidx.compose.runtime.Anchor) r2
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                int r2 = androidx.compose.runtime.changelist.OperationKt.access$positionToInsert(r4, r2, r3)
                r5.setElement(r2)
                return
        }

        /* renamed from: getAnchor-HpuvwBQ  reason: not valid java name */
        public final int m3358getAnchorHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getEffectiveNodeIndexOut-HpuvwBQ  reason: not valid java name */
        public final int m3359getEffectiveNodeIndexOutHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "effectiveNodeIndexOut"
                goto L20
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "anchor"
                goto L20
            L1c:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L20:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ(\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R&\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$Downs;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Nodes", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "", "", "getNodes-HpuvwBQ", "()I", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Downs extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.Downs INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$Downs r0 = new androidx.compose.runtime.changelist.Operation$Downs
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.Downs.INSTANCE = r0
                return
        }

        private Downs() {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3.<init>(r2, r0, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r2, androidx.compose.runtime.Applier<?> r3, androidx.compose.runtime.SlotWriter r4, androidx.compose.runtime.RememberManager r5) {
                r1 = this;
                java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
                r4 = 0
                int r5 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r4)
                java.lang.Object r2 = r2.mo3410getObject31yXWZQ(r5)
                java.lang.Object[] r2 = (java.lang.Object[]) r2
                int r5 = r2.length
            L11:
                if (r4 >= r5) goto L1b
                r0 = r2[r4]
                r3.down(r0)
                int r4 = r4 + 1
                goto L11
            L1b:
                return
        }

        /* renamed from: getNodes-HpuvwBQ  reason: not valid java name */
        public final int m3360getNodesHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "nodes"
                goto L12
            Le:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L12:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\u00020\u0007*\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R*\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EndCompositionScope;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Action", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composition;", "", "getAction-HpuvwBQ", "()I", "Composition", "getComposition-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class EndCompositionScope extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.EndCompositionScope INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$EndCompositionScope r0 = new androidx.compose.runtime.changelist.Operation$EndCompositionScope
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.EndCompositionScope.INSTANCE = r0
                return
        }

        private EndCompositionScope() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 2
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r2 = 0
                int r2 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r2)
                java.lang.Object r2 = r1.mo3410getObject31yXWZQ(r2)
                kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                r3 = 1
                int r3 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
                java.lang.Object r1 = r1.mo3410getObject31yXWZQ(r3)
                androidx.compose.runtime.Composition r1 = (androidx.compose.runtime.Composition) r1
                r2.invoke(r1)
                return
        }

        /* renamed from: getAction-HpuvwBQ  reason: not valid java name */
        public final int m3361getActionHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getComposition-HpuvwBQ  reason: not valid java name */
        public final int m3362getCompositionHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "anchor"
                goto L20
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "composition"
                goto L20
            L1c:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L20:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EndCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class EndCurrentGroup extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.EndCurrentGroup INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$EndCurrentGroup r0 = new androidx.compose.runtime.changelist.Operation$EndCurrentGroup
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.EndCurrentGroup.INSTANCE = r0
                return
        }

        private EndCurrentGroup() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r3.endGroup()
                return
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EndMovableContentPlacement;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class EndMovableContentPlacement extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.EndMovableContentPlacement INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$EndMovableContentPlacement r0 = new androidx.compose.runtime.changelist.Operation$EndMovableContentPlacement
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.EndMovableContentPlacement.INSTANCE = r0
                return
        }

        private EndMovableContentPlacement() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r1)
                r1 = 0
                androidx.compose.runtime.changelist.OperationKt.access$positionToParentOf(r3, r2, r1)
                r3.endGroup()
                return
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\u00020\u000e*\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EnsureGroupStarted;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Anchor", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/Anchor;", "getAnchor-HpuvwBQ", "()I", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class EnsureGroupStarted extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.EnsureGroupStarted INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$EnsureGroupStarted r0 = new androidx.compose.runtime.changelist.Operation$EnsureGroupStarted
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.EnsureGroupStarted.INSTANCE = r0
                return
        }

        private EnsureGroupStarted() {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3.<init>(r2, r0, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r2 = 0
                int r2 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r2)
                java.lang.Object r1 = r1.mo3410getObject31yXWZQ(r2)
                androidx.compose.runtime.Anchor r1 = (androidx.compose.runtime.Anchor) r1
                r3.ensureStarted(r1)
                return
        }

        /* renamed from: getAnchor-HpuvwBQ  reason: not valid java name */
        public final int m3363getAnchorHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "anchor"
                goto L12
            Le:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L12:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EnsureRootGroupStarted;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class EnsureRootGroupStarted extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.EnsureRootGroupStarted INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$EnsureRootGroupStarted r0 = new androidx.compose.runtime.changelist.Operation$EnsureRootGroupStarted
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.EnsureRootGroupStarted.INSTANCE = r0
                return
        }

        private EnsureRootGroupStarted() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r1 = 0
                r3.ensureStarted(r1)
                return
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0013J(\u0010\u0016\u001a\u00020\u0017*\u00020\u00182\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R&\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR\u0018\u0010\f\u001a\u00020\r8Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$InsertNodeFixup;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Factory", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Lkotlin/Function0;", "", "getFactory-HpuvwBQ", "()I", "GroupAnchor", "Landroidx/compose/runtime/Anchor;", "getGroupAnchor-HpuvwBQ", "InsertIndex", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getInsertIndex-jn0FJLE", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "objectParamName", "objectParamName-31yXWZQ", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class InsertNodeFixup extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.InsertNodeFixup INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$InsertNodeFixup r0 = new androidx.compose.runtime.changelist.Operation$InsertNodeFixup
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.InsertNodeFixup.INSTANCE = r0
                return
        }

        private InsertNodeFixup() {
                r3 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3.<init>(r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r3, androidx.compose.runtime.Applier<?> r4, androidx.compose.runtime.SlotWriter r5, androidx.compose.runtime.RememberManager r6) {
                r2 = this;
                r6 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r6)
                java.lang.Object r0 = r3.mo3410getObject31yXWZQ(r0)
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                java.lang.Object r0 = r0.invoke()
                r1 = 1
                int r1 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r1)
                java.lang.Object r1 = r3.mo3410getObject31yXWZQ(r1)
                androidx.compose.runtime.Anchor r1 = (androidx.compose.runtime.Anchor) r1
                int r6 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r6)
                int r3 = r3.mo3409getIntw8GmfQM(r6)
                java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r6)
                r5.updateNode(r1, r0)
                r4.insertTopDown(r3, r0)
                r4.down(r0)
                return
        }

        /* renamed from: getFactory-HpuvwBQ  reason: not valid java name */
        public final int m3364getFactoryHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getGroupAnchor-HpuvwBQ  reason: not valid java name */
        public final int m3365getGroupAnchorHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getInsertIndex-jn0FJLE  reason: not valid java name */
        public final int m3366getInsertIndexjn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "insertIndex"
                goto L12
            Le:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L12:
                return r2
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "factory"
                goto L20
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "groupAnchor"
                goto L20
            L1c:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L20:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$InsertSlots;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Anchor", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/Anchor;", "getAnchor-HpuvwBQ", "()I", "FromSlotTable", "Landroidx/compose/runtime/SlotTable;", "getFromSlotTable-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class InsertSlots extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.InsertSlots INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$InsertSlots r0 = new androidx.compose.runtime.changelist.Operation$InsertSlots
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.InsertSlots.INSTANCE = r0
                return
        }

        private InsertSlots() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 2
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r2, androidx.compose.runtime.Applier<?> r3, androidx.compose.runtime.SlotWriter r4, androidx.compose.runtime.RememberManager r5) {
                r1 = this;
                r3 = 1
                int r3 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
                java.lang.Object r3 = r2.mo3410getObject31yXWZQ(r3)
                androidx.compose.runtime.SlotTable r3 = (androidx.compose.runtime.SlotTable) r3
                r5 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r5)
                java.lang.Object r2 = r2.mo3410getObject31yXWZQ(r0)
                androidx.compose.runtime.Anchor r2 = (androidx.compose.runtime.Anchor) r2
                r4.beginInsert()
                int r2 = r2.toIndexFor(r3)
                r4.moveFrom(r3, r2, r5)
                r4.endInsert()
                return
        }

        /* renamed from: getAnchor-HpuvwBQ  reason: not valid java name */
        public final int m3367getAnchorHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getFromSlotTable-HpuvwBQ  reason: not valid java name */
        public final int m3368getFromSlotTableHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "anchor"
                goto L20
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "from"
                goto L20
            L1c:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L20:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0013\u001a\u00020\u0014*\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Anchor", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/Anchor;", "getAnchor-HpuvwBQ", "()I", "Fixups", "Landroidx/compose/runtime/changelist/FixupList;", "getFixups-HpuvwBQ", "FromSlotTable", "Landroidx/compose/runtime/SlotTable;", "getFromSlotTable-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class InsertSlotsWithFixups extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.InsertSlotsWithFixups INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$InsertSlotsWithFixups r0 = new androidx.compose.runtime.changelist.Operation$InsertSlotsWithFixups
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.InsertSlotsWithFixups.INSTANCE = r0
                return
        }

        private InsertSlotsWithFixups() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 3
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r6, androidx.compose.runtime.Applier<?> r7, androidx.compose.runtime.SlotWriter r8, androidx.compose.runtime.RememberManager r9) {
                r5 = this;
                r0 = 1
                int r1 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                java.lang.Object r1 = r6.mo3410getObject31yXWZQ(r1)
                androidx.compose.runtime.SlotTable r1 = (androidx.compose.runtime.SlotTable) r1
                r2 = 0
                int r3 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r2)
                java.lang.Object r3 = r6.mo3410getObject31yXWZQ(r3)
                androidx.compose.runtime.Anchor r3 = (androidx.compose.runtime.Anchor) r3
                r4 = 2
                int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r4)
                java.lang.Object r6 = r6.mo3410getObject31yXWZQ(r4)
                androidx.compose.runtime.changelist.FixupList r6 = (androidx.compose.runtime.changelist.FixupList) r6
                androidx.compose.runtime.SlotWriter r4 = r1.openWriter()
                r6.executeAndFlushAllPendingFixups(r7, r4, r9)     // Catch: java.lang.Throwable -> L3b
                kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3b
                r4.close(r0)
                r8.beginInsert()
                int r6 = r3.toIndexFor(r1)
                r8.moveFrom(r1, r6, r2)
                r8.endInsert()
                return
            L3b:
                r6 = move-exception
                r4.close(r2)
                throw r6
        }

        /* renamed from: getAnchor-HpuvwBQ  reason: not valid java name */
        public final int m3369getAnchorHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getFixups-HpuvwBQ  reason: not valid java name */
        public final int m3370getFixupsHpuvwBQ() {
                r1 = this;
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getFromSlotTable-HpuvwBQ  reason: not valid java name */
        public final int m3371getFromSlotTableHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "anchor"
                goto L2e
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "from"
                goto L2e
            L1c:
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L2a
                java.lang.String r2 = "fixups"
                goto L2e
            L2a:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L2e:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$IntParameter;", "", "offset", "", "constructor-impl", "(I)I", "getOffset", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class IntParameter {
        private final int offset;

        private /* synthetic */ IntParameter(int r1) {
                r0 = this;
                r0.<init>()
                r0.offset = r1
                return
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.runtime.changelist.Operation.IntParameter m3372boximpl(int r1) {
                androidx.compose.runtime.changelist.Operation$IntParameter r0 = new androidx.compose.runtime.changelist.Operation$IntParameter
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static int m3373constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m3374equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.runtime.changelist.Operation.IntParameter
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.runtime.changelist.Operation$IntParameter r3 = (androidx.compose.runtime.changelist.Operation.IntParameter) r3
                int r3 = r3.m3378unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m3375equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m3376hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m3377toStringimpl(int r2) {
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "IntParameter(offset="
                r0.<init>(r1)
                java.lang.StringBuilder r2 = r0.append(r2)
                r0 = 41
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r2 = r2.toString()
                return r2
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.offset
                boolean r2 = m3374equalsimpl(r0, r2)
                return r2
        }

        public final int getOffset() {
                r1 = this;
                int r0 = r1.offset
                return r0
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.offset
                int r0 = m3376hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.offset
                java.lang.String r0 = m3377toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m3378unboximpl() {
                r1 = this;
                int r0 = r1.offset
                return r0
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\r*\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0018\u0010\u0003\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$MoveCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Offset", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getOffset-jn0FJLE", "()I", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class MoveCurrentGroup extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.MoveCurrentGroup INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$MoveCurrentGroup r0 = new androidx.compose.runtime.changelist.Operation$MoveCurrentGroup
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.MoveCurrentGroup.INSTANCE = r0
                return
        }

        private MoveCurrentGroup() {
                r4 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3 = 0
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r2 = 0
                int r2 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r2)
                int r1 = r1.mo3409getIntw8GmfQM(r2)
                r3.moveGroup(r1)
                return
        }

        /* renamed from: getOffset-jn0FJLE  reason: not valid java name */
        public final int m3379getOffsetjn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "offset"
                goto L12
            Le:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L12:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0018\u0010\u0003\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0018\u0010\t\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$MoveNode;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Count", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getCount-jn0FJLE", "()I", "From", "getFrom-jn0FJLE", "To", "getTo-jn0FJLE", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class MoveNode extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.MoveNode INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$MoveNode r0 = new androidx.compose.runtime.changelist.Operation$MoveNode
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.MoveNode.INSTANCE = r0
                return
        }

        private MoveNode() {
                r4 = this;
                r0 = 2
                r1 = 0
                r2 = 3
                r3 = 0
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r2, androidx.compose.runtime.Applier<?> r3, androidx.compose.runtime.SlotWriter r4, androidx.compose.runtime.RememberManager r5) {
                r1 = this;
                r4 = 0
                int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
                int r4 = r2.mo3409getIntw8GmfQM(r4)
                r5 = 1
                int r5 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
                int r5 = r2.mo3409getIntw8GmfQM(r5)
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                int r2 = r2.mo3409getIntw8GmfQM(r0)
                r3.move(r4, r5, r2)
                return
        }

        /* renamed from: getCount-jn0FJLE  reason: not valid java name */
        public final int m3380getCountjn0FJLE() {
                r1 = this;
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        /* renamed from: getFrom-jn0FJLE  reason: not valid java name */
        public final int m3381getFromjn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        /* renamed from: getTo-jn0FJLE  reason: not valid java name */
        public final int m3382getTojn0FJLE() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "from"
                goto L2f
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto L1d
                java.lang.String r2 = "to"
                goto L2f
            L1d:
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto L2b
                java.lang.String r2 = "count"
                goto L2f
            L2b:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L2f:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0003¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "T", "", "offset", "", "constructor-impl", "(I)I", "getOffset", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ObjectParameter<T> {
        private final int offset;

        private /* synthetic */ ObjectParameter(int r1) {
                r0 = this;
                r0.<init>()
                r0.offset = r1
                return
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.runtime.changelist.Operation.ObjectParameter m3383boximpl(int r1) {
                androidx.compose.runtime.changelist.Operation$ObjectParameter r0 = new androidx.compose.runtime.changelist.Operation$ObjectParameter
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static <T> int m3384constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m3385equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.runtime.changelist.Operation.ObjectParameter
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.runtime.changelist.Operation$ObjectParameter r3 = (androidx.compose.runtime.changelist.Operation.ObjectParameter) r3
                int r3 = r3.m3389unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m3386equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m3387hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m3388toStringimpl(int r2) {
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ObjectParameter(offset="
                r0.<init>(r1)
                java.lang.StringBuilder r2 = r0.append(r2)
                r0 = 41
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r2 = r2.toString()
                return r2
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.offset
                boolean r2 = m3385equalsimpl(r0, r2)
                return r2
        }

        public final int getOffset() {
                r1 = this;
                int r0 = r1.offset
                return r0
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.offset
                int r0 = m3387hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.offset
                java.lang.String r0 = m3388toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m3389unboximpl() {
                r1 = this;
                int r0 = r1.offset
                return r0
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ(\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\t8Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "GroupAnchor", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/Anchor;", "getGroupAnchor-HpuvwBQ", "()I", "InsertIndex", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getInsertIndex-jn0FJLE", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "objectParamName", "objectParamName-31yXWZQ", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class PostInsertNodeFixup extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$PostInsertNodeFixup r0 = new androidx.compose.runtime.changelist.Operation$PostInsertNodeFixup
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.PostInsertNodeFixup.INSTANCE = r0
                return
        }

        private PostInsertNodeFixup() {
                r2 = this;
                r0 = 1
                r1 = 0
                r2.<init>(r0, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r2, androidx.compose.runtime.Applier<?> r3, androidx.compose.runtime.SlotWriter r4, androidx.compose.runtime.RememberManager r5) {
                r1 = this;
                r5 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r5)
                java.lang.Object r0 = r2.mo3410getObject31yXWZQ(r0)
                androidx.compose.runtime.Anchor r0 = (androidx.compose.runtime.Anchor) r0
                int r5 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r5)
                int r2 = r2.mo3409getIntw8GmfQM(r5)
                r3.up()
                java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r5)
                java.lang.Object r4 = r4.node(r0)
                r3.insertBottomUp(r2, r4)
                return
        }

        /* renamed from: getGroupAnchor-HpuvwBQ  reason: not valid java name */
        public final int m3390getGroupAnchorHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getInsertIndex-jn0FJLE  reason: not valid java name */
        public final int m3391getInsertIndexjn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "insertIndex"
                goto L12
            Le:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L12:
                return r2
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "groupAnchor"
                goto L12
            Le:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L12:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0013\u001a\u00020\u0014*\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Composition", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/ControlledComposition;", "getComposition-HpuvwBQ", "()I", "ParentCompositionContext", "Landroidx/compose/runtime/CompositionContext;", "getParentCompositionContext-HpuvwBQ", "Reference", "Landroidx/compose/runtime/MovableContentStateReference;", "getReference-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ReleaseMovableGroupAtCurrent extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.ReleaseMovableGroupAtCurrent INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$ReleaseMovableGroupAtCurrent r0 = new androidx.compose.runtime.changelist.Operation$ReleaseMovableGroupAtCurrent
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.ReleaseMovableGroupAtCurrent.INSTANCE = r0
                return
        }

        private ReleaseMovableGroupAtCurrent() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 3
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r2, androidx.compose.runtime.Applier<?> r3, androidx.compose.runtime.SlotWriter r4, androidx.compose.runtime.RememberManager r5) {
                r1 = this;
                r3 = 0
                int r3 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
                java.lang.Object r3 = r2.mo3410getObject31yXWZQ(r3)
                androidx.compose.runtime.ControlledComposition r3 = (androidx.compose.runtime.ControlledComposition) r3
                r5 = 1
                int r5 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r5)
                java.lang.Object r5 = r2.mo3410getObject31yXWZQ(r5)
                androidx.compose.runtime.CompositionContext r5 = (androidx.compose.runtime.CompositionContext) r5
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                java.lang.Object r2 = r2.mo3410getObject31yXWZQ(r0)
                androidx.compose.runtime.MovableContentStateReference r2 = (androidx.compose.runtime.MovableContentStateReference) r2
                androidx.compose.runtime.changelist.OperationKt.access$releaseMovableGroupAtCurrent(r3, r5, r2, r4)
                return
        }

        /* renamed from: getComposition-HpuvwBQ  reason: not valid java name */
        public final int m3392getCompositionHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getParentCompositionContext-HpuvwBQ  reason: not valid java name */
        public final int m3393getParentCompositionContextHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getReference-HpuvwBQ  reason: not valid java name */
        public final int m3394getReferenceHpuvwBQ() {
                r1 = this;
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "composition"
                goto L2e
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "parentCompositionContext"
                goto L2e
            L1c:
                r0 = 2
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L2a
                java.lang.String r2 = "reference"
                goto L2e
            L2a:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L2e:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\u00020\u000e*\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$Remember;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Value", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/RememberObserver;", "getValue-HpuvwBQ", "()I", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Remember extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.Remember INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$Remember r0 = new androidx.compose.runtime.changelist.Operation$Remember
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.Remember.INSTANCE = r0
                return
        }

        private Remember() {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3.<init>(r2, r0, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r2 = 0
                int r2 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r2)
                java.lang.Object r1 = r1.mo3410getObject31yXWZQ(r2)
                androidx.compose.runtime.RememberObserver r1 = (androidx.compose.runtime.RememberObserver) r1
                r4.remembering(r1)
                return
        }

        /* renamed from: getValue-HpuvwBQ  reason: not valid java name */
        public final int m3395getValueHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Lf
                java.lang.String r2 = "value"
                goto L13
            Lf:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L13:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$RemoveCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RemoveCurrentGroup extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.RemoveCurrentGroup INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$RemoveCurrentGroup r0 = new androidx.compose.runtime.changelist.Operation$RemoveCurrentGroup
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.RemoveCurrentGroup.INSTANCE = r0
                return
        }

        private RemoveCurrentGroup() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                androidx.compose.runtime.ComposerKt.removeCurrentGroup(r3, r4)
                return
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ(\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0018\u0010\u0003\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$RemoveNode;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Count", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getCount-jn0FJLE", "()I", "RemoveIndex", "getRemoveIndex-jn0FJLE", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class RemoveNode extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.RemoveNode INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$RemoveNode r0 = new androidx.compose.runtime.changelist.Operation$RemoveNode
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.RemoveNode.INSTANCE = r0
                return
        }

        private RemoveNode() {
                r3 = this;
                r0 = 0
                r1 = 0
                r2 = 2
                r3.<init>(r2, r0, r2, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r3 = 0
                int r3 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
                int r3 = r1.mo3409getIntw8GmfQM(r3)
                r4 = 1
                int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
                int r1 = r1.mo3409getIntw8GmfQM(r4)
                r2.remove(r3, r1)
                return
        }

        /* renamed from: getCount-jn0FJLE  reason: not valid java name */
        public final int m3396getCountjn0FJLE() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        /* renamed from: getRemoveIndex-jn0FJLE  reason: not valid java name */
        public final int m3397getRemoveIndexjn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "removeIndex"
                goto L20
            Le:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto L1c
                java.lang.String r2 = "count"
                goto L20
            L1c:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L20:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$ResetSlots;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ResetSlots extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.ResetSlots INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$ResetSlots r0 = new androidx.compose.runtime.changelist.Operation$ResetSlots
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.ResetSlots.INSTANCE = r0
                return
        }

        private ResetSlots() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r3.reset()
                return
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ(\u0010\u000e\u001a\u00020\u0006*\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R$\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$SideEffect;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Effect", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Lkotlin/Function0;", "", "getEffect-HpuvwBQ", "()I", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class SideEffect extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.SideEffect INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$SideEffect r0 = new androidx.compose.runtime.changelist.Operation$SideEffect
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.SideEffect.INSTANCE = r0
                return
        }

        private SideEffect() {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3.<init>(r2, r0, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r2 = 0
                int r2 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r2)
                java.lang.Object r1 = r1.mo3410getObject31yXWZQ(r2)
                kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                r4.sideEffect(r1)
                return
        }

        /* renamed from: getEffect-HpuvwBQ  reason: not valid java name */
        public final int m3398getEffectHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "effect"
                goto L12
            Le:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L12:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$SkipToEndOfCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class SkipToEndOfCurrentGroup extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.SkipToEndOfCurrentGroup INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$SkipToEndOfCurrentGroup r0 = new androidx.compose.runtime.changelist.Operation$SkipToEndOfCurrentGroup
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.SkipToEndOfCurrentGroup.INSTANCE = r0
                return
        }

        private SkipToEndOfCurrentGroup() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r3.skipToGroupEnd()
                return
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012$\b\u0002\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0002\u0010\u000bJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J(\u0010\u0019\u001a\u00020\n*\u00020\u001a2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\tH\u0016R-\u0010\u0005\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00140\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$TestOperation;", "Landroidx/compose/runtime/changelist/Operation;", "ints", "", "objects", "block", "Lkotlin/Function3;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "Landroidx/compose/runtime/RememberManager;", "", "(IILkotlin/jvm/functions/Function3;)V", "getBlock", "()Lkotlin/jvm/functions/Function3;", "intParams", "", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getIntParams", "()Ljava/util/List;", "objParams", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "", "getObjParams", "toString", "", "execute", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "slots", "rememberManager", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TestOperation extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 8;
        private final kotlin.jvm.functions.Function3<androidx.compose.runtime.Applier<?>, androidx.compose.runtime.SlotWriter, androidx.compose.runtime.RememberManager, kotlin.Unit> block;
        private final java.util.List<androidx.compose.runtime.changelist.Operation.IntParameter> intParams;
        private final java.util.List<androidx.compose.runtime.changelist.Operation.ObjectParameter<java.lang.Object>> objParams;


        static {
                return
        }

        public TestOperation() {
                r6 = this;
                r4 = 7
                r5 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r0 = r6
                r0.<init>(r1, r2, r3, r4, r5)
                return
        }

        public TestOperation(int r4, int r5, kotlin.jvm.functions.Function3<? super androidx.compose.runtime.Applier<?>, ? super androidx.compose.runtime.SlotWriter, ? super androidx.compose.runtime.RememberManager, kotlin.Unit> r6) {
                r3 = this;
                r0 = 0
                r3.<init>(r4, r5, r0)
                r3.block = r6
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>(r4)
                r0 = 0
                r1 = r0
            Ld:
                if (r1 >= r4) goto L1d
                int r2 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r1)
                androidx.compose.runtime.changelist.Operation$IntParameter r2 = androidx.compose.runtime.changelist.Operation.IntParameter.m3372boximpl(r2)
                r6.add(r2)
                int r1 = r1 + 1
                goto Ld
            L1d:
                java.util.List r6 = (java.util.List) r6
                r3.intParams = r6
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>(r5)
            L26:
                if (r0 >= r5) goto L36
                int r6 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                androidx.compose.runtime.changelist.Operation$ObjectParameter r6 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3383boximpl(r6)
                r4.add(r6)
                int r0 = r0 + 1
                goto L26
            L36:
                java.util.List r4 = (java.util.List) r4
                r3.objParams = r4
                return
        }

        public /* synthetic */ TestOperation(int r2, int r3, kotlin.jvm.functions.Function3 r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
                r1 = this;
                r6 = r5 & 1
                r0 = 0
                if (r6 == 0) goto L6
                r2 = r0
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lb
                r3 = r0
            Lb:
                r5 = r5 & 4
                if (r5 == 0) goto L13
                androidx.compose.runtime.changelist.Operation$TestOperation$1 r4 = androidx.compose.runtime.changelist.Operation.TestOperation.AnonymousClass1.INSTANCE
                kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            L13:
                r1.<init>(r2, r3, r4)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                kotlin.jvm.functions.Function3<androidx.compose.runtime.Applier<?>, androidx.compose.runtime.SlotWriter, androidx.compose.runtime.RememberManager, kotlin.Unit> r1 = r0.block
                r1.invoke(r2, r3, r4)
                return
        }

        public final kotlin.jvm.functions.Function3<androidx.compose.runtime.Applier<?>, androidx.compose.runtime.SlotWriter, androidx.compose.runtime.RememberManager, kotlin.Unit> getBlock() {
                r1 = this;
                kotlin.jvm.functions.Function3<androidx.compose.runtime.Applier<?>, androidx.compose.runtime.SlotWriter, androidx.compose.runtime.RememberManager, kotlin.Unit> r0 = r1.block
                return r0
        }

        public final java.util.List<androidx.compose.runtime.changelist.Operation.IntParameter> getIntParams() {
                r1 = this;
                java.util.List<androidx.compose.runtime.changelist.Operation$IntParameter> r0 = r1.intParams
                return r0
        }

        public final java.util.List<androidx.compose.runtime.changelist.Operation.ObjectParameter<java.lang.Object>> getObjParams() {
                r1 = this;
                java.util.List<androidx.compose.runtime.changelist.Operation$ObjectParameter<java.lang.Object>> r0 = r1.objParams
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TestOperation(ints = "
                r0.<init>(r1)
                int r1 = r2.getInts()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", objects = "
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.getObjects()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ")@"
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = androidx.compose.runtime.internal.Utils_jvmKt.identityHashCode(r2)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\r*\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0018\u0010\u0003\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$TrimParentValues;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Count", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getCount-jn0FJLE", "()I", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TrimParentValues extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.TrimParentValues INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$TrimParentValues r0 = new androidx.compose.runtime.changelist.Operation$TrimParentValues
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.TrimParentValues.INSTANCE = r0
                return
        }

        private TrimParentValues() {
                r4 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3 = 0
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r6, androidx.compose.runtime.Applier<?> r7, androidx.compose.runtime.SlotWriter r8, androidx.compose.runtime.RememberManager r9) {
                r5 = this;
                r7 = 0
                int r7 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r7)
                int r6 = r6.mo3409getIntw8GmfQM(r7)
                int r7 = r8.getSlotsSize()
                int r0 = r8.getParent()
                int r1 = r8.slotsStartIndex$runtime_release(r0)
                int r0 = r8.slotsEndIndex$runtime_release(r0)
                int r2 = r0 - r6
                int r1 = java.lang.Math.max(r1, r2)
            L1f:
                if (r1 >= r0) goto L48
                java.lang.Object[] r2 = androidx.compose.runtime.SlotWriter.access$getSlots$p(r8)
                int r3 = androidx.compose.runtime.SlotWriter.access$dataIndexToDataAddress(r8, r1)
                r2 = r2[r3]
                boolean r3 = r2 instanceof androidx.compose.runtime.RememberObserverHolder
                if (r3 == 0) goto L3c
                int r3 = r7 - r1
                androidx.compose.runtime.RememberObserverHolder r2 = (androidx.compose.runtime.RememberObserverHolder) r2
                androidx.compose.runtime.RememberObserver r2 = r2.getWrapped()
                r4 = -1
                r9.forgetting(r2, r3, r4, r4)
                goto L45
            L3c:
                boolean r3 = r2 instanceof androidx.compose.runtime.RecomposeScopeImpl
                if (r3 == 0) goto L45
                androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
                r2.release()
            L45:
                int r1 = r1 + 1
                goto L1f
            L48:
                r8.trimTailSlots(r6)
                return
        }

        /* renamed from: getCount-jn0FJLE  reason: not valid java name */
        public final int m3399getCountjn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "count"
                goto L12
            Le:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L12:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0012J(\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\t8Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R \u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$UpdateAnchoredValue;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Anchor", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Landroidx/compose/runtime/Anchor;", "getAnchor-HpuvwBQ", "()I", "GroupSlotIndex", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getGroupSlotIndex-jn0FJLE", "Value", "", "getValue-HpuvwBQ", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "objectParamName", "objectParamName-31yXWZQ", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class UpdateAnchoredValue extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.UpdateAnchoredValue INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$UpdateAnchoredValue r0 = new androidx.compose.runtime.changelist.Operation$UpdateAnchoredValue
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.UpdateAnchoredValue.INSTANCE = r0
                return
        }

        private UpdateAnchoredValue() {
                r3 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3.<init>(r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r3, androidx.compose.runtime.Applier<?> r4, androidx.compose.runtime.SlotWriter r5, androidx.compose.runtime.RememberManager r6) {
                r2 = this;
                r4 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r4)
                java.lang.Object r0 = r3.mo3410getObject31yXWZQ(r0)
                r1 = 1
                int r1 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r1)
                java.lang.Object r1 = r3.mo3410getObject31yXWZQ(r1)
                androidx.compose.runtime.Anchor r1 = (androidx.compose.runtime.Anchor) r1
                int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
                int r3 = r3.mo3409getIntw8GmfQM(r4)
                boolean r4 = r0 instanceof androidx.compose.runtime.RememberObserverHolder
                if (r4 == 0) goto L2a
                r4 = r0
                androidx.compose.runtime.RememberObserverHolder r4 = (androidx.compose.runtime.RememberObserverHolder) r4
                androidx.compose.runtime.RememberObserver r4 = r4.getWrapped()
                r6.remembering(r4)
            L2a:
                int r4 = r5.anchorIndex(r1)
                java.lang.Object r0 = r5.set(r4, r3, r0)
                boolean r1 = r0 instanceof androidx.compose.runtime.RememberObserverHolder
                if (r1 == 0) goto L65
                int r1 = r5.getSlotsSize()
                int r3 = r5.slotIndexOfGroupSlotIndex(r4, r3)
                int r1 = r1 - r3
                androidx.compose.runtime.RememberObserverHolder r0 = (androidx.compose.runtime.RememberObserverHolder) r0
                androidx.compose.runtime.Anchor r3 = r0.getAfter()
                if (r3 == 0) goto L5b
                boolean r4 = r3.getValid()
                if (r4 == 0) goto L5b
                int r3 = r5.anchorIndex(r3)
                int r4 = r5.getSlotsSize()
                int r5 = r5.slotsEndAllIndex$runtime_release(r3)
                int r4 = r4 - r5
                goto L5d
            L5b:
                r3 = -1
                r4 = r3
            L5d:
                androidx.compose.runtime.RememberObserver r5 = r0.getWrapped()
                r6.forgetting(r5, r1, r3, r4)
                goto L6e
            L65:
                boolean r3 = r0 instanceof androidx.compose.runtime.RecomposeScopeImpl
                if (r3 == 0) goto L6e
                androidx.compose.runtime.RecomposeScopeImpl r0 = (androidx.compose.runtime.RecomposeScopeImpl) r0
                r0.release()
            L6e:
                return
        }

        /* renamed from: getAnchor-HpuvwBQ  reason: not valid java name */
        public final int m3400getAnchorHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getGroupSlotIndex-jn0FJLE  reason: not valid java name */
        public final int m3401getGroupSlotIndexjn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        /* renamed from: getValue-HpuvwBQ  reason: not valid java name */
        public final int m3402getValueHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "groupSlotIndex"
                goto L12
            Le:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L12:
                return r2
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Lf
                java.lang.String r2 = "value"
                goto L21
            Lf:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1d
                java.lang.String r2 = "anchor"
                goto L21
            L1d:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L21:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\u00020\u000e*\u00020\u000f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R \u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$UpdateAuxData;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Data", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "", "getData-HpuvwBQ", "()I", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class UpdateAuxData extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.UpdateAuxData INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$UpdateAuxData r0 = new androidx.compose.runtime.changelist.Operation$UpdateAuxData
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.UpdateAuxData.INSTANCE = r0
                return
        }

        private UpdateAuxData() {
                r3 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3.<init>(r2, r0, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r2 = 0
                int r2 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r2)
                java.lang.Object r1 = r1.mo3410getObject31yXWZQ(r2)
                r3.updateAux(r1)
                return
        }

        /* renamed from: getData-HpuvwBQ  reason: not valid java name */
        public final int m3403getDataHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "data"
                goto L12
            Le:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L12:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0012\u001a\u00020\u0007*\u00020\u00132\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R9\u0010\u0003\u001a#\u0012\u001f\u0012\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b0\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\t\u0010\nR \u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$UpdateNode;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Block", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "Lkotlin/Function2;", "", "", "Lkotlin/ExtensionFunctionType;", "getBlock-HpuvwBQ", "()I", "Value", "getValue-HpuvwBQ", "objectParamName", "", "parameter", "objectParamName-31yXWZQ", "(I)Ljava/lang/String;", "execute", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class UpdateNode extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.UpdateNode INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$UpdateNode r0 = new androidx.compose.runtime.changelist.Operation$UpdateNode
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.UpdateNode.INSTANCE = r0
                return
        }

        private UpdateNode() {
                r4 = this;
                r0 = 1
                r1 = 0
                r2 = 0
                r3 = 2
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r3 = 0
                int r3 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r3)
                java.lang.Object r3 = r1.mo3410getObject31yXWZQ(r3)
                r4 = 1
                int r4 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r4)
                java.lang.Object r1 = r1.mo3410getObject31yXWZQ(r4)
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                java.lang.Object r2 = r2.getCurrent()
                r1.invoke(r2, r3)
                return
        }

        /* renamed from: getBlock-HpuvwBQ  reason: not valid java name */
        public final int m3404getBlockHpuvwBQ() {
                r1 = this;
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        /* renamed from: getValue-HpuvwBQ  reason: not valid java name */
        public final int m3405getValueHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Lf
                java.lang.String r2 = "value"
                goto L21
            Lf:
                r0 = 1
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto L1d
                java.lang.String r2 = "block"
                goto L21
            L1d:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L21:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ(\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0018\u0010\u0003\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$UpdateValue;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "GroupSlotIndex", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getGroupSlotIndex-jn0FJLE", "()I", "Value", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "", "getValue-HpuvwBQ", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "objectParamName", "objectParamName-31yXWZQ", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class UpdateValue extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.UpdateValue INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$UpdateValue r0 = new androidx.compose.runtime.changelist.Operation$UpdateValue
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.UpdateValue.INSTANCE = r0
                return
        }

        private UpdateValue() {
                r2 = this;
                r0 = 1
                r1 = 0
                r2.<init>(r0, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r3, androidx.compose.runtime.Applier<?> r4, androidx.compose.runtime.SlotWriter r5, androidx.compose.runtime.RememberManager r6) {
                r2 = this;
                r4 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r4)
                java.lang.Object r0 = r3.mo3410getObject31yXWZQ(r0)
                int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r4)
                int r3 = r3.mo3409getIntw8GmfQM(r4)
                boolean r4 = r0 instanceof androidx.compose.runtime.RememberObserverHolder
                if (r4 == 0) goto L1f
                r4 = r0
                androidx.compose.runtime.RememberObserverHolder r4 = (androidx.compose.runtime.RememberObserverHolder) r4
                androidx.compose.runtime.RememberObserver r4 = r4.getWrapped()
                r6.remembering(r4)
            L1f:
                java.lang.Object r4 = r5.set(r3, r0)
                boolean r0 = r4 instanceof androidx.compose.runtime.RememberObserverHolder
                if (r0 == 0) goto L3f
                int r0 = r5.getSlotsSize()
                int r1 = r5.getCurrentGroup()
                int r3 = r5.slotIndexOfGroupSlotIndex(r1, r3)
                int r0 = r0 - r3
                androidx.compose.runtime.RememberObserverHolder r4 = (androidx.compose.runtime.RememberObserverHolder) r4
                androidx.compose.runtime.RememberObserver r3 = r4.getWrapped()
                r4 = -1
                r6.forgetting(r3, r0, r4, r4)
                goto L48
            L3f:
                boolean r3 = r4 instanceof androidx.compose.runtime.RecomposeScopeImpl
                if (r3 == 0) goto L48
                androidx.compose.runtime.RecomposeScopeImpl r4 = (androidx.compose.runtime.RecomposeScopeImpl) r4
                r4.release()
            L48:
                return
        }

        /* renamed from: getGroupSlotIndex-jn0FJLE  reason: not valid java name */
        public final int m3406getGroupSlotIndexjn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        /* renamed from: getValue-HpuvwBQ  reason: not valid java name */
        public final int m3407getValueHpuvwBQ() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "groupSlotIndex"
                goto L12
            Le:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L12:
                return r2
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: objectParamName-31yXWZQ */
        public java.lang.String mo3346objectParamName31yXWZQ(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3384constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.ObjectParameter.m3386equalsimpl0(r2, r0)
                if (r0 == 0) goto Lf
                java.lang.String r2 = "value"
                goto L13
            Lf:
                java.lang.String r2 = super.mo3346objectParamName31yXWZQ(r2)
            L13:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\r*\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0018\u0010\u0003\u001a\u00020\u00048Æ\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$Ups;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "Count", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "getCount-jn0FJLE", "()I", "intParamName", "", "parameter", "intParamName-w8GmfQM", "(I)Ljava/lang/String;", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Ups extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.Ups INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$Ups r0 = new androidx.compose.runtime.changelist.Operation$Ups
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.Ups.INSTANCE = r0
                return
        }

        private Ups() {
                r4 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                r3 = 0
                r4.<init>(r2, r3, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                r3 = 0
                int r4 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r3)
                int r1 = r1.mo3409getIntw8GmfQM(r4)
            L9:
                if (r3 >= r1) goto L11
                r2.up()
                int r3 = r3 + 1
                goto L9
            L11:
                return
        }

        /* renamed from: getCount-jn0FJLE  reason: not valid java name */
        public final int m3408getCountjn0FJLE() {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                return r0
        }

        @Override // androidx.compose.runtime.changelist.Operation
        /* renamed from: intParamName-w8GmfQM */
        public java.lang.String mo3345intParamNamew8GmfQM(int r2) {
                r1 = this;
                r0 = 0
                int r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3373constructorimpl(r0)
                boolean r0 = androidx.compose.runtime.changelist.Operation.IntParameter.m3375equalsimpl0(r2, r0)
                if (r0 == 0) goto Le
                java.lang.String r2 = "count"
                goto L12
            Le:
                java.lang.String r2 = super.mo3345intParamNamew8GmfQM(r2)
            L12:
                return r2
        }
    }

    /* compiled from: Operation.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$UseCurrentNode;", "Landroidx/compose/runtime/changelist/Operation;", "()V", "execute", "", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "applier", "Landroidx/compose/runtime/Applier;", "slots", "Landroidx/compose/runtime/SlotWriter;", "rememberManager", "Landroidx/compose/runtime/RememberManager;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class UseCurrentNode extends androidx.compose.runtime.changelist.Operation {
        public static final int $stable = 0;
        public static final androidx.compose.runtime.changelist.Operation.UseCurrentNode INSTANCE = null;

        static {
                androidx.compose.runtime.changelist.Operation$UseCurrentNode r0 = new androidx.compose.runtime.changelist.Operation$UseCurrentNode
                r0.<init>()
                androidx.compose.runtime.changelist.Operation.UseCurrentNode.INSTANCE = r0
                return
        }

        private UseCurrentNode() {
                r3 = this;
                r0 = 3
                r1 = 0
                r2 = 0
                r3.<init>(r2, r2, r0, r1)
                return
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4) {
                r0 = this;
                java.lang.Object r1 = r2.getCurrent()
                java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.ComposeNodeLifecycleCallback"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                androidx.compose.runtime.ComposeNodeLifecycleCallback r1 = (androidx.compose.runtime.ComposeNodeLifecycleCallback) r1
                r1.onReuse()
                return
        }
    }

    static {
            return
    }

    private Operation(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.ints = r1
            r0.objects = r2
            return
    }

    public /* synthetic */ Operation(int r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r4 = 0
            r1.<init>(r2, r3, r4)
            return
    }

    public /* synthetic */ Operation(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public abstract void execute(androidx.compose.runtime.changelist.OperationArgContainer r1, androidx.compose.runtime.Applier<?> r2, androidx.compose.runtime.SlotWriter r3, androidx.compose.runtime.RememberManager r4);

    public final int getInts() {
            r1 = this;
            int r0 = r1.ints
            return r0
    }

    public final java.lang.String getName() {
            r1 = this;
            java.lang.Class r0 = r1.getClass()
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = r0.getSimpleName()
            if (r0 != 0) goto L10
            java.lang.String r0 = ""
        L10:
            return r0
    }

    public final int getObjects() {
            r1 = this;
            int r0 = r1.objects
            return r0
    }

    /* renamed from: intParamName-w8GmfQM  reason: not valid java name */
    public java.lang.String mo3345intParamNamew8GmfQM(int r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IntParameter("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 41
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
    }

    /* renamed from: objectParamName-31yXWZQ  reason: not valid java name */
    public java.lang.String mo3346objectParamName31yXWZQ(int r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ObjectParameter("
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 41
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = r1.getName()
            return r0
    }
}
