package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0083@\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0006\u001a\u00020\u00078Æ\u0002¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u00078Æ\u0002¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0088\u0001\u0002¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/GroupKind;", "", "value", "", "constructor-impl", "(I)I", "isNode", "", "isNode-impl", "(I)Z", "isReusable", "isReusable-impl", "getValue", "()I", "equals", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class GroupKind {
    public static final androidx.compose.runtime.GroupKind.Companion Companion = null;
    private static final int Group = 0;
    private static final int Node = 0;
    private static final int ReusableNode = 0;
    private final int value;

    /* compiled from: Composer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/GroupKind$Companion;", "", "()V", "Group", "Landroidx/compose/runtime/GroupKind;", "getGroup-ULZAiWs", "()I", "I", "Node", "getNode-ULZAiWs", "ReusableNode", "getReusableNode-ULZAiWs", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getGroup-ULZAiWs  reason: not valid java name */
        public final int m3310getGroupULZAiWs() {
                r1 = this;
                int r0 = androidx.compose.runtime.GroupKind.access$getGroup$cp()
                return r0
        }

        /* renamed from: getNode-ULZAiWs  reason: not valid java name */
        public final int m3311getNodeULZAiWs() {
                r1 = this;
                int r0 = androidx.compose.runtime.GroupKind.access$getNode$cp()
                return r0
        }

        /* renamed from: getReusableNode-ULZAiWs  reason: not valid java name */
        public final int m3312getReusableNodeULZAiWs() {
                r1 = this;
                int r0 = androidx.compose.runtime.GroupKind.access$getReusableNode$cp()
                return r0
        }
    }

    static {
            androidx.compose.runtime.GroupKind$Companion r0 = new androidx.compose.runtime.GroupKind$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.GroupKind.Companion = r0
            r0 = 0
            int r0 = m3302constructorimpl(r0)
            androidx.compose.runtime.GroupKind.Group = r0
            r0 = 1
            int r0 = m3302constructorimpl(r0)
            androidx.compose.runtime.GroupKind.Node = r0
            r0 = 2
            int r0 = m3302constructorimpl(r0)
            androidx.compose.runtime.GroupKind.ReusableNode = r0
            return
    }

    private /* synthetic */ GroupKind(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getGroup$cp() {
            int r0 = androidx.compose.runtime.GroupKind.Group
            return r0
    }

    public static final /* synthetic */ int access$getNode$cp() {
            int r0 = androidx.compose.runtime.GroupKind.Node
            return r0
    }

    public static final /* synthetic */ int access$getReusableNode$cp() {
            int r0 = androidx.compose.runtime.GroupKind.ReusableNode
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.GroupKind m3301boximpl(int r1) {
            androidx.compose.runtime.GroupKind r0 = new androidx.compose.runtime.GroupKind
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m3302constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3303equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.runtime.GroupKind
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.runtime.GroupKind r3 = (androidx.compose.runtime.GroupKind) r3
            int r3 = r3.m3309unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3304equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3305hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: isNode-impl  reason: not valid java name */
    public static final boolean m3306isNodeimpl(int r1) {
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3310getGroupULZAiWs()
            if (r1 == r0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            return r1
    }

    /* renamed from: isReusable-impl  reason: not valid java name */
    public static final boolean m3307isReusableimpl(int r1) {
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3311getNodeULZAiWs()
            if (r1 == r0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            return r1
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3308toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GroupKind(value="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m3303equalsimpl(r0, r2)
            return r2
    }

    public final int getValue() {
            r1 = this;
            int r0 = r1.value
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m3305hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m3308toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m3309unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
