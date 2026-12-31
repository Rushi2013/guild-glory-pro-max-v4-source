package androidx.compose.foundation.text.input.internal;
/* compiled from: OffsetMappingCalculator.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0083@\u0018\u0000 +2\u00020\u0001:\u0001+B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013Jo\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00102K\u0010\u0018\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00150\u0019H\u0086\b¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\"\u0010\nJ-\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0006\u0092\u0001\u00020\u0007\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006,"}, d2 = {"Landroidx/compose/foundation/text/input/internal/OpArray;", "", "size", "", "constructor-impl", "(I)[I", "values", "", "([I)[I", "getSize-impl", "([I)I", "copyOf", "newSize", "copyOf-pSmdads", "([II)[I", "equals", "", "other", "equals-impl", "([ILjava/lang/Object;)Z", "forEach", "", "max", "reversed", "block", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "offset", "srcLen", "destLen", "forEach-impl", "([IIZLkotlin/jvm/functions/Function3;)V", "hashCode", "hashCode-impl", "set", "index", "set-impl", "([IIIII)V", "toString", "", "toString-impl", "([I)Ljava/lang/String;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class OpArray {
    private static final androidx.compose.foundation.text.input.internal.OpArray.Companion Companion = null;
    @java.lang.Deprecated
    public static final int ElementSize = 3;
    private final int[] values;

    /* compiled from: OffsetMappingCalculator.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/input/internal/OpArray$Companion;", "", "()V", "ElementSize", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Companion {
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
            androidx.compose.foundation.text.input.internal.OpArray$Companion r0 = new androidx.compose.foundation.text.input.internal.OpArray$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.OpArray.Companion = r0
            return
    }

    private /* synthetic */ OpArray(int[] r1) {
            r0 = this;
            r0.<init>()
            r0.values = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.OpArray m1181boximpl(int[] r1) {
            androidx.compose.foundation.text.input.internal.OpArray r0 = new androidx.compose.foundation.text.input.internal.OpArray
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int[] m1182constructorimpl(int r0) {
            int r0 = r0 * 3
            int[] r0 = new int[r0]
            int[] r0 = m1183constructorimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int[] m1183constructorimpl(int[] r0) {
            return r0
    }

    /* renamed from: copyOf-pSmdads  reason: not valid java name */
    public static final int[] m1184copyOfpSmdads(int[] r0, int r1) {
            int r1 = r1 * 3
            int[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int[] r0 = m1183constructorimpl(r0)
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m1185equalsimpl(int[] r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.foundation.text.input.internal.OpArray
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.text.input.internal.OpArray r3 = (androidx.compose.foundation.text.input.internal.OpArray) r3
            int[] r3 = r3.m1193unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m1186equalsimpl0(int[] r0, int[] r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: forEach-impl  reason: not valid java name */
    public static final void m1187forEachimpl(int[] r3, int r4, boolean r5, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r6) {
            if (r4 >= 0) goto L3
            return
        L3:
            if (r5 == 0) goto L28
            int r4 = r4 + (-1)
        L7:
            r5 = -1
            if (r5 >= r4) goto L49
            int r5 = r4 * 3
            r0 = r3[r5]
            int r1 = r5 + 1
            r1 = r3[r1]
            int r5 = r5 + 2
            r5 = r3[r5]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.invoke(r0, r1, r5)
            int r4 = r4 + (-1)
            goto L7
        L28:
            r5 = 0
        L29:
            if (r5 >= r4) goto L49
            int r0 = r5 * 3
            r1 = r3[r0]
            int r2 = r0 + 1
            r2 = r3[r2]
            int r0 = r0 + 2
            r0 = r3[r0]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.invoke(r1, r2, r0)
            int r5 = r5 + 1
            goto L29
        L49:
            return
    }

    /* renamed from: forEach-impl$default  reason: not valid java name */
    public static /* synthetic */ void m1188forEachimpl$default(int[] r1, int r2, boolean r3, kotlin.jvm.functions.Function3 r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            r6 = 0
            if (r5 == 0) goto L6
            r3 = r6
        L6:
            if (r2 >= 0) goto L9
            return
        L9:
            if (r3 == 0) goto L2e
            int r2 = r2 + (-1)
        Ld:
            r3 = -1
            if (r3 >= r2) goto L4e
            int r3 = r2 * 3
            r5 = r1[r3]
            int r6 = r3 + 1
            r6 = r1[r6]
            int r3 = r3 + 2
            r3 = r1[r3]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.invoke(r5, r6, r3)
            int r2 = r2 + (-1)
            goto Ld
        L2e:
            if (r6 >= r2) goto L4e
            int r3 = r6 * 3
            r5 = r1[r3]
            int r0 = r3 + 1
            r0 = r1[r0]
            int r3 = r3 + 2
            r3 = r1[r3]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.invoke(r5, r0, r3)
            int r6 = r6 + 1
            goto L2e
        L4e:
            return
    }

    /* renamed from: getSize-impl  reason: not valid java name */
    public static final int m1189getSizeimpl(int[] r0) {
            int r0 = r0.length
            int r0 = r0 / 3
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m1190hashCodeimpl(int[] r0) {
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    /* renamed from: set-impl  reason: not valid java name */
    public static final void m1191setimpl(int[] r0, int r1, int r2, int r3, int r4) {
            int r1 = r1 * 3
            r0[r1] = r2
            int r2 = r1 + 1
            r0[r2] = r3
            int r1 = r1 + 2
            r0[r1] = r4
            return
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m1192toStringimpl(int[] r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OpArray(values="
            r0.<init>(r1)
            java.lang.String r2 = java.util.Arrays.toString(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int[] r0 = r1.values
            boolean r2 = m1185equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int[] r0 = r1.values
            int r0 = m1190hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int[] r0 = r1.values
            java.lang.String r0 = m1192toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int[] m1193unboximpl() {
            r1 = this;
            int[] r0 = r1.values
            return r0
    }
}
