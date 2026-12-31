package androidx.compose.material3;
/* compiled from: ListItem.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0083@\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0000H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/ListItemType;", "", "lines", "", "constructor-impl", "(I)I", "compareTo", "other", "compareTo-yh95HIg", "(II)I", "equals", "", "", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ListItemType implements java.lang.Comparable<androidx.compose.material3.ListItemType> {
    public static final androidx.compose.material3.ListItemType.Companion Companion = null;
    private static final int OneLine = 0;
    private static final int ThreeLine = 0;
    private static final int TwoLine = 0;
    private final int lines;

    /* compiled from: ListItem.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0080\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/ListItemType$Companion;", "", "()V", "OneLine", "Landroidx/compose/material3/ListItemType;", "getOneLine-AlXitO8", "()I", "I", "ThreeLine", "getThreeLine-AlXitO8", "TwoLine", "getTwoLine-AlXitO8", "invoke", "hasOverline", "", "hasSupporting", "isSupportingMultiline", "invoke-Z-LSjz4$material3_release", "(ZZZ)I", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getOneLine-AlXitO8  reason: not valid java name */
        public final int m1893getOneLineAlXitO8() {
                r1 = this;
                int r0 = androidx.compose.material3.ListItemType.access$getOneLine$cp()
                return r0
        }

        /* renamed from: getThreeLine-AlXitO8  reason: not valid java name */
        public final int m1894getThreeLineAlXitO8() {
                r1 = this;
                int r0 = androidx.compose.material3.ListItemType.access$getThreeLine$cp()
                return r0
        }

        /* renamed from: getTwoLine-AlXitO8  reason: not valid java name */
        public final int m1895getTwoLineAlXitO8() {
                r1 = this;
                int r0 = androidx.compose.material3.ListItemType.access$getTwoLine$cp()
                return r0
        }

        /* renamed from: invoke-Z-LSjz4$material3_release  reason: not valid java name */
        public final int m1896invokeZLSjz4$material3_release(boolean r1, boolean r2, boolean r3) {
                r0 = this;
                if (r1 == 0) goto L4
                if (r2 != 0) goto L6
            L4:
                if (r3 == 0) goto Lb
            L6:
                int r1 = r0.m1894getThreeLineAlXitO8()
                goto L19
            Lb:
                if (r1 != 0) goto L15
                if (r2 == 0) goto L10
                goto L15
            L10:
                int r1 = r0.m1893getOneLineAlXitO8()
                goto L19
            L15:
                int r1 = r0.m1895getTwoLineAlXitO8()
            L19:
                return r1
        }
    }

    static {
            androidx.compose.material3.ListItemType$Companion r0 = new androidx.compose.material3.ListItemType$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.ListItemType.Companion = r0
            r0 = 1
            int r0 = m1886constructorimpl(r0)
            androidx.compose.material3.ListItemType.OneLine = r0
            r0 = 2
            int r0 = m1886constructorimpl(r0)
            androidx.compose.material3.ListItemType.TwoLine = r0
            r0 = 3
            int r0 = m1886constructorimpl(r0)
            androidx.compose.material3.ListItemType.ThreeLine = r0
            return
    }

    private /* synthetic */ ListItemType(int r1) {
            r0 = this;
            r0.<init>()
            r0.lines = r1
            return
    }

    public static final /* synthetic */ int access$getOneLine$cp() {
            int r0 = androidx.compose.material3.ListItemType.OneLine
            return r0
    }

    public static final /* synthetic */ int access$getThreeLine$cp() {
            int r0 = androidx.compose.material3.ListItemType.ThreeLine
            return r0
    }

    public static final /* synthetic */ int access$getTwoLine$cp() {
            int r0 = androidx.compose.material3.ListItemType.TwoLine
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.ListItemType m1884boximpl(int r1) {
            androidx.compose.material3.ListItemType r0 = new androidx.compose.material3.ListItemType
            r0.<init>(r1)
            return r0
    }

    /* renamed from: compareTo-yh95HIg  reason: not valid java name */
    public static int m1885compareToyh95HIg(int r0, int r1) {
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r0, r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m1886constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m1887equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.material3.ListItemType
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.material3.ListItemType r3 = (androidx.compose.material3.ListItemType) r3
            int r3 = r3.m1892unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m1888equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m1889hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m1890toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ListItemType(lines="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(androidx.compose.material3.ListItemType r1) {
            r0 = this;
            androidx.compose.material3.ListItemType r1 = (androidx.compose.material3.ListItemType) r1
            int r1 = r1.m1892unboximpl()
            int r1 = r0.m1891compareToyh95HIg(r1)
            return r1
    }

    /* renamed from: compareTo-yh95HIg  reason: not valid java name */
    public int m1891compareToyh95HIg(int r2) {
            r1 = this;
            int r0 = r1.lines
            int r2 = m1885compareToyh95HIg(r0, r2)
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.lines
            boolean r2 = m1887equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.lines
            int r0 = m1889hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.lines
            java.lang.String r0 = m1890toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m1892unboximpl() {
            r1 = this;
            int r0 = r1.lines
            return r0
    }
}
