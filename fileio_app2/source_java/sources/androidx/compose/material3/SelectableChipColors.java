package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J%\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0092\u0001\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J%\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0016J%\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010\u0016J%\u0010!\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\t\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\f\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\n\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u000b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\r\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u000e\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u000f\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/material3/SelectableChipColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "leadingIconColor", "trailingIconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "(JJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "enabled", "", "selected", "containerColor-WaAFU9c$material3_release", "(ZZ)J", "copy", "copy-daRQuJA", "(JJJJJJJJJJJJJ)Landroidx/compose/material3/SelectableChipColors;", "equals", "other", "hashCode", "", "labelColor-WaAFU9c$material3_release", "leadingIconContentColor", "leadingIconContentColor-WaAFU9c$material3_release", "trailingIconContentColor", "trailingIconContentColor-WaAFU9c$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectableChipColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long disabledContainerColor;
    private final long disabledLabelColor;
    private final long disabledLeadingIconColor;
    private final long disabledSelectedContainerColor;
    private final long disabledTrailingIconColor;
    private final long labelColor;
    private final long leadingIconColor;
    private final long selectedContainerColor;
    private final long selectedLabelColor;
    private final long selectedLeadingIconColor;
    private final long selectedTrailingIconColor;
    private final long trailingIconColor;

    static {
            return
    }

    private SelectableChipColors(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26, long r28) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.containerColor = r1
            r1 = r6
            r0.labelColor = r1
            r1 = r8
            r0.leadingIconColor = r1
            r1 = r10
            r0.trailingIconColor = r1
            r1 = r12
            r0.disabledContainerColor = r1
            r1 = r14
            r0.disabledLabelColor = r1
            r1 = r16
            r0.disabledLeadingIconColor = r1
            r1 = r18
            r0.disabledTrailingIconColor = r1
            r1 = r20
            r0.selectedContainerColor = r1
            r1 = r22
            r0.disabledSelectedContainerColor = r1
            r1 = r24
            r0.selectedLabelColor = r1
            r1 = r26
            r0.selectedLeadingIconColor = r1
            r1 = r28
            r0.selectedTrailingIconColor = r1
            return
    }

    public /* synthetic */ SelectableChipColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, long r25, kotlin.jvm.internal.DefaultConstructorMarker r27) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25)
            return
    }

    /* renamed from: copy-daRQuJA$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.SelectableChipColors m2138copydaRQuJA$default(androidx.compose.material3.SelectableChipColors r16, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, long r37, long r39, long r41, int r43, java.lang.Object r44) {
            r0 = r16
            r1 = r43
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
            long r6 = r0.leadingIconColor
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            long r8 = r0.trailingIconColor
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
            long r14 = r0.disabledLeadingIconColor
            goto L43
        L41:
            r14 = r29
        L43:
            r29 = r14
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4c
            long r14 = r0.disabledTrailingIconColor
            goto L4e
        L4c:
            r14 = r31
        L4e:
            r31 = r14
            r14 = r1 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L57
            long r14 = r0.selectedContainerColor
            goto L59
        L57:
            r14 = r33
        L59:
            r33 = r14
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L62
            long r14 = r0.disabledSelectedContainerColor
            goto L64
        L62:
            r14 = r35
        L64:
            r35 = r14
            r14 = r1 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L6d
            long r14 = r0.selectedLabelColor
            goto L6f
        L6d:
            r14 = r37
        L6f:
            r37 = r14
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L78
            long r14 = r0.selectedLeadingIconColor
            goto L7a
        L78:
            r14 = r39
        L7a:
            r1 = r1 & 4096(0x1000, float:5.74E-42)
            r39 = r14
            if (r1 == 0) goto L83
            long r14 = r0.selectedTrailingIconColor
            goto L85
        L83:
            r14 = r41
        L85:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r25 = r10
            r27 = r12
            r41 = r14
            androidx.compose.material3.SelectableChipColors r0 = r16.m2140copydaRQuJA(r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41)
            return r0
    }

    /* renamed from: containerColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2139containerColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 != 0) goto La
            if (r2 == 0) goto L7
            long r1 = r0.disabledSelectedContainerColor
            goto L11
        L7:
            long r1 = r0.disabledContainerColor
            goto L11
        La:
            if (r2 != 0) goto Lf
            long r1 = r0.containerColor
            goto L11
        Lf:
            long r1 = r0.selectedContainerColor
        L11:
            return r1
    }

    /* renamed from: copy-daRQuJA  reason: not valid java name */
    public final androidx.compose.material3.SelectableChipColors m2140copydaRQuJA(long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, long r58) {
            r33 = this;
            r0 = r33
            r1 = 16
            int r3 = (r34 > r1 ? 1 : (r34 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r34
            goto Le
        Lb:
            long r3 = r0.containerColor
            r6 = r3
        Le:
            int r3 = (r36 > r1 ? 1 : (r36 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r36
            goto L18
        L15:
            long r3 = r0.labelColor
            r8 = r3
        L18:
            int r3 = (r38 > r1 ? 1 : (r38 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r38
            goto L22
        L1f:
            long r3 = r0.leadingIconColor
            r10 = r3
        L22:
            int r3 = (r40 > r1 ? 1 : (r40 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r40
            goto L2c
        L29:
            long r3 = r0.trailingIconColor
            r12 = r3
        L2c:
            int r3 = (r42 > r1 ? 1 : (r42 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r42
            goto L36
        L33:
            long r3 = r0.disabledContainerColor
            r14 = r3
        L36:
            int r3 = (r44 > r1 ? 1 : (r44 == r1 ? 0 : -1))
            if (r3 == 0) goto L3d
            r16 = r44
            goto L41
        L3d:
            long r3 = r0.disabledLabelColor
            r16 = r3
        L41:
            int r3 = (r46 > r1 ? 1 : (r46 == r1 ? 0 : -1))
            if (r3 == 0) goto L48
            r18 = r46
            goto L4c
        L48:
            long r3 = r0.disabledLeadingIconColor
            r18 = r3
        L4c:
            int r3 = (r48 > r1 ? 1 : (r48 == r1 ? 0 : -1))
            if (r3 == 0) goto L53
            r20 = r48
            goto L57
        L53:
            long r3 = r0.disabledTrailingIconColor
            r20 = r3
        L57:
            int r3 = (r50 > r1 ? 1 : (r50 == r1 ? 0 : -1))
            if (r3 == 0) goto L5e
            r22 = r50
            goto L62
        L5e:
            long r3 = r0.selectedContainerColor
            r22 = r3
        L62:
            int r3 = (r52 > r1 ? 1 : (r52 == r1 ? 0 : -1))
            if (r3 == 0) goto L69
            r24 = r52
            goto L6d
        L69:
            long r3 = r0.disabledSelectedContainerColor
            r24 = r3
        L6d:
            int r3 = (r54 > r1 ? 1 : (r54 == r1 ? 0 : -1))
            if (r3 == 0) goto L74
            r26 = r54
            goto L78
        L74:
            long r3 = r0.selectedLabelColor
            r26 = r3
        L78:
            int r3 = (r56 > r1 ? 1 : (r56 == r1 ? 0 : -1))
            if (r3 == 0) goto L7f
            r28 = r56
            goto L83
        L7f:
            long r3 = r0.selectedLeadingIconColor
            r28 = r3
        L83:
            int r1 = (r58 > r1 ? 1 : (r58 == r1 ? 0 : -1))
            if (r1 == 0) goto L8a
            r30 = r58
            goto L8e
        L8a:
            long r1 = r0.selectedTrailingIconColor
            r30 = r1
        L8e:
            androidx.compose.material3.SelectableChipColors r1 = new androidx.compose.material3.SelectableChipColors
            r5 = r1
            r32 = 0
            r5.<init>(r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L9f
            boolean r2 = r7 instanceof androidx.compose.material3.SelectableChipColors
            if (r2 != 0) goto Ld
            goto L9f
        Ld:
            long r2 = r6.containerColor
            androidx.compose.material3.SelectableChipColors r7 = (androidx.compose.material3.SelectableChipColors) r7
            long r4 = r7.containerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1a
            return r1
        L1a:
            long r2 = r6.labelColor
            long r4 = r7.labelColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L25
            return r1
        L25:
            long r2 = r6.leadingIconColor
            long r4 = r7.leadingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L30
            return r1
        L30:
            long r2 = r6.trailingIconColor
            long r4 = r7.trailingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L3b
            return r1
        L3b:
            long r2 = r6.disabledContainerColor
            long r4 = r7.disabledContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L46
            return r1
        L46:
            long r2 = r6.disabledLabelColor
            long r4 = r7.disabledLabelColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L51
            return r1
        L51:
            long r2 = r6.disabledLeadingIconColor
            long r4 = r7.disabledLeadingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L5c
            return r1
        L5c:
            long r2 = r6.disabledTrailingIconColor
            long r4 = r7.disabledTrailingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L67
            return r1
        L67:
            long r2 = r6.selectedContainerColor
            long r4 = r7.selectedContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L72
            return r1
        L72:
            long r2 = r6.disabledSelectedContainerColor
            long r4 = r7.disabledSelectedContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L7d
            return r1
        L7d:
            long r2 = r6.selectedLabelColor
            long r4 = r7.selectedLabelColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L88
            return r1
        L88:
            long r2 = r6.selectedLeadingIconColor
            long r4 = r7.selectedLeadingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L93
            return r1
        L93:
            long r2 = r6.selectedTrailingIconColor
            long r4 = r7.selectedTrailingIconColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L9e
            return r1
        L9e:
            return r0
        L9f:
            return r1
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
            long r1 = r3.leadingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.trailingIconColor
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
            long r1 = r3.disabledLeadingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledTrailingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledSelectedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedLabelColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedLeadingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedTrailingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    /* renamed from: labelColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2141labelColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledLabelColor
            goto Lc
        L5:
            if (r2 != 0) goto La
            long r1 = r0.labelColor
            goto Lc
        La:
            long r1 = r0.selectedLabelColor
        Lc:
            return r1
    }

    /* renamed from: leadingIconContentColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2142leadingIconContentColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledLeadingIconColor
            goto Lc
        L5:
            if (r2 != 0) goto La
            long r1 = r0.leadingIconColor
            goto Lc
        La:
            long r1 = r0.selectedLeadingIconColor
        Lc:
            return r1
    }

    /* renamed from: trailingIconContentColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2143trailingIconContentColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledTrailingIconColor
            goto Lc
        L5:
            if (r2 != 0) goto La
            long r1 = r0.trailingIconColor
            goto Lc
        La:
            long r1 = r0.selectedTrailingIconColor
        Lc:
            return r1
    }
}
