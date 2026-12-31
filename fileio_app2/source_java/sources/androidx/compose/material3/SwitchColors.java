package androidx.compose.material3;
/* compiled from: Switch.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J%\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b*\u0010+J°\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\u00020(2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u00101\u001a\u000202H\u0016J%\u00103\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b4\u0010+J%\u00105\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b6\u0010+J%\u00107\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b8\u0010+R\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\r\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001b\u0010\u0015R\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001c\u0010\u0015R\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\u0011\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010\u0012\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u000f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b \u0010\u0015R\u0019\u0010\u0010\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b!\u0010\u0015R\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\"\u0010\u0015R\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b#\u0010\u0015R\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b$\u0010\u0015R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b%\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, d2 = {"Landroidx/compose/material3/SwitchColors;", "", "checkedThumbColor", "Landroidx/compose/ui/graphics/Color;", "checkedTrackColor", "checkedBorderColor", "checkedIconColor", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedBorderColor", "uncheckedIconColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledCheckedBorderColor", "disabledCheckedIconColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "disabledUncheckedBorderColor", "disabledUncheckedIconColor", "(JJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCheckedBorderColor-0d7_KjU", "()J", "J", "getCheckedIconColor-0d7_KjU", "getCheckedThumbColor-0d7_KjU", "getCheckedTrackColor-0d7_KjU", "getDisabledCheckedBorderColor-0d7_KjU", "getDisabledCheckedIconColor-0d7_KjU", "getDisabledCheckedThumbColor-0d7_KjU", "getDisabledCheckedTrackColor-0d7_KjU", "getDisabledUncheckedBorderColor-0d7_KjU", "getDisabledUncheckedIconColor-0d7_KjU", "getDisabledUncheckedThumbColor-0d7_KjU", "getDisabledUncheckedTrackColor-0d7_KjU", "getUncheckedBorderColor-0d7_KjU", "getUncheckedIconColor-0d7_KjU", "getUncheckedThumbColor-0d7_KjU", "getUncheckedTrackColor-0d7_KjU", "borderColor", "enabled", "", "checked", "borderColor-WaAFU9c$material3_release", "(ZZ)J", "copy", "copy-Q_H9qLU", "(JJJJJJJJJJJJJJJJ)Landroidx/compose/material3/SwitchColors;", "equals", "other", "hashCode", "", "iconColor", "iconColor-WaAFU9c$material3_release", "thumbColor", "thumbColor-WaAFU9c$material3_release", "trackColor", "trackColor-WaAFU9c$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SwitchColors {
    public static final int $stable = 0;
    private final long checkedBorderColor;
    private final long checkedIconColor;
    private final long checkedThumbColor;
    private final long checkedTrackColor;
    private final long disabledCheckedBorderColor;
    private final long disabledCheckedIconColor;
    private final long disabledCheckedThumbColor;
    private final long disabledCheckedTrackColor;
    private final long disabledUncheckedBorderColor;
    private final long disabledUncheckedIconColor;
    private final long disabledUncheckedThumbColor;
    private final long disabledUncheckedTrackColor;
    private final long uncheckedBorderColor;
    private final long uncheckedIconColor;
    private final long uncheckedThumbColor;
    private final long uncheckedTrackColor;

    static {
            return
    }

    private SwitchColors(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26, long r28, long r30, long r32, long r34) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.checkedThumbColor = r1
            r1 = r6
            r0.checkedTrackColor = r1
            r1 = r8
            r0.checkedBorderColor = r1
            r1 = r10
            r0.checkedIconColor = r1
            r1 = r12
            r0.uncheckedThumbColor = r1
            r1 = r14
            r0.uncheckedTrackColor = r1
            r1 = r16
            r0.uncheckedBorderColor = r1
            r1 = r18
            r0.uncheckedIconColor = r1
            r1 = r20
            r0.disabledCheckedThumbColor = r1
            r1 = r22
            r0.disabledCheckedTrackColor = r1
            r1 = r24
            r0.disabledCheckedBorderColor = r1
            r1 = r26
            r0.disabledCheckedIconColor = r1
            r1 = r28
            r0.disabledUncheckedThumbColor = r1
            r1 = r30
            r0.disabledUncheckedTrackColor = r1
            r1 = r32
            r0.disabledUncheckedBorderColor = r1
            r1 = r34
            r0.disabledUncheckedIconColor = r1
            return
    }

    public /* synthetic */ SwitchColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, kotlin.jvm.internal.DefaultConstructorMarker r33) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31)
            return
    }

    /* renamed from: copy-Q_H9qLU$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.SwitchColors m2233copyQ_H9qLU$default(androidx.compose.material3.SwitchColors r17, long r18, long r20, long r22, long r24, long r26, long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, int r50, java.lang.Object r51) {
            r0 = r17
            r1 = r50
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.checkedThumbColor
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.checkedTrackColor
            goto L16
        L14:
            r4 = r20
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.checkedBorderColor
            goto L1f
        L1d:
            r6 = r22
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            long r8 = r0.checkedIconColor
            goto L28
        L26:
            r8 = r24
        L28:
            r10 = r1 & 16
            if (r10 == 0) goto L2f
            long r10 = r0.uncheckedThumbColor
            goto L31
        L2f:
            r10 = r26
        L31:
            r12 = r1 & 32
            if (r12 == 0) goto L38
            long r12 = r0.uncheckedTrackColor
            goto L3a
        L38:
            r12 = r28
        L3a:
            r14 = r1 & 64
            if (r14 == 0) goto L41
            long r14 = r0.uncheckedBorderColor
            goto L43
        L41:
            r14 = r30
        L43:
            r30 = r14
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4c
            long r14 = r0.uncheckedIconColor
            goto L4e
        L4c:
            r14 = r32
        L4e:
            r32 = r14
            r14 = r1 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L57
            long r14 = r0.disabledCheckedThumbColor
            goto L59
        L57:
            r14 = r34
        L59:
            r34 = r14
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L62
            long r14 = r0.disabledCheckedTrackColor
            goto L64
        L62:
            r14 = r36
        L64:
            r36 = r14
            r14 = r1 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L6d
            long r14 = r0.disabledCheckedBorderColor
            goto L6f
        L6d:
            r14 = r38
        L6f:
            r38 = r14
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L78
            long r14 = r0.disabledCheckedIconColor
            goto L7a
        L78:
            r14 = r40
        L7a:
            r40 = r14
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L83
            long r14 = r0.disabledUncheckedThumbColor
            goto L85
        L83:
            r14 = r42
        L85:
            r42 = r14
            r14 = r1 & 8192(0x2000, float:1.148E-41)
            if (r14 == 0) goto L8e
            long r14 = r0.disabledUncheckedTrackColor
            goto L90
        L8e:
            r14 = r44
        L90:
            r44 = r14
            r14 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r14 == 0) goto L99
            long r14 = r0.disabledUncheckedBorderColor
            goto L9b
        L99:
            r14 = r46
        L9b:
            r16 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r16
            r46 = r14
            if (r1 == 0) goto La7
            long r14 = r0.disabledUncheckedIconColor
            goto La9
        La7:
            r14 = r48
        La9:
            r18 = r2
            r20 = r4
            r22 = r6
            r24 = r8
            r26 = r10
            r28 = r12
            r48 = r14
            androidx.compose.material3.SwitchColors r0 = r17.m2235copyQ_H9qLU(r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48)
            return r0
    }

    /* renamed from: borderColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2234borderColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto La
            if (r2 == 0) goto L7
            long r1 = r0.checkedBorderColor
            goto L11
        L7:
            long r1 = r0.uncheckedBorderColor
            goto L11
        La:
            if (r2 == 0) goto Lf
            long r1 = r0.disabledCheckedBorderColor
            goto L11
        Lf:
            long r1 = r0.disabledUncheckedBorderColor
        L11:
            return r1
    }

    /* renamed from: copy-Q_H9qLU  reason: not valid java name */
    public final androidx.compose.material3.SwitchColors m2235copyQ_H9qLU(long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, long r58, long r60, long r62, long r64, long r66, long r68, long r70) {
            r39 = this;
            r0 = r39
            r1 = 16
            int r3 = (r40 > r1 ? 1 : (r40 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r40
            goto Le
        Lb:
            long r3 = r0.checkedThumbColor
            r6 = r3
        Le:
            int r3 = (r42 > r1 ? 1 : (r42 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r42
            goto L18
        L15:
            long r3 = r0.checkedTrackColor
            r8 = r3
        L18:
            int r3 = (r44 > r1 ? 1 : (r44 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r44
            goto L22
        L1f:
            long r3 = r0.checkedBorderColor
            r10 = r3
        L22:
            int r3 = (r46 > r1 ? 1 : (r46 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r46
            goto L2c
        L29:
            long r3 = r0.checkedIconColor
            r12 = r3
        L2c:
            int r3 = (r48 > r1 ? 1 : (r48 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r48
            goto L36
        L33:
            long r3 = r0.uncheckedThumbColor
            r14 = r3
        L36:
            int r3 = (r50 > r1 ? 1 : (r50 == r1 ? 0 : -1))
            if (r3 == 0) goto L3d
            r16 = r50
            goto L41
        L3d:
            long r3 = r0.uncheckedTrackColor
            r16 = r3
        L41:
            int r3 = (r52 > r1 ? 1 : (r52 == r1 ? 0 : -1))
            if (r3 == 0) goto L48
            r18 = r52
            goto L4c
        L48:
            long r3 = r0.uncheckedBorderColor
            r18 = r3
        L4c:
            int r3 = (r54 > r1 ? 1 : (r54 == r1 ? 0 : -1))
            if (r3 == 0) goto L53
            r20 = r54
            goto L57
        L53:
            long r3 = r0.uncheckedIconColor
            r20 = r3
        L57:
            int r3 = (r56 > r1 ? 1 : (r56 == r1 ? 0 : -1))
            if (r3 == 0) goto L5e
            r22 = r56
            goto L62
        L5e:
            long r3 = r0.disabledCheckedThumbColor
            r22 = r3
        L62:
            int r3 = (r58 > r1 ? 1 : (r58 == r1 ? 0 : -1))
            if (r3 == 0) goto L69
            r24 = r58
            goto L6d
        L69:
            long r3 = r0.disabledCheckedTrackColor
            r24 = r3
        L6d:
            int r3 = (r60 > r1 ? 1 : (r60 == r1 ? 0 : -1))
            if (r3 == 0) goto L74
            r26 = r60
            goto L78
        L74:
            long r3 = r0.disabledCheckedBorderColor
            r26 = r3
        L78:
            int r3 = (r62 > r1 ? 1 : (r62 == r1 ? 0 : -1))
            if (r3 == 0) goto L7f
            r28 = r62
            goto L83
        L7f:
            long r3 = r0.disabledCheckedIconColor
            r28 = r3
        L83:
            int r3 = (r64 > r1 ? 1 : (r64 == r1 ? 0 : -1))
            if (r3 == 0) goto L8a
            r30 = r64
            goto L8e
        L8a:
            long r3 = r0.disabledUncheckedThumbColor
            r30 = r3
        L8e:
            int r3 = (r66 > r1 ? 1 : (r66 == r1 ? 0 : -1))
            if (r3 == 0) goto L95
            r32 = r66
            goto L99
        L95:
            long r3 = r0.disabledUncheckedTrackColor
            r32 = r3
        L99:
            int r3 = (r68 > r1 ? 1 : (r68 == r1 ? 0 : -1))
            if (r3 == 0) goto La0
            r34 = r68
            goto La4
        La0:
            long r3 = r0.disabledUncheckedBorderColor
            r34 = r3
        La4:
            int r1 = (r70 > r1 ? 1 : (r70 == r1 ? 0 : -1))
            if (r1 == 0) goto Lab
            r36 = r70
            goto Laf
        Lab:
            long r1 = r0.disabledUncheckedIconColor
            r36 = r1
        Laf:
            androidx.compose.material3.SwitchColors r1 = new androidx.compose.material3.SwitchColors
            r5 = r1
            r38 = 0
            r5.<init>(r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto Lc0
            boolean r2 = r7 instanceof androidx.compose.material3.SwitchColors
            if (r2 != 0) goto Ld
            goto Lc0
        Ld:
            long r2 = r6.checkedThumbColor
            androidx.compose.material3.SwitchColors r7 = (androidx.compose.material3.SwitchColors) r7
            long r4 = r7.checkedThumbColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1a
            return r1
        L1a:
            long r2 = r6.checkedTrackColor
            long r4 = r7.checkedTrackColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L25
            return r1
        L25:
            long r2 = r6.checkedBorderColor
            long r4 = r7.checkedBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L30
            return r1
        L30:
            long r2 = r6.checkedIconColor
            long r4 = r7.checkedIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L3b
            return r1
        L3b:
            long r2 = r6.uncheckedThumbColor
            long r4 = r7.uncheckedThumbColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L46
            return r1
        L46:
            long r2 = r6.uncheckedTrackColor
            long r4 = r7.uncheckedTrackColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L51
            return r1
        L51:
            long r2 = r6.uncheckedBorderColor
            long r4 = r7.uncheckedBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L5c
            return r1
        L5c:
            long r2 = r6.uncheckedIconColor
            long r4 = r7.uncheckedIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L67
            return r1
        L67:
            long r2 = r6.disabledCheckedThumbColor
            long r4 = r7.disabledCheckedThumbColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L72
            return r1
        L72:
            long r2 = r6.disabledCheckedTrackColor
            long r4 = r7.disabledCheckedTrackColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L7d
            return r1
        L7d:
            long r2 = r6.disabledCheckedBorderColor
            long r4 = r7.disabledCheckedBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L88
            return r1
        L88:
            long r2 = r6.disabledCheckedIconColor
            long r4 = r7.disabledCheckedIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L93
            return r1
        L93:
            long r2 = r6.disabledUncheckedThumbColor
            long r4 = r7.disabledUncheckedThumbColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L9e
            return r1
        L9e:
            long r2 = r6.disabledUncheckedTrackColor
            long r4 = r7.disabledUncheckedTrackColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto La9
            return r1
        La9:
            long r2 = r6.disabledUncheckedBorderColor
            long r4 = r7.disabledUncheckedBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto Lb4
            return r1
        Lb4:
            long r2 = r6.disabledUncheckedIconColor
            long r4 = r7.disabledUncheckedIconColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto Lbf
            return r1
        Lbf:
            return r0
        Lc0:
            return r1
    }

    /* renamed from: getCheckedBorderColor-0d7_KjU  reason: not valid java name */
    public final long m2236getCheckedBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.checkedBorderColor
            return r0
    }

    /* renamed from: getCheckedIconColor-0d7_KjU  reason: not valid java name */
    public final long m2237getCheckedIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.checkedIconColor
            return r0
    }

    /* renamed from: getCheckedThumbColor-0d7_KjU  reason: not valid java name */
    public final long m2238getCheckedThumbColor0d7_KjU() {
            r2 = this;
            long r0 = r2.checkedThumbColor
            return r0
    }

    /* renamed from: getCheckedTrackColor-0d7_KjU  reason: not valid java name */
    public final long m2239getCheckedTrackColor0d7_KjU() {
            r2 = this;
            long r0 = r2.checkedTrackColor
            return r0
    }

    /* renamed from: getDisabledCheckedBorderColor-0d7_KjU  reason: not valid java name */
    public final long m2240getDisabledCheckedBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledCheckedBorderColor
            return r0
    }

    /* renamed from: getDisabledCheckedIconColor-0d7_KjU  reason: not valid java name */
    public final long m2241getDisabledCheckedIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledCheckedIconColor
            return r0
    }

    /* renamed from: getDisabledCheckedThumbColor-0d7_KjU  reason: not valid java name */
    public final long m2242getDisabledCheckedThumbColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledCheckedThumbColor
            return r0
    }

    /* renamed from: getDisabledCheckedTrackColor-0d7_KjU  reason: not valid java name */
    public final long m2243getDisabledCheckedTrackColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledCheckedTrackColor
            return r0
    }

    /* renamed from: getDisabledUncheckedBorderColor-0d7_KjU  reason: not valid java name */
    public final long m2244getDisabledUncheckedBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledUncheckedBorderColor
            return r0
    }

    /* renamed from: getDisabledUncheckedIconColor-0d7_KjU  reason: not valid java name */
    public final long m2245getDisabledUncheckedIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledUncheckedIconColor
            return r0
    }

    /* renamed from: getDisabledUncheckedThumbColor-0d7_KjU  reason: not valid java name */
    public final long m2246getDisabledUncheckedThumbColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledUncheckedThumbColor
            return r0
    }

    /* renamed from: getDisabledUncheckedTrackColor-0d7_KjU  reason: not valid java name */
    public final long m2247getDisabledUncheckedTrackColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledUncheckedTrackColor
            return r0
    }

    /* renamed from: getUncheckedBorderColor-0d7_KjU  reason: not valid java name */
    public final long m2248getUncheckedBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.uncheckedBorderColor
            return r0
    }

    /* renamed from: getUncheckedIconColor-0d7_KjU  reason: not valid java name */
    public final long m2249getUncheckedIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.uncheckedIconColor
            return r0
    }

    /* renamed from: getUncheckedThumbColor-0d7_KjU  reason: not valid java name */
    public final long m2250getUncheckedThumbColor0d7_KjU() {
            r2 = this;
            long r0 = r2.uncheckedThumbColor
            return r0
    }

    /* renamed from: getUncheckedTrackColor-0d7_KjU  reason: not valid java name */
    public final long m2251getUncheckedTrackColor0d7_KjU() {
            r2 = this;
            long r0 = r2.uncheckedTrackColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.checkedThumbColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.checkedTrackColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.checkedBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.checkedIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.uncheckedThumbColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.uncheckedTrackColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.uncheckedBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.uncheckedIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledCheckedThumbColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledCheckedTrackColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledCheckedBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledCheckedIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledUncheckedThumbColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledUncheckedTrackColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledUncheckedBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledUncheckedIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    /* renamed from: iconColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2252iconColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto La
            if (r2 == 0) goto L7
            long r1 = r0.checkedIconColor
            goto L11
        L7:
            long r1 = r0.uncheckedIconColor
            goto L11
        La:
            if (r2 == 0) goto Lf
            long r1 = r0.disabledCheckedIconColor
            goto L11
        Lf:
            long r1 = r0.disabledUncheckedIconColor
        L11:
            return r1
    }

    /* renamed from: thumbColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2253thumbColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto La
            if (r2 == 0) goto L7
            long r1 = r0.checkedThumbColor
            goto L11
        L7:
            long r1 = r0.uncheckedThumbColor
            goto L11
        La:
            if (r2 == 0) goto Lf
            long r1 = r0.disabledCheckedThumbColor
            goto L11
        Lf:
            long r1 = r0.disabledUncheckedThumbColor
        L11:
            return r1
    }

    /* renamed from: trackColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2254trackColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto La
            if (r2 == 0) goto L7
            long r1 = r0.checkedTrackColor
            goto L11
        L7:
            long r1 = r0.uncheckedTrackColor
            goto L11
        La:
            if (r2 == 0) goto Lf
            long r1 = r0.disabledCheckedTrackColor
            goto L11
        Lf:
            long r1 = r0.disabledUncheckedTrackColor
        L11:
            return r1
    }
}
