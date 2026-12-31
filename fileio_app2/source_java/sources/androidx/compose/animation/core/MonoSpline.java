package androidx.compose.animation.core;
/* compiled from: MonoSpline.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ8\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001cJ \u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0003J\u0018\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001cH\u0002J8\u0010 \u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J#\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010$R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006%"}, d2 = {"Landroidx/compose/animation/core/MonoSpline;", "", "time", "", "y", "", "periodicBias", "", "([F[[FF)V", "isExtrapolate", "", "slopeTemp", "tangents", "[[F", "timePoints", "values", "diff", "h", "x", "y1", "y2", "t1", "t2", "getPos", "", "v", "Landroidx/compose/animation/core/AnimationVector;", "index", "", "t", "j", "getSlope", "interpolate", "makeFloatArray", "a", "b", "(II)[[F", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MonoSpline {
    public static final int $stable = 8;
    private final boolean isExtrapolate;
    private final float[] slopeTemp;
    private final float[][] tangents;
    private final float[] timePoints;
    private final float[][] values;

    static {
            return
    }

    public MonoSpline(float[] r20, float[][] r21, float r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r19.<init>()
            r3 = 1
            r0.isExtrapolate = r3
            int r4 = r1.length
            r5 = 0
            r6 = r2[r5]
            int r6 = r6.length
            float[] r7 = new float[r6]
            r0.slopeTemp = r7
            int r7 = r4 + (-1)
            float[][] r8 = r0.makeFloatArray(r7, r6)
            float[][] r9 = r0.makeFloatArray(r4, r6)
            r10 = r5
        L20:
            if (r10 >= r6) goto L5f
            r11 = r5
        L23:
            if (r11 >= r7) goto L52
            int r12 = r11 + 1
            r13 = r1[r12]
            r14 = r1[r11]
            float r13 = r13 - r14
            r14 = r8[r11]
            r15 = r2[r12]
            r15 = r15[r10]
            r16 = r2[r11]
            r16 = r16[r10]
            float r15 = r15 - r16
            float r15 = r15 / r13
            r14[r10] = r15
            if (r11 != 0) goto L42
            r11 = r9[r11]
            r11[r10] = r15
            goto L50
        L42:
            r13 = r9[r11]
            int r11 = r11 + (-1)
            r11 = r8[r11]
            r11 = r11[r10]
            float r11 = r11 + r15
            r14 = 1056964608(0x3f000000, float:0.5)
            float r11 = r11 * r14
            r13[r10] = r11
        L50:
            r11 = r12
            goto L23
        L52:
            r11 = r9[r7]
            int r12 = r4 + (-2)
            r12 = r8[r12]
            r12 = r12[r10]
            r11[r10] = r12
            int r10 = r10 + 1
            goto L20
        L5f:
            boolean r10 = java.lang.Float.isNaN(r22)
            if (r10 != 0) goto L88
            r10 = r5
        L66:
            if (r10 >= r6) goto L88
            int r11 = r4 + (-2)
            r11 = r8[r11]
            r12 = r11[r10]
            float r13 = (float) r3
            float r13 = r13 - r22
            float r12 = r12 * r13
            r13 = r8[r5]
            r14 = r13[r10]
            float r14 = r14 * r22
            float r12 = r12 + r14
            r13[r10] = r12
            r11[r10] = r12
            r11 = r9[r7]
            r11[r10] = r12
            r11 = r9[r5]
            r11[r10] = r12
            int r10 = r10 + 1
            goto L66
        L88:
            r3 = r5
        L89:
            if (r3 >= r7) goto Le1
            r4 = r5
        L8c:
            if (r4 >= r6) goto Ldb
            r10 = r8[r3]
            r10 = r10[r4]
            r11 = 0
            int r12 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r12 != 0) goto La4
            r10 = r9[r3]
            r10[r4] = r11
            int r10 = r3 + 1
            r10 = r9[r10]
            r10[r4] = r11
            r16 = r6
            goto Ld5
        La4:
            r11 = r9[r3]
            r11 = r11[r4]
            float r11 = r11 / r10
            int r12 = r3 + 1
            r13 = r9[r12]
            r13 = r13[r4]
            float r13 = r13 / r10
            double r14 = (double) r11
            r16 = r6
            double r5 = (double) r13
            double r5 = java.lang.Math.hypot(r14, r5)
            float r5 = (float) r5
            double r14 = (double) r5
            r17 = 4621256167635550208(0x4022000000000000, double:9.0)
            int r6 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r6 <= 0) goto Ld5
            r6 = 1077936128(0x40400000, float:3.0)
            float r6 = r6 / r5
            r5 = r9[r3]
            float r11 = r11 * r6
            r14 = r8[r3]
            r15 = r14[r4]
            float r11 = r11 * r15
            r5[r4] = r11
            r5 = r9[r12]
            float r6 = r6 * r13
            r11 = r14[r4]
            float r6 = r6 * r11
            r5[r4] = r6
        Ld5:
            int r4 = r4 + 1
            r6 = r16
            r5 = 0
            goto L8c
        Ldb:
            r16 = r6
            int r3 = r3 + 1
            r5 = 0
            goto L89
        Le1:
            r0.timePoints = r1
            r0.values = r2
            r0.tangents = r9
            return
    }

    private final float diff(float r5, float r6, float r7, float r8, float r9, float r10) {
            r4 = this;
            float r0 = r6 * r6
            r1 = -6
            float r1 = (float) r1
            float r1 = r1 * r0
            float r1 = r1 * r8
            r2 = 6
            float r2 = (float) r2
            float r3 = r2 * r6
            float r8 = r8 * r3
            float r1 = r1 + r8
            float r2 = r2 * r0
            float r2 = r2 * r7
            float r1 = r1 + r2
            float r3 = r3 * r7
            float r1 = r1 - r3
            r7 = 3
            float r7 = (float) r7
            float r7 = r7 * r5
            float r8 = r7 * r10
            float r8 = r8 * r0
            float r1 = r1 + r8
            float r7 = r7 * r9
            float r7 = r7 * r0
            float r1 = r1 + r7
            r7 = 2
            float r7 = (float) r7
            float r7 = r7 * r5
            float r7 = r7 * r10
            float r7 = r7 * r6
            float r1 = r1 - r7
            r7 = 4
            float r7 = (float) r7
            float r7 = r7 * r5
            float r7 = r7 * r9
            float r7 = r7 * r6
            float r1 = r1 - r7
            float r5 = r5 * r9
            float r1 = r1 + r5
            return r1
    }

    public static /* synthetic */ void getPos$default(androidx.compose.animation.core.MonoSpline r0, float r1, androidx.compose.animation.core.AnimationVector r2, int r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.getPos(r1, r2, r3)
            return
    }

    private final float getSlope(float r13, int r14) {
            r12 = this;
            float[] r0 = r12.timePoints
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r4 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r4 >= 0) goto Lc
            r13 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r0 = r0[r3]
            int r3 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r3 < 0) goto L15
            r13 = r0
        L15:
            int r1 = r1 + (-1)
        L17:
            if (r2 >= r1) goto L47
            float[] r0 = r12.timePoints
            int r3 = r2 + 1
            r4 = r0[r3]
            int r5 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r5 > 0) goto L45
            r0 = r0[r2]
            float r4 = r4 - r0
            float r13 = r13 - r0
            float r7 = r13 / r4
            float[][] r13 = r12.values
            r0 = r13[r2]
            r8 = r0[r14]
            r13 = r13[r3]
            r9 = r13[r14]
            float[][] r13 = r12.tangents
            r0 = r13[r2]
            r10 = r0[r14]
            r13 = r13[r3]
            r11 = r13[r14]
            r5 = r12
            r6 = r4
            float r13 = r5.diff(r6, r7, r8, r9, r10, r11)
            float r13 = r13 / r4
            return r13
        L45:
            r2 = r3
            goto L17
        L47:
            r13 = 0
            return r13
    }

    public static /* synthetic */ void getSlope$default(androidx.compose.animation.core.MonoSpline r0, float r1, androidx.compose.animation.core.AnimationVector r2, int r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.getSlope(r1, r2, r3)
            return
    }

    private final float interpolate(float r6, float r7, float r8, float r9, float r10, float r11) {
            r5 = this;
            float r0 = r7 * r7
            float r1 = r0 * r7
            r2 = -2
            float r2 = (float) r2
            float r2 = r2 * r1
            float r2 = r2 * r9
            r3 = 3
            float r3 = (float) r3
            float r3 = r3 * r0
            float r9 = r9 * r3
            float r2 = r2 + r9
            r9 = 2
            float r9 = (float) r9
            float r4 = r9 * r1
            float r4 = r4 * r8
            float r2 = r2 + r4
            float r3 = r3 * r8
            float r2 = r2 - r3
            float r2 = r2 + r8
            float r11 = r11 * r6
            float r8 = r11 * r1
            float r2 = r2 + r8
            float r8 = r6 * r10
            float r1 = r1 * r8
            float r2 = r2 + r1
            float r11 = r11 * r0
            float r2 = r2 - r11
            float r9 = r9 * r6
            float r9 = r9 * r10
            float r9 = r9 * r0
            float r2 = r2 - r9
            float r8 = r8 * r7
            float r2 = r2 + r8
            return r2
    }

    private final float[][] makeFloatArray(int r4, int r5) {
            r3 = this;
            float[][] r0 = new float[r4]
            r1 = 0
        L3:
            if (r1 >= r4) goto Lc
            float[] r2 = new float[r5]
            r0[r1] = r2
            int r1 = r1 + 1
            goto L3
        Lc:
            return r0
    }

    public final float getPos(float r14, int r15) {
            r13 = this;
            float[] r0 = r13.timePoints
            int r1 = r0.length
            boolean r2 = r13.isExtrapolate
            r3 = 0
            if (r2 == 0) goto L32
            r2 = r0[r3]
            int r4 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r4 > 0) goto L1c
            float[][] r0 = r13.values
            r0 = r0[r3]
            r0 = r0[r15]
            float r14 = r14 - r2
            float r15 = r13.getSlope(r2, r15)
            float r14 = r14 * r15
            float r0 = r0 + r14
            return r0
        L1c:
            int r2 = r1 + (-1)
            r0 = r0[r2]
            int r4 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r4 < 0) goto L4e
            float[][] r1 = r13.values
            r1 = r1[r2]
            r1 = r1[r15]
            float r14 = r14 - r0
            float r15 = r13.getSlope(r0, r15)
            float r14 = r14 * r15
            float r1 = r1 + r14
            return r1
        L32:
            r2 = r0[r3]
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 > 0) goto L3f
            float[][] r14 = r13.values
            r14 = r14[r3]
            r14 = r14[r15]
            return r14
        L3f:
            int r2 = r1 + (-1)
            r0 = r0[r2]
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 < 0) goto L4e
            float[][] r14 = r13.values
            r14 = r14[r2]
            r14 = r14[r15]
            return r14
        L4e:
            int r1 = r1 + (-1)
        L50:
            if (r3 >= r1) goto L8a
            float[] r0 = r13.timePoints
            r2 = r0[r3]
            int r4 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r4 != 0) goto L61
            float[][] r14 = r13.values
            r14 = r14[r3]
            r14 = r14[r15]
            return r14
        L61:
            int r4 = r3 + 1
            r0 = r0[r4]
            int r5 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r5 >= 0) goto L88
            float r7 = r0 - r2
            float r14 = r14 - r2
            float r8 = r14 / r7
            float[][] r14 = r13.values
            r0 = r14[r3]
            r9 = r0[r15]
            r14 = r14[r4]
            r10 = r14[r15]
            float[][] r14 = r13.tangents
            r0 = r14[r3]
            r11 = r0[r15]
            r14 = r14[r4]
            r12 = r14[r15]
            r6 = r13
            float r14 = r6.interpolate(r7, r8, r9, r10, r11, r12)
            return r14
        L88:
            r3 = r4
            goto L50
        L8a:
            r14 = 0
            return r14
    }

    public final void getPos(float r16, androidx.compose.animation.core.AnimationVector r17, int r18) {
            r15 = this;
            r7 = r15
            r8 = r17
            float[] r0 = r7.timePoints
            int r1 = r0.length
            float[][] r2 = r7.values
            r3 = 0
            r2 = r2[r3]
            int r9 = r2.length
            boolean r2 = r7.isExtrapolate
            if (r2 == 0) goto L5f
            r2 = r0[r3]
            int r4 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r4 > 0) goto L37
            float[] r0 = r7.slopeTemp
            r15.getSlope(r2, r0)
            r0 = r3
        L1c:
            if (r0 >= r9) goto L36
            float[][] r1 = r7.values
            r1 = r1[r3]
            r1 = r1[r0]
            float[] r2 = r7.timePoints
            r2 = r2[r3]
            float r2 = r16 - r2
            float[] r4 = r7.slopeTemp
            r4 = r4[r0]
            float r2 = r2 * r4
            float r1 = r1 + r2
            r8.set$animation_core_release(r0, r1)
            int r0 = r0 + 1
            goto L1c
        L36:
            return
        L37:
            int r2 = r1 + (-1)
            r0 = r0[r2]
            int r4 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            if (r4 < 0) goto L8c
            float[] r1 = r7.slopeTemp
            r15.getSlope(r0, r1)
        L44:
            if (r3 >= r9) goto L5e
            float[][] r0 = r7.values
            r0 = r0[r2]
            r0 = r0[r3]
            float[] r1 = r7.timePoints
            r1 = r1[r2]
            float r1 = r16 - r1
            float[] r4 = r7.slopeTemp
            r4 = r4[r3]
            float r1 = r1 * r4
            float r0 = r0 + r1
            r8.set$animation_core_release(r3, r0)
            int r3 = r3 + 1
            goto L44
        L5e:
            return
        L5f:
            r2 = r0[r3]
            int r2 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r2 > 0) goto L75
            r0 = r3
        L66:
            if (r0 >= r9) goto L74
            float[][] r1 = r7.values
            r1 = r1[r3]
            r1 = r1[r0]
            r8.set$animation_core_release(r0, r1)
            int r0 = r0 + 1
            goto L66
        L74:
            return
        L75:
            int r2 = r1 + (-1)
            r0 = r0[r2]
            int r0 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            if (r0 < 0) goto L8c
        L7d:
            if (r3 >= r9) goto L8b
            float[][] r0 = r7.values
            r0 = r0[r2]
            r0 = r0[r3]
            r8.set$animation_core_release(r3, r0)
            int r3 = r3 + 1
            goto L7d
        L8b:
            return
        L8c:
            int r1 = r1 + (-1)
            r10 = r18
        L90:
            if (r10 >= r1) goto Le2
            float[] r0 = r7.timePoints
            r0 = r0[r10]
            int r0 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            if (r0 != 0) goto La9
            r0 = r3
        L9b:
            if (r0 >= r9) goto La9
            float[][] r2 = r7.values
            r2 = r2[r10]
            r2 = r2[r0]
            r8.set$animation_core_release(r0, r2)
            int r0 = r0 + 1
            goto L9b
        La9:
            float[] r0 = r7.timePoints
            int r11 = r10 + 1
            r2 = r0[r11]
            int r4 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r4 >= 0) goto Le0
            r0 = r0[r10]
            float r12 = r2 - r0
            float r0 = r16 - r0
            float r13 = r0 / r12
            r14 = r3
        Lbc:
            if (r14 >= r9) goto Ldf
            float[][] r0 = r7.values
            r1 = r0[r10]
            r3 = r1[r14]
            r0 = r0[r11]
            r4 = r0[r14]
            float[][] r0 = r7.tangents
            r1 = r0[r10]
            r5 = r1[r14]
            r0 = r0[r11]
            r6 = r0[r14]
            r0 = r15
            r1 = r12
            r2 = r13
            float r0 = r0.interpolate(r1, r2, r3, r4, r5, r6)
            r8.set$animation_core_release(r14, r0)
            int r14 = r14 + 1
            goto Lbc
        Ldf:
            return
        Le0:
            r10 = r11
            goto L90
        Le2:
            return
    }

    public final void getSlope(float r16, androidx.compose.animation.core.AnimationVector r17, int r18) {
            r15 = this;
            r7 = r15
            r8 = r17
            float[] r0 = r7.timePoints
            int r1 = r0.length
            float[][] r2 = r7.values
            r3 = 0
            r2 = r2[r3]
            int r9 = r2.length
            r2 = r0[r3]
            int r2 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r2 > 0) goto L22
            r0 = r3
        L13:
            if (r0 >= r9) goto L21
            float[][] r1 = r7.tangents
            r1 = r1[r3]
            r1 = r1[r0]
            r8.set$animation_core_release(r0, r1)
            int r0 = r0 + 1
            goto L13
        L21:
            return
        L22:
            int r1 = r1 + (-1)
            r0 = r0[r1]
            int r0 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            if (r0 < 0) goto L39
        L2a:
            if (r3 >= r9) goto L38
            float[][] r0 = r7.tangents
            r0 = r0[r1]
            r0 = r0[r3]
            r8.set$animation_core_release(r3, r0)
            int r3 = r3 + 1
            goto L2a
        L38:
            return
        L39:
            r10 = r18
        L3b:
            if (r10 >= r1) goto L76
            float[] r0 = r7.timePoints
            int r11 = r10 + 1
            r2 = r0[r11]
            int r4 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r4 > 0) goto L74
            r0 = r0[r10]
            float r12 = r2 - r0
            float r0 = r16 - r0
            float r13 = r0 / r12
            r14 = r3
        L50:
            if (r14 >= r9) goto L76
            float[][] r0 = r7.values
            r1 = r0[r10]
            r3 = r1[r14]
            r0 = r0[r11]
            r4 = r0[r14]
            float[][] r0 = r7.tangents
            r1 = r0[r10]
            r5 = r1[r14]
            r0 = r0[r11]
            r6 = r0[r14]
            r0 = r15
            r1 = r12
            r2 = r13
            float r0 = r0.diff(r1, r2, r3, r4, r5, r6)
            float r0 = r0 / r12
            r8.set$animation_core_release(r14, r0)
            int r14 = r14 + 1
            goto L50
        L74:
            r10 = r11
            goto L3b
        L76:
            return
    }

    public final void getSlope(float r15, float[] r16) {
            r14 = this;
            r7 = r14
            float[] r0 = r7.timePoints
            int r1 = r0.length
            float[][] r2 = r7.values
            r3 = 0
            r2 = r2[r3]
            int r8 = r2.length
            r2 = r0[r3]
            int r4 = (r15 > r2 ? 1 : (r15 == r2 ? 0 : -1))
            if (r4 > 0) goto L12
            r0 = r2
            goto L1c
        L12:
            int r2 = r1 + (-1)
            r0 = r0[r2]
            int r2 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r2 < 0) goto L1b
            goto L1c
        L1b:
            r0 = r15
        L1c:
            int r1 = r1 + (-1)
            r9 = r3
        L1f:
            if (r9 >= r1) goto L58
            float[] r2 = r7.timePoints
            int r10 = r9 + 1
            r4 = r2[r10]
            int r5 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r5 > 0) goto L56
            r1 = r2[r9]
            float r11 = r4 - r1
            float r0 = r0 - r1
            float r12 = r0 / r11
            r13 = r3
        L33:
            if (r13 >= r8) goto L58
            float[][] r0 = r7.values
            r1 = r0[r9]
            r3 = r1[r13]
            r0 = r0[r10]
            r4 = r0[r13]
            float[][] r0 = r7.tangents
            r1 = r0[r9]
            r5 = r1[r13]
            r0 = r0[r10]
            r6 = r0[r13]
            r0 = r14
            r1 = r11
            r2 = r12
            float r0 = r0.diff(r1, r2, r3, r4, r5, r6)
            float r0 = r0 / r11
            r16[r13] = r0
            int r13 = r13 + 1
            goto L33
        L56:
            r9 = r10
            goto L1f
        L58:
            return
    }
}
