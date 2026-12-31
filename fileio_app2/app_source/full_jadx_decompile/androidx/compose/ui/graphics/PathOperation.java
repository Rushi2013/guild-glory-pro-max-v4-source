package androidx.compose.ui.graphics;
/* compiled from: PathOperation.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/graphics/PathOperation;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathOperation {
    public static final androidx.compose.ui.graphics.PathOperation.Companion Companion = null;
    private static final int Difference = 0;
    private static final int Intersect = 0;
    private static final int ReverseDifference = 0;
    private static final int Union = 0;
    private static final int Xor = 0;
    private final int value;

    /* compiled from: PathOperation.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/graphics/PathOperation$Companion;", "", "()V", "Difference", "Landroidx/compose/ui/graphics/PathOperation;", "getDifference-b3I0S0c", "()I", "I", "Intersect", "getIntersect-b3I0S0c", "ReverseDifference", "getReverseDifference-b3I0S0c", "Union", "getUnion-b3I0S0c", "Xor", "getXor-b3I0S0c", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getDifference-b3I0S0c  reason: not valid java name */
        public final int m4132getDifferenceb3I0S0c() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.PathOperation.access$getDifference$cp()
                return r0
        }

        /* renamed from: getIntersect-b3I0S0c  reason: not valid java name */
        public final int m4133getIntersectb3I0S0c() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.PathOperation.access$getIntersect$cp()
                return r0
        }

        /* renamed from: getReverseDifference-b3I0S0c  reason: not valid java name */
        public final int m4134getReverseDifferenceb3I0S0c() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.PathOperation.access$getReverseDifference$cp()
                return r0
        }

        /* renamed from: getUnion-b3I0S0c  reason: not valid java name */
        public final int m4135getUnionb3I0S0c() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.PathOperation.access$getUnion$cp()
                return r0
        }

        /* renamed from: getXor-b3I0S0c  reason: not valid java name */
        public final int m4136getXorb3I0S0c() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.PathOperation.access$getXor$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.PathOperation$Companion r0 = new androidx.compose.ui.graphics.PathOperation$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.PathOperation.Companion = r0
            r0 = 0
            int r0 = m4126constructorimpl(r0)
            androidx.compose.ui.graphics.PathOperation.Difference = r0
            r0 = 1
            int r0 = m4126constructorimpl(r0)
            androidx.compose.ui.graphics.PathOperation.Intersect = r0
            r0 = 2
            int r0 = m4126constructorimpl(r0)
            androidx.compose.ui.graphics.PathOperation.Union = r0
            r0 = 3
            int r0 = m4126constructorimpl(r0)
            androidx.compose.ui.graphics.PathOperation.Xor = r0
            r0 = 4
            int r0 = m4126constructorimpl(r0)
            androidx.compose.ui.graphics.PathOperation.ReverseDifference = r0
            return
    }

    private /* synthetic */ PathOperation(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getDifference$cp() {
            int r0 = androidx.compose.ui.graphics.PathOperation.Difference
            return r0
    }

    public static final /* synthetic */ int access$getIntersect$cp() {
            int r0 = androidx.compose.ui.graphics.PathOperation.Intersect
            return r0
    }

    public static final /* synthetic */ int access$getReverseDifference$cp() {
            int r0 = androidx.compose.ui.graphics.PathOperation.ReverseDifference
            return r0
    }

    public static final /* synthetic */ int access$getUnion$cp() {
            int r0 = androidx.compose.ui.graphics.PathOperation.Union
            return r0
    }

    public static final /* synthetic */ int access$getXor$cp() {
            int r0 = androidx.compose.ui.graphics.PathOperation.Xor
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.graphics.PathOperation m4125boximpl(int r1) {
            androidx.compose.ui.graphics.PathOperation r0 = new androidx.compose.ui.graphics.PathOperation
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m4126constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4127equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.PathOperation
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.graphics.PathOperation r3 = (androidx.compose.ui.graphics.PathOperation) r3
            int r3 = r3.m4131unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4128equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4129hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m4130toStringimpl(int r1) {
            int r0 = androidx.compose.ui.graphics.PathOperation.Difference
            boolean r0 = m4128equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Difference"
            goto L39
        Lb:
            int r0 = androidx.compose.ui.graphics.PathOperation.Intersect
            boolean r0 = m4128equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "Intersect"
            goto L39
        L16:
            int r0 = androidx.compose.ui.graphics.PathOperation.Union
            boolean r0 = m4128equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Union"
            goto L39
        L21:
            int r0 = androidx.compose.ui.graphics.PathOperation.Xor
            boolean r0 = m4128equalsimpl0(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.String r1 = "Xor"
            goto L39
        L2c:
            int r0 = androidx.compose.ui.graphics.PathOperation.ReverseDifference
            boolean r1 = m4128equalsimpl0(r1, r0)
            if (r1 == 0) goto L37
            java.lang.String r1 = "ReverseDifference"
            goto L39
        L37:
            java.lang.String r1 = "Unknown"
        L39:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m4127equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m4129hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m4130toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m4131unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
