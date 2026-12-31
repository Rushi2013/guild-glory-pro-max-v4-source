package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081@\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\rB\u0011\b\u0002\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000fJ;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0011J\u0015\u0010 \u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b$\u0010\"J\u0013\u0010%\u001a\u00020\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010\u000fJ\u001b\u0010'\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010\rJ\u0010\u0010)\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,R\u0012\u0010\u0006\u001a\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0005\u001a\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0011R\u0012\u0010\u0004\u001a\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0012\u0010\u0002\u001a\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u000e\u001a\u00020\nX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0015\u0088\u0001\u000e\u0092\u0001\u00020\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, d2 = {"Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "", "mainAxisMin", "", "mainAxisMax", "crossAxisMin", "crossAxisMax", "constructor-impl", "(IIII)J", "c", "Landroidx/compose/ui/unit/Constraints;", "orientation", "Landroidx/compose/foundation/layout/LayoutOrientation;", "(JLandroidx/compose/foundation/layout/LayoutOrientation;)J", "value", "(J)J", "getCrossAxisMax-impl", "(J)I", "getCrossAxisMin-impl", "getMainAxisMax-impl", "getMainAxisMin-impl", "J", "copy", "copy-yUG9Ft0", "(JIIII)J", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "maxHeight", "maxHeight-impl", "(JLandroidx/compose/foundation/layout/LayoutOrientation;)I", "maxWidth", "maxWidth-impl", "stretchCrossAxis", "stretchCrossAxis-q4ezo7Y", "toBoxConstraints", "toBoxConstraints-OenEA2s", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OrientationIndependentConstraints {
    private final long value;

    private /* synthetic */ OrientationIndependentConstraints(long r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.foundation.layout.OrientationIndependentConstraints m647boximpl(long r1) {
            androidx.compose.foundation.layout.OrientationIndependentConstraints r0 = new androidx.compose.foundation.layout.OrientationIndependentConstraints
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m648constructorimpl(int r0, int r1, int r2, int r3) {
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r0, r1, r2, r3)
            long r0 = m649constructorimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static long m649constructorimpl(long r0) {
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m650constructorimpl(long r4, androidx.compose.foundation.layout.LayoutOrientation r6) {
            androidx.compose.foundation.layout.LayoutOrientation r0 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            if (r6 != r0) goto L9
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r4)
            goto Ld
        L9:
            int r0 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r4)
        Ld:
            androidx.compose.foundation.layout.LayoutOrientation r1 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            if (r6 != r1) goto L16
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
            goto L1a
        L16:
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
        L1a:
            androidx.compose.foundation.layout.LayoutOrientation r2 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            if (r6 != r2) goto L23
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r4)
            goto L27
        L23:
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r4)
        L27:
            androidx.compose.foundation.layout.LayoutOrientation r3 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            if (r6 != r3) goto L30
            int r4 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            goto L34
        L30:
            int r4 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
        L34:
            long r4 = m648constructorimpl(r0, r1, r2, r4)
            return r4
    }

    /* renamed from: copy-yUG9Ft0  reason: not valid java name */
    public static final long m651copyyUG9Ft0(long r0, int r2, int r3, int r4, int r5) {
            long r0 = m648constructorimpl(r2, r3, r4, r5)
            return r0
    }

    /* renamed from: copy-yUG9Ft0$default  reason: not valid java name */
    public static /* synthetic */ long m652copyyUG9Ft0$default(long r6, int r8, int r9, int r10, int r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L8
            int r8 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r6)
        L8:
            r2 = r8
            r8 = r12 & 2
            if (r8 == 0) goto L11
            int r9 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r6)
        L11:
            r3 = r9
            r8 = r12 & 4
            if (r8 == 0) goto L1a
            int r10 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r6)
        L1a:
            r4 = r10
            r8 = r12 & 8
            if (r8 == 0) goto L23
            int r11 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r6)
        L23:
            r5 = r11
            r0 = r6
            long r6 = m651copyyUG9Ft0(r0, r2, r3, r4, r5)
            return r6
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m653equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.foundation.layout.OrientationIndependentConstraints
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.layout.OrientationIndependentConstraints r6 = (androidx.compose.foundation.layout.OrientationIndependentConstraints) r6
            long r2 = r6.m665unboximpl()
            boolean r4 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r4, r2)
            if (r4 != 0) goto L13
            return r1
        L13:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m654equalsimpl0(long r0, long r2) {
            boolean r0 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r0, r2)
            return r0
    }

    /* renamed from: getCrossAxisMax-impl  reason: not valid java name */
    public static final int m655getCrossAxisMaximpl(long r0) {
            int r0 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r0)
            return r0
    }

    /* renamed from: getCrossAxisMin-impl  reason: not valid java name */
    public static final int m656getCrossAxisMinimpl(long r0) {
            int r0 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r0)
            return r0
    }

    /* renamed from: getMainAxisMax-impl  reason: not valid java name */
    public static final int m657getMainAxisMaximpl(long r0) {
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r0)
            return r0
    }

    /* renamed from: getMainAxisMin-impl  reason: not valid java name */
    public static final int m658getMainAxisMinimpl(long r0) {
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r0)
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m659hashCodeimpl(long r0) {
            int r0 = androidx.compose.ui.unit.Constraints.m6255hashCodeimpl(r0)
            return r0
    }

    /* renamed from: maxHeight-impl  reason: not valid java name */
    public static final int m660maxHeightimpl(long r1, androidx.compose.foundation.layout.LayoutOrientation r3) {
            androidx.compose.foundation.layout.LayoutOrientation r0 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            if (r3 != r0) goto L9
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r1)
            goto Ld
        L9:
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r1)
        Ld:
            return r1
    }

    /* renamed from: maxWidth-impl  reason: not valid java name */
    public static final int m661maxWidthimpl(long r1, androidx.compose.foundation.layout.LayoutOrientation r3) {
            androidx.compose.foundation.layout.LayoutOrientation r0 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            if (r3 != r0) goto L9
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r1)
            goto Ld
        L9:
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r1)
        Ld:
            return r1
    }

    /* renamed from: stretchCrossAxis-q4ezo7Y  reason: not valid java name */
    public static final long m662stretchCrossAxisq4ezo7Y(long r4) {
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r4)
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r4)
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == r3) goto L16
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            goto L1a
        L16:
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r4)
        L1a:
            int r4 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r4)
            long r4 = m648constructorimpl(r0, r1, r2, r4)
            return r4
    }

    /* renamed from: toBoxConstraints-OenEA2s  reason: not valid java name */
    public static final long m663toBoxConstraintsOenEA2s(long r2, androidx.compose.foundation.layout.LayoutOrientation r4) {
            androidx.compose.foundation.layout.LayoutOrientation r0 = androidx.compose.foundation.layout.LayoutOrientation.Horizontal
            if (r4 != r0) goto L19
            int r4 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r2)
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r2)
            int r1 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r2)
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r2)
            long r2 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r4, r0, r1, r2)
            goto L2d
        L19:
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r2)
            int r0 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r2)
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r2)
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r2)
            long r2 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r4, r0, r1, r2)
        L2d:
            return r2
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m664toStringimpl(long r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OrientationIndependentConstraints(value="
            r0.<init>(r1)
            java.lang.String r2 = androidx.compose.ui.unit.Constraints.m6257toStringimpl(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r3 = 41
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.value
            boolean r3 = m653equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.value
            int r0 = m659hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.value
            java.lang.String r0 = m664toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m665unboximpl() {
            r2 = this;
            long r0 = r2.value
            return r0
    }
}
