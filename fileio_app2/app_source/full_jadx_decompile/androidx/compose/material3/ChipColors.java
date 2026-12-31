package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J`\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0019J\u001d\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0019J\u001d\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010\u0019R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0015\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Landroidx/compose/material3/ChipColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "leadingIconContentColor", "trailingIconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconContentColor", "disabledTrailingIconContentColor", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getContainerColor-0d7_KjU", "()J", "J", "getDisabledContainerColor-0d7_KjU", "getDisabledLabelColor-0d7_KjU", "getDisabledLeadingIconContentColor-0d7_KjU", "getDisabledTrailingIconContentColor-0d7_KjU", "getLabelColor-0d7_KjU", "getLeadingIconContentColor-0d7_KjU", "getTrailingIconContentColor-0d7_KjU", "enabled", "", "containerColor-vNxB06k$material3_release", "(Z)J", "copy", "copy-FD3wquc", "(JJJJJJJJ)Landroidx/compose/material3/ChipColors;", "equals", "other", "hashCode", "", "labelColor-vNxB06k$material3_release", "leadingIconContentColor-vNxB06k$material3_release", "trailingIconContentColor-vNxB06k$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ChipColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long disabledContainerColor;
    private final long disabledLabelColor;
    private final long disabledLeadingIconContentColor;
    private final long disabledTrailingIconContentColor;
    private final long labelColor;
    private final long leadingIconContentColor;
    private final long trailingIconContentColor;

    static {
            return
    }

    private ChipColors(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.containerColor = r1
            r1 = r6
            r0.labelColor = r1
            r1 = r8
            r0.leadingIconContentColor = r1
            r1 = r10
            r0.trailingIconContentColor = r1
            r1 = r12
            r0.disabledContainerColor = r1
            r1 = r14
            r0.disabledLabelColor = r1
            r1 = r16
            r0.disabledLeadingIconContentColor = r1
            r1 = r18
            r0.disabledTrailingIconContentColor = r1
            return
    }

    public /* synthetic */ ChipColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15)
            return
    }

    /* renamed from: copy-FD3wquc$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ChipColors m1533copyFD3wquc$default(androidx.compose.material3.ChipColors r16, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, int r33, java.lang.Object r34) {
            r0 = r16
            r1 = r33
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.containerColor
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.labelColor
            goto L16
        L14:
            r4 = r19
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.leadingIconContentColor
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            long r8 = r0.trailingIconContentColor
            goto L28
        L26:
            r8 = r23
        L28:
            r10 = r1 & 16
            if (r10 == 0) goto L2f
            long r10 = r0.disabledContainerColor
            goto L31
        L2f:
            r10 = r25
        L31:
            r12 = r1 & 32
            if (r12 == 0) goto L38
            long r12 = r0.disabledLabelColor
            goto L3a
        L38:
            r12 = r27
        L3a:
            r14 = r1 & 64
            if (r14 == 0) goto L41
            long r14 = r0.disabledLeadingIconContentColor
            goto L43
        L41:
            r14 = r29
        L43:
            r1 = r1 & 128(0x80, float:1.8E-43)
            r29 = r14
            if (r1 == 0) goto L4c
            long r14 = r0.disabledTrailingIconContentColor
            goto L4e
        L4c:
            r14 = r31
        L4e:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r25 = r10
            r27 = r12
            r31 = r14
            androidx.compose.material3.ChipColors r0 = r16.m1535copyFD3wquc(r17, r19, r21, r23, r25, r27, r29, r31)
            return r0
    }

    /* renamed from: containerColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m1534containerColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.containerColor
            goto L7
        L5:
            long r0 = r2.disabledContainerColor
        L7:
            return r0
    }

    /* renamed from: copy-FD3wquc  reason: not valid java name */
    public final androidx.compose.material3.ChipColors m1535copyFD3wquc(long r24, long r26, long r28, long r30, long r32, long r34, long r36, long r38) {
            r23 = this;
            r0 = r23
            r1 = 16
            int r3 = (r24 > r1 ? 1 : (r24 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r24
            goto Le
        Lb:
            long r3 = r0.containerColor
            r6 = r3
        Le:
            int r3 = (r26 > r1 ? 1 : (r26 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r26
            goto L18
        L15:
            long r3 = r0.labelColor
            r8 = r3
        L18:
            int r3 = (r28 > r1 ? 1 : (r28 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r28
            goto L22
        L1f:
            long r3 = r0.leadingIconContentColor
            r10 = r3
        L22:
            int r3 = (r30 > r1 ? 1 : (r30 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r30
            goto L2c
        L29:
            long r3 = r0.trailingIconContentColor
            r12 = r3
        L2c:
            int r3 = (r32 > r1 ? 1 : (r32 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r32
            goto L36
        L33:
            long r3 = r0.disabledContainerColor
            r14 = r3
        L36:
            int r3 = (r34 > r1 ? 1 : (r34 == r1 ? 0 : -1))
            if (r3 == 0) goto L3d
            r16 = r34
            goto L41
        L3d:
            long r3 = r0.disabledLabelColor
            r16 = r3
        L41:
            int r3 = (r36 > r1 ? 1 : (r36 == r1 ? 0 : -1))
            if (r3 == 0) goto L48
            r18 = r36
            goto L4c
        L48:
            long r3 = r0.disabledLeadingIconContentColor
            r18 = r3
        L4c:
            int r1 = (r38 > r1 ? 1 : (r38 == r1 ? 0 : -1))
            if (r1 == 0) goto L53
            r20 = r38
            goto L57
        L53:
            long r1 = r0.disabledTrailingIconContentColor
            r20 = r1
        L57:
            androidx.compose.material3.ChipColors r1 = new androidx.compose.material3.ChipColors
            r5 = r1
            r22 = 0
            r5.<init>(r6, r8, r10, r12, r14, r16, r18, r20, r22)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L67
            boolean r2 = r7 instanceof androidx.compose.material3.ChipColors
            if (r2 != 0) goto Lc
            goto L67
        Lc:
            long r2 = r6.containerColor
            androidx.compose.material3.ChipColors r7 = (androidx.compose.material3.ChipColors) r7
            long r4 = r7.containerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.labelColor
            long r4 = r7.labelColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.leadingIconContentColor
            long r4 = r7.leadingIconContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.trailingIconContentColor
            long r4 = r7.trailingIconContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.disabledContainerColor
            long r4 = r7.disabledContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L45
            return r1
        L45:
            long r2 = r6.disabledLabelColor
            long r4 = r7.disabledLabelColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L50
            return r1
        L50:
            long r2 = r6.disabledLeadingIconContentColor
            long r4 = r7.disabledLeadingIconContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L5b
            return r1
        L5b:
            long r2 = r6.disabledTrailingIconContentColor
            long r4 = r7.disabledTrailingIconContentColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L66
            return r1
        L66:
            return r0
        L67:
            return r1
    }

    /* renamed from: getContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1536getContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.containerColor
            return r0
    }

    /* renamed from: getDisabledContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1537getDisabledContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledContainerColor
            return r0
    }

    /* renamed from: getDisabledLabelColor-0d7_KjU  reason: not valid java name */
    public final long m1538getDisabledLabelColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledLabelColor
            return r0
    }

    /* renamed from: getDisabledLeadingIconContentColor-0d7_KjU  reason: not valid java name */
    public final long m1539getDisabledLeadingIconContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledLeadingIconContentColor
            return r0
    }

    /* renamed from: getDisabledTrailingIconContentColor-0d7_KjU  reason: not valid java name */
    public final long m1540getDisabledTrailingIconContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledTrailingIconContentColor
            return r0
    }

    /* renamed from: getLabelColor-0d7_KjU  reason: not valid java name */
    public final long m1541getLabelColor0d7_KjU() {
            r2 = this;
            long r0 = r2.labelColor
            return r0
    }

    /* renamed from: getLeadingIconContentColor-0d7_KjU  reason: not valid java name */
    public final long m1542getLeadingIconContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.leadingIconContentColor
            return r0
    }

    /* renamed from: getTrailingIconContentColor-0d7_KjU  reason: not valid java name */
    public final long m1543getTrailingIconContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.trailingIconContentColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.containerColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.labelColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.leadingIconContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.trailingIconContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledLabelColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledLeadingIconContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledTrailingIconContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    /* renamed from: labelColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m1544labelColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.labelColor
            goto L7
        L5:
            long r0 = r2.disabledLabelColor
        L7:
            return r0
    }

    /* renamed from: leadingIconContentColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m1545leadingIconContentColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.leadingIconContentColor
            goto L7
        L5:
            long r0 = r2.disabledLeadingIconContentColor
        L7:
            return r0
    }

    /* renamed from: trailingIconContentColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m1546trailingIconContentColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.trailingIconContentColor
            goto L7
        L5:
            long r0 = r2.disabledTrailingIconContentColor
        L7:
            return r0
    }
}
