package androidx.compose.foundation.text.input.internal;
/* compiled from: OffsetMappingCalculator.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J%\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0011J=\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007R\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "", "()V", "ops", "Landroidx/compose/foundation/text/input/internal/OpArray;", "[I", "opsSize", "", "map", "Landroidx/compose/ui/text/TextRange;", "offset", "fromSource", "", "map-fzxv0v0", "(IZ)J", "mapFromDest", "mapFromDest--jx7JFs", "(I)J", "mapFromSource", "mapFromSource--jx7JFs", "mapStep", "opOffset", "untransformedLen", "transformedLen", "mapStep-C6u-MEY", "(IIIIZ)J", "recordEditOperation", "", "sourceStart", "sourceEnd", "newLength", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OffsetMappingCalculator {
    public static final int $stable = 8;
    private int[] ops;
    private int opsSize;

    static {
            return
    }

    public OffsetMappingCalculator() {
            r1 = this;
            r1.<init>()
            r0 = 10
            int[] r0 = androidx.compose.foundation.text.input.internal.OpArray.m1182constructorimpl(r0)
            r1.ops = r0
            return
    }

    /* renamed from: map-fzxv0v0  reason: not valid java name */
    private final long m1177mapfzxv0v0(int r13, boolean r14) {
            r12 = this;
            int[] r0 = r12.ops
            int r1 = r12.opsSize
            if (r1 < 0) goto L90
            if (r14 != 0) goto L4d
            int r1 = r1 + (-1)
            r3 = r13
        Lb:
            r2 = -1
            if (r2 >= r1) goto L4a
            int r2 = r1 * 3
            r8 = r0[r2]
            int r4 = r2 + 1
            r9 = r0[r4]
            int r2 = r2 + 2
            r10 = r0[r2]
            r2 = r12
            r4 = r8
            r5 = r9
            r6 = r10
            r7 = r14
            long r2 = r2.m1178mapStepC6uMEY(r3, r4, r5, r6, r7)
            r4 = r12
            r5 = r13
            r6 = r8
            r7 = r9
            r8 = r10
            r9 = r14
            long r4 = r4.m1178mapStepC6uMEY(r5, r6, r7, r8, r9)
            int r13 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            int r6 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r4)
            int r13 = java.lang.Math.min(r13, r6)
            int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            int r2 = java.lang.Math.max(r2, r3)
            int r1 = r1 + (-1)
            r3 = r13
            r13 = r2
            goto Lb
        L4a:
            r14 = r13
            r13 = r3
            goto L91
        L4d:
            r2 = 0
            r4 = r13
        L4f:
            if (r2 >= r1) goto L8d
            int r3 = r2 * 3
            r9 = r0[r3]
            int r5 = r3 + 1
            r10 = r0[r5]
            int r3 = r3 + 2
            r11 = r0[r3]
            r3 = r12
            r5 = r9
            r6 = r10
            r7 = r11
            r8 = r14
            long r3 = r3.m1178mapStepC6uMEY(r4, r5, r6, r7, r8)
            r5 = r12
            r6 = r13
            r7 = r9
            r8 = r10
            r9 = r11
            r10 = r14
            long r5 = r5.m1178mapStepC6uMEY(r6, r7, r8, r9, r10)
            int r13 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
            int r7 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
            int r13 = java.lang.Math.min(r13, r7)
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            int r4 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
            int r3 = java.lang.Math.max(r3, r4)
            int r2 = r2 + 1
            r4 = r13
            r13 = r3
            goto L4f
        L8d:
            r14 = r13
            r13 = r4
            goto L91
        L90:
            r14 = r13
        L91:
            long r13 = androidx.compose.ui.text.TextRangeKt.TextRange(r13, r14)
            return r13
    }

    /* renamed from: mapStep-C6u-MEY  reason: not valid java name */
    private final long m1178mapStepC6uMEY(int r2, int r3, int r4, int r5, boolean r6) {
            r1 = this;
            if (r6 == 0) goto L4
            r0 = r4
            goto L5
        L4:
            r0 = r5
        L5:
            if (r6 == 0) goto L8
            r4 = r5
        L8:
            if (r2 >= r3) goto Lf
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r2)
            goto L35
        Lf:
            if (r2 != r3) goto L1e
            if (r0 != 0) goto L19
            int r4 = r4 + r3
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r3, r4)
            goto L35
        L19:
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r3)
            goto L35
        L1e:
            int r5 = r3 + r0
            if (r2 >= r5) goto L2f
            if (r4 != 0) goto L29
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r3)
            goto L35
        L29:
            int r4 = r4 + r3
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r3, r4)
            goto L35
        L2f:
            int r2 = r2 - r0
            int r2 = r2 + r4
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r2)
        L35:
            return r2
    }

    /* renamed from: mapFromDest--jx7JFs  reason: not valid java name */
    public final long m1179mapFromDestjx7JFs(int r3) {
            r2 = this;
            r0 = 0
            long r0 = r2.m1177mapfzxv0v0(r3, r0)
            return r0
    }

    /* renamed from: mapFromSource--jx7JFs  reason: not valid java name */
    public final long m1180mapFromSourcejx7JFs(int r3) {
            r2 = this;
            r0 = 1
            long r0 = r2.m1177mapfzxv0v0(r3, r0)
            return r0
    }

    public final void recordEditOperation(int r5, int r6, int r7) {
            r4 = this;
            if (r7 < 0) goto L3c
            int r5 = java.lang.Math.min(r5, r6)
            int r6 = java.lang.Math.max(r5, r6)
            int r6 = r6 - r5
            r0 = 2
            if (r6 >= r0) goto L11
            if (r6 != r7) goto L11
            return
        L11:
            int r1 = r4.opsSize
            int r1 = r1 + 1
            int[] r2 = r4.ops
            int r2 = androidx.compose.foundation.text.input.internal.OpArray.m1189getSizeimpl(r2)
            if (r1 <= r2) goto L32
            int r2 = r1 * 2
            int[] r3 = r4.ops
            int r3 = androidx.compose.foundation.text.input.internal.OpArray.m1189getSizeimpl(r3)
            int r3 = r3 * r0
            int r0 = java.lang.Math.max(r2, r3)
            int[] r2 = r4.ops
            int[] r0 = androidx.compose.foundation.text.input.internal.OpArray.m1184copyOfpSmdads(r2, r0)
            r4.ops = r0
        L32:
            int[] r0 = r4.ops
            int r2 = r4.opsSize
            androidx.compose.foundation.text.input.internal.OpArray.m1191setimpl(r0, r2, r5, r6, r7)
            r4.opsSize = r1
            return
        L3c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Expected newLen to be ≥ 0, was "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }
}
