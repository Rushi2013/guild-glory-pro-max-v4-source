package androidx.compose.material3;
/* compiled from: TimePicker.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\u001d\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u009c\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020$2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010,\u001a\u00020-H\u0016J\u001d\u0010.\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b/\u0010&J\u001d\u00100\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b1\u0010&J\u001d\u00102\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b3\u0010&J\u001d\u00104\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b5\u0010&R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0018\u0010\u0013R\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0019\u0010\u0013R\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001a\u0010\u0013R\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\r\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u000f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b \u0010\u0013R\u0019\u0010\u0010\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b!\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00066"}, d2 = {"Landroidx/compose/material3/TimePickerColors;", "", "clockDialColor", "Landroidx/compose/ui/graphics/Color;", "selectorColor", "containerColor", "periodSelectorBorderColor", "clockDialSelectedContentColor", "clockDialUnselectedContentColor", "periodSelectorSelectedContainerColor", "periodSelectorUnselectedContainerColor", "periodSelectorSelectedContentColor", "periodSelectorUnselectedContentColor", "timeSelectorSelectedContainerColor", "timeSelectorUnselectedContainerColor", "timeSelectorSelectedContentColor", "timeSelectorUnselectedContentColor", "(JJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getClockDialColor-0d7_KjU", "()J", "J", "getClockDialSelectedContentColor-0d7_KjU", "getClockDialUnselectedContentColor-0d7_KjU", "getContainerColor-0d7_KjU", "getPeriodSelectorBorderColor-0d7_KjU", "getPeriodSelectorSelectedContainerColor-0d7_KjU", "getPeriodSelectorSelectedContentColor-0d7_KjU", "getPeriodSelectorUnselectedContainerColor-0d7_KjU", "getPeriodSelectorUnselectedContentColor-0d7_KjU", "getSelectorColor-0d7_KjU", "getTimeSelectorSelectedContainerColor-0d7_KjU", "getTimeSelectorSelectedContentColor-0d7_KjU", "getTimeSelectorUnselectedContainerColor-0d7_KjU", "getTimeSelectorUnselectedContentColor-0d7_KjU", "clockDialContentColor", "selected", "", "clockDialContentColor-vNxB06k$material3_release", "(Z)J", "copy", "copy-dVHXu7A", "(JJJJJJJJJJJJJJ)Landroidx/compose/material3/TimePickerColors;", "equals", "other", "hashCode", "", "periodSelectorContainerColor", "periodSelectorContainerColor-vNxB06k$material3_release", "periodSelectorContentColor", "periodSelectorContentColor-vNxB06k$material3_release", "timeSelectorContainerColor", "timeSelectorContainerColor-vNxB06k$material3_release", "timeSelectorContentColor", "timeSelectorContentColor-vNxB06k$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TimePickerColors {
    public static final int $stable = 0;
    private final long clockDialColor;
    private final long clockDialSelectedContentColor;
    private final long clockDialUnselectedContentColor;
    private final long containerColor;
    private final long periodSelectorBorderColor;
    private final long periodSelectorSelectedContainerColor;
    private final long periodSelectorSelectedContentColor;
    private final long periodSelectorUnselectedContainerColor;
    private final long periodSelectorUnselectedContentColor;
    private final long selectorColor;
    private final long timeSelectorSelectedContainerColor;
    private final long timeSelectorSelectedContentColor;
    private final long timeSelectorUnselectedContainerColor;
    private final long timeSelectorUnselectedContentColor;

    static {
            return
    }

    private TimePickerColors(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26, long r28, long r30) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.clockDialColor = r1
            r1 = r6
            r0.selectorColor = r1
            r1 = r8
            r0.containerColor = r1
            r1 = r10
            r0.periodSelectorBorderColor = r1
            r1 = r12
            r0.clockDialSelectedContentColor = r1
            r1 = r14
            r0.clockDialUnselectedContentColor = r1
            r1 = r16
            r0.periodSelectorSelectedContainerColor = r1
            r1 = r18
            r0.periodSelectorUnselectedContainerColor = r1
            r1 = r20
            r0.periodSelectorSelectedContentColor = r1
            r1 = r22
            r0.periodSelectorUnselectedContentColor = r1
            r1 = r24
            r0.timeSelectorSelectedContainerColor = r1
            r1 = r26
            r0.timeSelectorUnselectedContainerColor = r1
            r1 = r28
            r0.timeSelectorSelectedContentColor = r1
            r1 = r30
            r0.timeSelectorUnselectedContentColor = r1
            return
    }

    public /* synthetic */ TimePickerColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, long r25, long r27, kotlin.jvm.internal.DefaultConstructorMarker r29) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27)
            return
    }

    /* renamed from: copy-dVHXu7A$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.TimePickerColors m2376copydVHXu7A$default(androidx.compose.material3.TimePickerColors r16, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, long r37, long r39, long r41, long r43, int r45, java.lang.Object r46) {
            r0 = r16
            r1 = r45
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.containerColor
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.selectorColor
            goto L16
        L14:
            r4 = r19
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.containerColor
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            long r8 = r0.periodSelectorBorderColor
            goto L28
        L26:
            r8 = r23
        L28:
            r10 = r1 & 16
            if (r10 == 0) goto L2f
            long r10 = r0.clockDialSelectedContentColor
            goto L31
        L2f:
            r10 = r25
        L31:
            r12 = r1 & 32
            if (r12 == 0) goto L38
            long r12 = r0.clockDialUnselectedContentColor
            goto L3a
        L38:
            r12 = r27
        L3a:
            r14 = r1 & 64
            if (r14 == 0) goto L41
            long r14 = r0.periodSelectorSelectedContainerColor
            goto L43
        L41:
            r14 = r29
        L43:
            r29 = r14
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4c
            long r14 = r0.periodSelectorUnselectedContainerColor
            goto L4e
        L4c:
            r14 = r31
        L4e:
            r31 = r14
            r14 = r1 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L57
            long r14 = r0.periodSelectorSelectedContentColor
            goto L59
        L57:
            r14 = r33
        L59:
            r33 = r14
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L62
            long r14 = r0.periodSelectorUnselectedContentColor
            goto L64
        L62:
            r14 = r35
        L64:
            r35 = r14
            r14 = r1 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L6d
            long r14 = r0.timeSelectorSelectedContainerColor
            goto L6f
        L6d:
            r14 = r37
        L6f:
            r37 = r14
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L78
            long r14 = r0.timeSelectorUnselectedContainerColor
            goto L7a
        L78:
            r14 = r39
        L7a:
            r39 = r14
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L83
            long r14 = r0.timeSelectorSelectedContentColor
            goto L85
        L83:
            r14 = r41
        L85:
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            r41 = r14
            if (r1 == 0) goto L8e
            long r14 = r0.timeSelectorUnselectedContentColor
            goto L90
        L8e:
            r14 = r43
        L90:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r25 = r10
            r27 = r12
            r43 = r14
            androidx.compose.material3.TimePickerColors r0 = r16.m2378copydVHXu7A(r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43)
            return r0
    }

    /* renamed from: clockDialContentColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m2377clockDialContentColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.clockDialSelectedContentColor
            goto L7
        L5:
            long r0 = r2.clockDialUnselectedContentColor
        L7:
            return r0
    }

    /* renamed from: copy-dVHXu7A  reason: not valid java name */
    public final androidx.compose.material3.TimePickerColors m2378copydVHXu7A(long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, long r58, long r60, long r62) {
            r35 = this;
            r0 = r35
            r1 = 16
            int r3 = (r36 > r1 ? 1 : (r36 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r36
            goto Le
        Lb:
            long r3 = r0.clockDialColor
            r6 = r3
        Le:
            int r3 = (r38 > r1 ? 1 : (r38 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r38
            goto L18
        L15:
            long r3 = r0.selectorColor
            r8 = r3
        L18:
            int r3 = (r40 > r1 ? 1 : (r40 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r40
            goto L22
        L1f:
            long r3 = r0.containerColor
            r10 = r3
        L22:
            int r3 = (r42 > r1 ? 1 : (r42 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r42
            goto L2c
        L29:
            long r3 = r0.periodSelectorBorderColor
            r12 = r3
        L2c:
            int r3 = (r44 > r1 ? 1 : (r44 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r44
            goto L36
        L33:
            long r3 = r0.clockDialSelectedContentColor
            r14 = r3
        L36:
            int r3 = (r46 > r1 ? 1 : (r46 == r1 ? 0 : -1))
            if (r3 == 0) goto L3d
            r16 = r46
            goto L41
        L3d:
            long r3 = r0.clockDialUnselectedContentColor
            r16 = r3
        L41:
            int r3 = (r48 > r1 ? 1 : (r48 == r1 ? 0 : -1))
            if (r3 == 0) goto L48
            r18 = r48
            goto L4c
        L48:
            long r3 = r0.periodSelectorSelectedContainerColor
            r18 = r3
        L4c:
            int r3 = (r50 > r1 ? 1 : (r50 == r1 ? 0 : -1))
            if (r3 == 0) goto L53
            r20 = r50
            goto L57
        L53:
            long r3 = r0.periodSelectorUnselectedContainerColor
            r20 = r3
        L57:
            int r3 = (r52 > r1 ? 1 : (r52 == r1 ? 0 : -1))
            if (r3 == 0) goto L5e
            r22 = r52
            goto L62
        L5e:
            long r3 = r0.periodSelectorSelectedContentColor
            r22 = r3
        L62:
            int r3 = (r54 > r1 ? 1 : (r54 == r1 ? 0 : -1))
            if (r3 == 0) goto L69
            r24 = r54
            goto L6d
        L69:
            long r3 = r0.periodSelectorUnselectedContentColor
            r24 = r3
        L6d:
            int r3 = (r56 > r1 ? 1 : (r56 == r1 ? 0 : -1))
            if (r3 == 0) goto L74
            r26 = r56
            goto L78
        L74:
            long r3 = r0.timeSelectorSelectedContainerColor
            r26 = r3
        L78:
            int r3 = (r58 > r1 ? 1 : (r58 == r1 ? 0 : -1))
            if (r3 == 0) goto L7f
            r28 = r58
            goto L83
        L7f:
            long r3 = r0.timeSelectorUnselectedContainerColor
            r28 = r3
        L83:
            int r3 = (r60 > r1 ? 1 : (r60 == r1 ? 0 : -1))
            if (r3 == 0) goto L8a
            r30 = r60
            goto L8e
        L8a:
            long r3 = r0.timeSelectorSelectedContentColor
            r30 = r3
        L8e:
            int r1 = (r62 > r1 ? 1 : (r62 == r1 ? 0 : -1))
            if (r1 == 0) goto L95
            r32 = r62
            goto L99
        L95:
            long r1 = r0.timeSelectorUnselectedContentColor
            r32 = r1
        L99:
            androidx.compose.material3.TimePickerColors r1 = new androidx.compose.material3.TimePickerColors
            r5 = r1
            r34 = 0
            r5.<init>(r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34)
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
            androidx.compose.material3.TimePickerColors r7 = (androidx.compose.material3.TimePickerColors) r7
            long r2 = r6.clockDialColor
            long r4 = r7.clockDialColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L20
            return r1
        L20:
            long r2 = r6.selectorColor
            long r4 = r7.selectorColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L2b
            return r1
        L2b:
            long r2 = r6.containerColor
            long r4 = r7.containerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L36
            return r1
        L36:
            long r2 = r6.periodSelectorBorderColor
            long r4 = r7.periodSelectorBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L41
            return r1
        L41:
            long r2 = r6.periodSelectorSelectedContainerColor
            long r4 = r7.periodSelectorSelectedContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L4c
            return r1
        L4c:
            long r2 = r6.periodSelectorUnselectedContainerColor
            long r4 = r7.periodSelectorUnselectedContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L57
            return r1
        L57:
            long r2 = r6.periodSelectorSelectedContentColor
            long r4 = r7.periodSelectorSelectedContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L62
            return r1
        L62:
            long r2 = r6.periodSelectorUnselectedContentColor
            long r4 = r7.periodSelectorUnselectedContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L6d
            return r1
        L6d:
            long r2 = r6.timeSelectorSelectedContainerColor
            long r4 = r7.timeSelectorSelectedContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L78
            return r1
        L78:
            long r2 = r6.timeSelectorUnselectedContainerColor
            long r4 = r7.timeSelectorUnselectedContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L83
            return r1
        L83:
            long r2 = r6.timeSelectorSelectedContentColor
            long r4 = r7.timeSelectorSelectedContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L8e
            return r1
        L8e:
            long r2 = r6.timeSelectorUnselectedContentColor
            long r4 = r7.timeSelectorUnselectedContentColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L99
            return r1
        L99:
            return r0
    }

    /* renamed from: getClockDialColor-0d7_KjU  reason: not valid java name */
    public final long m2379getClockDialColor0d7_KjU() {
            r2 = this;
            long r0 = r2.clockDialColor
            return r0
    }

    /* renamed from: getClockDialSelectedContentColor-0d7_KjU  reason: not valid java name */
    public final long m2380getClockDialSelectedContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.clockDialSelectedContentColor
            return r0
    }

    /* renamed from: getClockDialUnselectedContentColor-0d7_KjU  reason: not valid java name */
    public final long m2381getClockDialUnselectedContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.clockDialUnselectedContentColor
            return r0
    }

    /* renamed from: getContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2382getContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.containerColor
            return r0
    }

    /* renamed from: getPeriodSelectorBorderColor-0d7_KjU  reason: not valid java name */
    public final long m2383getPeriodSelectorBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.periodSelectorBorderColor
            return r0
    }

    /* renamed from: getPeriodSelectorSelectedContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2384getPeriodSelectorSelectedContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.periodSelectorSelectedContainerColor
            return r0
    }

    /* renamed from: getPeriodSelectorSelectedContentColor-0d7_KjU  reason: not valid java name */
    public final long m2385getPeriodSelectorSelectedContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.periodSelectorSelectedContentColor
            return r0
    }

    /* renamed from: getPeriodSelectorUnselectedContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2386getPeriodSelectorUnselectedContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.periodSelectorUnselectedContainerColor
            return r0
    }

    /* renamed from: getPeriodSelectorUnselectedContentColor-0d7_KjU  reason: not valid java name */
    public final long m2387getPeriodSelectorUnselectedContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.periodSelectorUnselectedContentColor
            return r0
    }

    /* renamed from: getSelectorColor-0d7_KjU  reason: not valid java name */
    public final long m2388getSelectorColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectorColor
            return r0
    }

    /* renamed from: getTimeSelectorSelectedContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2389getTimeSelectorSelectedContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.timeSelectorSelectedContainerColor
            return r0
    }

    /* renamed from: getTimeSelectorSelectedContentColor-0d7_KjU  reason: not valid java name */
    public final long m2390getTimeSelectorSelectedContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.timeSelectorSelectedContentColor
            return r0
    }

    /* renamed from: getTimeSelectorUnselectedContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2391getTimeSelectorUnselectedContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.timeSelectorUnselectedContainerColor
            return r0
    }

    /* renamed from: getTimeSelectorUnselectedContentColor-0d7_KjU  reason: not valid java name */
    public final long m2392getTimeSelectorUnselectedContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.timeSelectorUnselectedContentColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.clockDialColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.selectorColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.containerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.periodSelectorBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.periodSelectorSelectedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.periodSelectorUnselectedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.periodSelectorSelectedContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.periodSelectorUnselectedContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.timeSelectorSelectedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.timeSelectorUnselectedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.timeSelectorSelectedContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.timeSelectorUnselectedContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    /* renamed from: periodSelectorContainerColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m2393periodSelectorContainerColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.periodSelectorSelectedContainerColor
            goto L7
        L5:
            long r0 = r2.periodSelectorUnselectedContainerColor
        L7:
            return r0
    }

    /* renamed from: periodSelectorContentColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m2394periodSelectorContentColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.periodSelectorSelectedContentColor
            goto L7
        L5:
            long r0 = r2.periodSelectorUnselectedContentColor
        L7:
            return r0
    }

    /* renamed from: timeSelectorContainerColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m2395timeSelectorContainerColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.timeSelectorSelectedContainerColor
            goto L7
        L5:
            long r0 = r2.timeSelectorUnselectedContainerColor
        L7:
            return r0
    }

    /* renamed from: timeSelectorContentColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m2396timeSelectorContentColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.timeSelectorSelectedContentColor
            goto L7
        L5:
            long r0 = r2.timeSelectorUnselectedContentColor
        L7:
            return r0
    }
}
