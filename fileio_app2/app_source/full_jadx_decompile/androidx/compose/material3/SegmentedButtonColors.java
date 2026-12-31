package androidx.compose.material3;
/* compiled from: SegmentedButton.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ%\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b%\u0010#J%\u0010&\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010'\u001a\u00020 H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010#J\u0088\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0013\u0010,\u001a\u00020 2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010.\u001a\u00020/H\u0016R\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0019\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\r\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001d\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00060"}, d2 = {"Landroidx/compose/material3/SegmentedButtonColors;", "", "activeContainerColor", "Landroidx/compose/ui/graphics/Color;", "activeContentColor", "activeBorderColor", "inactiveContainerColor", "inactiveContentColor", "inactiveBorderColor", "disabledActiveContainerColor", "disabledActiveContentColor", "disabledActiveBorderColor", "disabledInactiveContainerColor", "disabledInactiveContentColor", "disabledInactiveBorderColor", "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getActiveBorderColor-0d7_KjU", "()J", "J", "getActiveContainerColor-0d7_KjU", "getActiveContentColor-0d7_KjU", "getDisabledActiveBorderColor-0d7_KjU", "getDisabledActiveContainerColor-0d7_KjU", "getDisabledActiveContentColor-0d7_KjU", "getDisabledInactiveBorderColor-0d7_KjU", "getDisabledInactiveContainerColor-0d7_KjU", "getDisabledInactiveContentColor-0d7_KjU", "getInactiveBorderColor-0d7_KjU", "getInactiveContainerColor-0d7_KjU", "getInactiveContentColor-0d7_KjU", "borderColor", "enabled", "", "active", "borderColor-WaAFU9c$material3_release", "(ZZ)J", "containerColor", "containerColor-WaAFU9c$material3_release", "contentColor", "checked", "contentColor-WaAFU9c$material3_release", "copy", "copy-2qZNXz8", "(JJJJJJJJJJJJ)Landroidx/compose/material3/SegmentedButtonColors;", "equals", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SegmentedButtonColors {
    public static final int $stable = 0;
    private final long activeBorderColor;
    private final long activeContainerColor;
    private final long activeContentColor;
    private final long disabledActiveBorderColor;
    private final long disabledActiveContainerColor;
    private final long disabledActiveContentColor;
    private final long disabledInactiveBorderColor;
    private final long disabledInactiveContainerColor;
    private final long disabledInactiveContentColor;
    private final long inactiveBorderColor;
    private final long inactiveContainerColor;
    private final long inactiveContentColor;

    static {
            return
    }

    private SegmentedButtonColors(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.activeContainerColor = r1
            r1 = r6
            r0.activeContentColor = r1
            r1 = r8
            r0.activeBorderColor = r1
            r1 = r10
            r0.inactiveContainerColor = r1
            r1 = r12
            r0.inactiveContentColor = r1
            r1 = r14
            r0.inactiveBorderColor = r1
            r1 = r16
            r0.disabledActiveContainerColor = r1
            r1 = r18
            r0.disabledActiveContentColor = r1
            r1 = r20
            r0.disabledActiveBorderColor = r1
            r1 = r22
            r0.disabledInactiveContainerColor = r1
            r1 = r24
            r0.disabledInactiveContentColor = r1
            r1 = r26
            r0.disabledInactiveBorderColor = r1
            return
    }

    public /* synthetic */ SegmentedButtonColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, kotlin.jvm.internal.DefaultConstructorMarker r25) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23)
            return
    }

    /* renamed from: copy-2qZNXz8$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.SegmentedButtonColors m2113copy2qZNXz8$default(androidx.compose.material3.SegmentedButtonColors r16, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, long r37, long r39, int r41, java.lang.Object r42) {
            r0 = r16
            r1 = r41
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.activeContainerColor
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.activeContentColor
            goto L16
        L14:
            r4 = r19
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.activeBorderColor
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            long r8 = r0.inactiveContainerColor
            goto L28
        L26:
            r8 = r23
        L28:
            r10 = r1 & 16
            if (r10 == 0) goto L2f
            long r10 = r0.inactiveContentColor
            goto L31
        L2f:
            r10 = r25
        L31:
            r12 = r1 & 32
            if (r12 == 0) goto L38
            long r12 = r0.inactiveBorderColor
            goto L3a
        L38:
            r12 = r27
        L3a:
            r14 = r1 & 64
            if (r14 == 0) goto L41
            long r14 = r0.disabledActiveContainerColor
            goto L43
        L41:
            r14 = r29
        L43:
            r29 = r14
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4c
            long r14 = r0.disabledActiveContentColor
            goto L4e
        L4c:
            r14 = r31
        L4e:
            r31 = r14
            r14 = r1 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L57
            long r14 = r0.disabledActiveBorderColor
            goto L59
        L57:
            r14 = r33
        L59:
            r33 = r14
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L62
            long r14 = r0.disabledInactiveContainerColor
            goto L64
        L62:
            r14 = r35
        L64:
            r35 = r14
            r14 = r1 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L6d
            long r14 = r0.disabledInactiveContentColor
            goto L6f
        L6d:
            r14 = r37
        L6f:
            r1 = r1 & 2048(0x800, float:2.87E-42)
            r37 = r14
            if (r1 == 0) goto L78
            long r14 = r0.disabledInactiveBorderColor
            goto L7a
        L78:
            r14 = r39
        L7a:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r25 = r10
            r27 = r12
            r39 = r14
            androidx.compose.material3.SegmentedButtonColors r0 = r16.m2117copy2qZNXz8(r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39)
            return r0
    }

    /* renamed from: borderColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2114borderColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto L7
            if (r2 == 0) goto L7
            long r1 = r0.activeBorderColor
            goto L17
        L7:
            if (r1 == 0) goto Le
            if (r2 != 0) goto Le
            long r1 = r0.inactiveBorderColor
            goto L17
        Le:
            if (r1 != 0) goto L15
            if (r2 == 0) goto L15
            long r1 = r0.disabledActiveBorderColor
            goto L17
        L15:
            long r1 = r0.disabledInactiveBorderColor
        L17:
            return r1
    }

    /* renamed from: containerColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2115containerColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto L7
            if (r2 == 0) goto L7
            long r1 = r0.activeContainerColor
            goto L17
        L7:
            if (r1 == 0) goto Le
            if (r2 != 0) goto Le
            long r1 = r0.inactiveContainerColor
            goto L17
        Le:
            if (r1 != 0) goto L15
            if (r2 == 0) goto L15
            long r1 = r0.disabledActiveContainerColor
            goto L17
        L15:
            long r1 = r0.disabledInactiveContainerColor
        L17:
            return r1
    }

    /* renamed from: contentColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2116contentColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto L7
            if (r2 == 0) goto L7
            long r1 = r0.activeContentColor
            goto L17
        L7:
            if (r1 == 0) goto Le
            if (r2 != 0) goto Le
            long r1 = r0.inactiveContentColor
            goto L17
        Le:
            if (r1 != 0) goto L15
            if (r2 == 0) goto L15
            long r1 = r0.disabledActiveContentColor
            goto L17
        L15:
            long r1 = r0.disabledInactiveContentColor
        L17:
            return r1
    }

    /* renamed from: copy-2qZNXz8  reason: not valid java name */
    public final androidx.compose.material3.SegmentedButtonColors m2117copy2qZNXz8(long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54) {
            r31 = this;
            r0 = r31
            r1 = 16
            int r3 = (r32 > r1 ? 1 : (r32 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r32
            goto Le
        Lb:
            long r3 = r0.activeContainerColor
            r6 = r3
        Le:
            int r3 = (r34 > r1 ? 1 : (r34 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r34
            goto L18
        L15:
            long r3 = r0.activeContentColor
            r8 = r3
        L18:
            int r3 = (r36 > r1 ? 1 : (r36 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r36
            goto L22
        L1f:
            long r3 = r0.activeBorderColor
            r10 = r3
        L22:
            int r3 = (r38 > r1 ? 1 : (r38 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r38
            goto L2c
        L29:
            long r3 = r0.inactiveContainerColor
            r12 = r3
        L2c:
            int r3 = (r40 > r1 ? 1 : (r40 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r40
            goto L36
        L33:
            long r3 = r0.inactiveContentColor
            r14 = r3
        L36:
            int r3 = (r42 > r1 ? 1 : (r42 == r1 ? 0 : -1))
            if (r3 == 0) goto L3d
            r16 = r42
            goto L41
        L3d:
            long r3 = r0.inactiveBorderColor
            r16 = r3
        L41:
            int r3 = (r44 > r1 ? 1 : (r44 == r1 ? 0 : -1))
            if (r3 == 0) goto L48
            r18 = r44
            goto L4c
        L48:
            long r3 = r0.disabledActiveContainerColor
            r18 = r3
        L4c:
            int r3 = (r46 > r1 ? 1 : (r46 == r1 ? 0 : -1))
            if (r3 == 0) goto L53
            r20 = r46
            goto L57
        L53:
            long r3 = r0.disabledActiveContentColor
            r20 = r3
        L57:
            int r3 = (r48 > r1 ? 1 : (r48 == r1 ? 0 : -1))
            if (r3 == 0) goto L5e
            r22 = r48
            goto L62
        L5e:
            long r3 = r0.disabledActiveBorderColor
            r22 = r3
        L62:
            int r3 = (r50 > r1 ? 1 : (r50 == r1 ? 0 : -1))
            if (r3 == 0) goto L69
            r24 = r50
            goto L6d
        L69:
            long r3 = r0.disabledInactiveContainerColor
            r24 = r3
        L6d:
            int r3 = (r52 > r1 ? 1 : (r52 == r1 ? 0 : -1))
            if (r3 == 0) goto L74
            r26 = r52
            goto L78
        L74:
            long r3 = r0.disabledInactiveContentColor
            r26 = r3
        L78:
            int r1 = (r54 > r1 ? 1 : (r54 == r1 ? 0 : -1))
            if (r1 == 0) goto L7f
            r28 = r54
            goto L83
        L7f:
            long r1 = r0.disabledInactiveBorderColor
            r28 = r1
        L83:
            androidx.compose.material3.SegmentedButtonColors r1 = new androidx.compose.material3.SegmentedButtonColors
            r5 = r1
            r30 = 0
            r5.<init>(r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r6.getClass()
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L13
            return r1
        L13:
            androidx.compose.material3.SegmentedButtonColors r7 = (androidx.compose.material3.SegmentedButtonColors) r7
            long r2 = r6.activeBorderColor
            long r4 = r7.activeBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L20
            return r1
        L20:
            long r2 = r6.activeContentColor
            long r4 = r7.activeContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L2b
            return r1
        L2b:
            long r2 = r6.activeContainerColor
            long r4 = r7.activeContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L36
            return r1
        L36:
            long r2 = r6.inactiveBorderColor
            long r4 = r7.inactiveBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L41
            return r1
        L41:
            long r2 = r6.inactiveContentColor
            long r4 = r7.inactiveContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L4c
            return r1
        L4c:
            long r2 = r6.inactiveContainerColor
            long r4 = r7.inactiveContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L57
            return r1
        L57:
            long r2 = r6.disabledActiveBorderColor
            long r4 = r7.disabledActiveBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L62
            return r1
        L62:
            long r2 = r6.disabledActiveContentColor
            long r4 = r7.disabledActiveContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L6d
            return r1
        L6d:
            long r2 = r6.disabledActiveContainerColor
            long r4 = r7.disabledActiveContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L78
            return r1
        L78:
            long r2 = r6.disabledInactiveBorderColor
            long r4 = r7.disabledInactiveBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L83
            return r1
        L83:
            long r2 = r6.disabledInactiveContentColor
            long r4 = r7.disabledInactiveContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L8e
            return r1
        L8e:
            long r2 = r6.disabledInactiveContainerColor
            long r4 = r7.disabledInactiveContainerColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L99
            return r1
        L99:
            return r0
    }

    /* renamed from: getActiveBorderColor-0d7_KjU  reason: not valid java name */
    public final long m2118getActiveBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.activeBorderColor
            return r0
    }

    /* renamed from: getActiveContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2119getActiveContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.activeContainerColor
            return r0
    }

    /* renamed from: getActiveContentColor-0d7_KjU  reason: not valid java name */
    public final long m2120getActiveContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.activeContentColor
            return r0
    }

    /* renamed from: getDisabledActiveBorderColor-0d7_KjU  reason: not valid java name */
    public final long m2121getDisabledActiveBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledActiveBorderColor
            return r0
    }

    /* renamed from: getDisabledActiveContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2122getDisabledActiveContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledActiveContainerColor
            return r0
    }

    /* renamed from: getDisabledActiveContentColor-0d7_KjU  reason: not valid java name */
    public final long m2123getDisabledActiveContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledActiveContentColor
            return r0
    }

    /* renamed from: getDisabledInactiveBorderColor-0d7_KjU  reason: not valid java name */
    public final long m2124getDisabledInactiveBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledInactiveBorderColor
            return r0
    }

    /* renamed from: getDisabledInactiveContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2125getDisabledInactiveContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledInactiveContainerColor
            return r0
    }

    /* renamed from: getDisabledInactiveContentColor-0d7_KjU  reason: not valid java name */
    public final long m2126getDisabledInactiveContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledInactiveContentColor
            return r0
    }

    /* renamed from: getInactiveBorderColor-0d7_KjU  reason: not valid java name */
    public final long m2127getInactiveBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.inactiveBorderColor
            return r0
    }

    /* renamed from: getInactiveContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2128getInactiveContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.inactiveContainerColor
            return r0
    }

    /* renamed from: getInactiveContentColor-0d7_KjU  reason: not valid java name */
    public final long m2129getInactiveContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.inactiveContentColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.activeBorderColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.activeContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.activeContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.inactiveBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.inactiveContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.inactiveContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledActiveBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledActiveContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledActiveContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledInactiveBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledInactiveContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledInactiveContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }
}
