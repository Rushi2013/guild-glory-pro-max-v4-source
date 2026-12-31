package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJt\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016J\u001d\u0010\u0002\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u001eH\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$J%\u0010%\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001eH\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001eH\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b*\u0010(R\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000fR\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0019\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Landroidx/compose/material3/SliderColors;", "", "thumbColor", "Landroidx/compose/ui/graphics/Color;", "activeTrackColor", "activeTickColor", "inactiveTrackColor", "inactiveTickColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getActiveTickColor-0d7_KjU", "()J", "J", "getActiveTrackColor-0d7_KjU", "getDisabledActiveTickColor-0d7_KjU", "getDisabledActiveTrackColor-0d7_KjU", "getDisabledInactiveTickColor-0d7_KjU", "getDisabledInactiveTrackColor-0d7_KjU", "getDisabledThumbColor-0d7_KjU", "getInactiveTickColor-0d7_KjU", "getInactiveTrackColor-0d7_KjU", "getThumbColor-0d7_KjU", "copy", "copy--K518z4", "(JJJJJJJJJJ)Landroidx/compose/material3/SliderColors;", "equals", "", "other", "hashCode", "", "enabled", "thumbColor-vNxB06k$material3_release", "(Z)J", "tickColor", "active", "tickColor-WaAFU9c$material3_release", "(ZZ)J", "trackColor", "trackColor-WaAFU9c$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SliderColors {
    public static final int $stable = 0;
    private final long activeTickColor;
    private final long activeTrackColor;
    private final long disabledActiveTickColor;
    private final long disabledActiveTrackColor;
    private final long disabledInactiveTickColor;
    private final long disabledInactiveTrackColor;
    private final long disabledThumbColor;
    private final long inactiveTickColor;
    private final long inactiveTrackColor;
    private final long thumbColor;

    static {
            return
    }

    private SliderColors(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.thumbColor = r1
            r1 = r6
            r0.activeTrackColor = r1
            r1 = r8
            r0.activeTickColor = r1
            r1 = r10
            r0.inactiveTrackColor = r1
            r1 = r12
            r0.inactiveTickColor = r1
            r1 = r14
            r0.disabledThumbColor = r1
            r1 = r16
            r0.disabledActiveTrackColor = r1
            r1 = r18
            r0.disabledActiveTickColor = r1
            r1 = r20
            r0.disabledInactiveTrackColor = r1
            r1 = r22
            r0.disabledInactiveTickColor = r1
            return
    }

    public /* synthetic */ SliderColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19)
            return
    }

    /* renamed from: copy--K518z4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.SliderColors m2152copyK518z4$default(androidx.compose.material3.SliderColors r16, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, int r37, java.lang.Object r38) {
            r0 = r16
            r1 = r37
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.thumbColor
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.activeTrackColor
            goto L16
        L14:
            r4 = r19
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.activeTickColor
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            long r8 = r0.inactiveTrackColor
            goto L28
        L26:
            r8 = r23
        L28:
            r10 = r1 & 16
            if (r10 == 0) goto L2f
            long r10 = r0.inactiveTickColor
            goto L31
        L2f:
            r10 = r25
        L31:
            r12 = r1 & 32
            if (r12 == 0) goto L38
            long r12 = r0.disabledThumbColor
            goto L3a
        L38:
            r12 = r27
        L3a:
            r14 = r1 & 64
            if (r14 == 0) goto L41
            long r14 = r0.disabledActiveTrackColor
            goto L43
        L41:
            r14 = r29
        L43:
            r29 = r14
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4c
            long r14 = r0.disabledActiveTickColor
            goto L4e
        L4c:
            r14 = r31
        L4e:
            r31 = r14
            r14 = r1 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L57
            long r14 = r0.disabledInactiveTrackColor
            goto L59
        L57:
            r14 = r33
        L59:
            r1 = r1 & 512(0x200, float:7.17E-43)
            r33 = r14
            if (r1 == 0) goto L62
            long r14 = r0.disabledInactiveTickColor
            goto L64
        L62:
            r14 = r35
        L64:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r25 = r10
            r27 = r12
            r35 = r14
            androidx.compose.material3.SliderColors r0 = r16.m2153copyK518z4(r17, r19, r21, r23, r25, r27, r29, r31, r33, r35)
            return r0
    }

    /* renamed from: copy--K518z4  reason: not valid java name */
    public final androidx.compose.material3.SliderColors m2153copyK518z4(long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46) {
            r27 = this;
            r0 = r27
            r1 = 16
            int r3 = (r28 > r1 ? 1 : (r28 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r28
            goto Le
        Lb:
            long r3 = r0.thumbColor
            r6 = r3
        Le:
            int r3 = (r30 > r1 ? 1 : (r30 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r30
            goto L18
        L15:
            long r3 = r0.activeTrackColor
            r8 = r3
        L18:
            int r3 = (r32 > r1 ? 1 : (r32 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r32
            goto L22
        L1f:
            long r3 = r0.activeTickColor
            r10 = r3
        L22:
            int r3 = (r34 > r1 ? 1 : (r34 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r34
            goto L2c
        L29:
            long r3 = r0.inactiveTrackColor
            r12 = r3
        L2c:
            int r3 = (r36 > r1 ? 1 : (r36 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r36
            goto L36
        L33:
            long r3 = r0.inactiveTickColor
            r14 = r3
        L36:
            int r3 = (r38 > r1 ? 1 : (r38 == r1 ? 0 : -1))
            if (r3 == 0) goto L3d
            r16 = r38
            goto L41
        L3d:
            long r3 = r0.disabledThumbColor
            r16 = r3
        L41:
            int r3 = (r40 > r1 ? 1 : (r40 == r1 ? 0 : -1))
            if (r3 == 0) goto L48
            r18 = r40
            goto L4c
        L48:
            long r3 = r0.disabledActiveTrackColor
            r18 = r3
        L4c:
            int r3 = (r42 > r1 ? 1 : (r42 == r1 ? 0 : -1))
            if (r3 == 0) goto L53
            r20 = r42
            goto L57
        L53:
            long r3 = r0.disabledActiveTickColor
            r20 = r3
        L57:
            int r3 = (r44 > r1 ? 1 : (r44 == r1 ? 0 : -1))
            if (r3 == 0) goto L5e
            r22 = r44
            goto L62
        L5e:
            long r3 = r0.disabledInactiveTrackColor
            r22 = r3
        L62:
            int r1 = (r46 > r1 ? 1 : (r46 == r1 ? 0 : -1))
            if (r1 == 0) goto L69
            r24 = r46
            goto L6d
        L69:
            long r1 = r0.disabledInactiveTickColor
            r24 = r1
        L6d:
            androidx.compose.material3.SliderColors r1 = new androidx.compose.material3.SliderColors
            r5 = r1
            r26 = 0
            r5.<init>(r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L7d
            boolean r2 = r7 instanceof androidx.compose.material3.SliderColors
            if (r2 != 0) goto Lc
            goto L7d
        Lc:
            long r2 = r6.thumbColor
            androidx.compose.material3.SliderColors r7 = (androidx.compose.material3.SliderColors) r7
            long r4 = r7.thumbColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.activeTrackColor
            long r4 = r7.activeTrackColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.activeTickColor
            long r4 = r7.activeTickColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.inactiveTrackColor
            long r4 = r7.inactiveTrackColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.inactiveTickColor
            long r4 = r7.inactiveTickColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L45
            return r1
        L45:
            long r2 = r6.disabledThumbColor
            long r4 = r7.disabledThumbColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L50
            return r1
        L50:
            long r2 = r6.disabledActiveTrackColor
            long r4 = r7.disabledActiveTrackColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L5b
            return r1
        L5b:
            long r2 = r6.disabledActiveTickColor
            long r4 = r7.disabledActiveTickColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L66
            return r1
        L66:
            long r2 = r6.disabledInactiveTrackColor
            long r4 = r7.disabledInactiveTrackColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L71
            return r1
        L71:
            long r2 = r6.disabledInactiveTickColor
            long r4 = r7.disabledInactiveTickColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L7c
            return r1
        L7c:
            return r0
        L7d:
            return r1
    }

    /* renamed from: getActiveTickColor-0d7_KjU  reason: not valid java name */
    public final long m2154getActiveTickColor0d7_KjU() {
            r2 = this;
            long r0 = r2.activeTickColor
            return r0
    }

    /* renamed from: getActiveTrackColor-0d7_KjU  reason: not valid java name */
    public final long m2155getActiveTrackColor0d7_KjU() {
            r2 = this;
            long r0 = r2.activeTrackColor
            return r0
    }

    /* renamed from: getDisabledActiveTickColor-0d7_KjU  reason: not valid java name */
    public final long m2156getDisabledActiveTickColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledActiveTickColor
            return r0
    }

    /* renamed from: getDisabledActiveTrackColor-0d7_KjU  reason: not valid java name */
    public final long m2157getDisabledActiveTrackColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledActiveTrackColor
            return r0
    }

    /* renamed from: getDisabledInactiveTickColor-0d7_KjU  reason: not valid java name */
    public final long m2158getDisabledInactiveTickColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledInactiveTickColor
            return r0
    }

    /* renamed from: getDisabledInactiveTrackColor-0d7_KjU  reason: not valid java name */
    public final long m2159getDisabledInactiveTrackColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledInactiveTrackColor
            return r0
    }

    /* renamed from: getDisabledThumbColor-0d7_KjU  reason: not valid java name */
    public final long m2160getDisabledThumbColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledThumbColor
            return r0
    }

    /* renamed from: getInactiveTickColor-0d7_KjU  reason: not valid java name */
    public final long m2161getInactiveTickColor0d7_KjU() {
            r2 = this;
            long r0 = r2.inactiveTickColor
            return r0
    }

    /* renamed from: getInactiveTrackColor-0d7_KjU  reason: not valid java name */
    public final long m2162getInactiveTrackColor0d7_KjU() {
            r2 = this;
            long r0 = r2.inactiveTrackColor
            return r0
    }

    /* renamed from: getThumbColor-0d7_KjU  reason: not valid java name */
    public final long m2163getThumbColor0d7_KjU() {
            r2 = this;
            long r0 = r2.thumbColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.thumbColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.activeTrackColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.activeTickColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.inactiveTrackColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.inactiveTickColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledThumbColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledActiveTrackColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledActiveTickColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledInactiveTrackColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledInactiveTickColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    /* renamed from: thumbColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m2164thumbColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.thumbColor
            goto L7
        L5:
            long r0 = r2.disabledThumbColor
        L7:
            return r0
    }

    /* renamed from: tickColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2165tickColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto La
            if (r2 == 0) goto L7
            long r1 = r0.activeTickColor
            goto L11
        L7:
            long r1 = r0.inactiveTickColor
            goto L11
        La:
            if (r2 == 0) goto Lf
            long r1 = r0.disabledActiveTickColor
            goto L11
        Lf:
            long r1 = r0.disabledInactiveTickColor
        L11:
            return r1
    }

    /* renamed from: trackColor-WaAFU9c$material3_release  reason: not valid java name */
    public final long m2166trackColorWaAFU9c$material3_release(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto La
            if (r2 == 0) goto L7
            long r1 = r0.activeTrackColor
            goto L11
        L7:
            long r1 = r0.inactiveTrackColor
            goto L11
        La:
            if (r2 == 0) goto Lf
            long r1 = r0.disabledActiveTrackColor
            goto L11
        Lf:
            long r1 = r0.disabledInactiveTrackColor
        L11:
            return r1
    }
}
