package androidx.compose.animation.core;
/* compiled from: SpringEstimation.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a0\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007\u001a8\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007\u001a0\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\fH\u0007\u001a(\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002\u001a8\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002\u001a0\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002\u001a(\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002\u001a9\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001aH\u0082\b\u001a\r\u0010\u001c\u001a\u00020\u001d*\u00020\u0004H\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"MAX_LONG_MILLIS", "", "estimateAnimationDurationMillis", "stiffness", "", "dampingRatio", "initialVelocity", "initialDisplacement", "delta", "springConstant", "dampingCoefficient", "mass", "", "estimateCriticallyDamped", "firstRoot", "Landroidx/compose/animation/core/ComplexDouble;", "p0", "v0", "estimateDurationInternal", "secondRoot", "initialPosition", "estimateOverDamped", "estimateUnderDamped", "iterateNewtonsMethod", "x", "fn", "Lkotlin/Function1;", "fnPrime", "isNotFinite", "", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SpringEstimationKt {
    private static final long MAX_LONG_MILLIS = 9223372036854L;

    public static final long estimateAnimationDurationMillis(double r12, double r14, double r16, double r18, double r20) {
            r0 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r0 = r0 * r14
            double r2 = java.lang.Math.sqrt(r12)
            double r0 = r0 * r2
            double r2 = r0 * r0
            r4 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r4 = r4 * r12
            double r2 = r2 - r4
            double r0 = -r0
            androidx.compose.animation.core.ComplexDouble r4 = androidx.compose.animation.core.ComplexDoubleKt.complexSqrt(r2)
            double r5 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r4)
            double r5 = r5 + r0
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r4, r5)
            double r5 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r4)
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r5 = r5 * r7
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r4, r5)
            double r5 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r4)
            double r5 = r5 * r7
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r4, r5)
            androidx.compose.animation.core.ComplexDouble r3 = androidx.compose.animation.core.ComplexDoubleKt.complexSqrt(r2)
            double r5 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r3)
            r2 = -1
            double r9 = (double) r2
            double r5 = r5 * r9
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r3, r5)
            double r5 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r3)
            double r5 = r5 * r9
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r3, r5)
            double r5 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r3)
            double r5 = r5 + r0
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r3, r5)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r3)
            double r0 = r0 * r7
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r3, r0)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r3)
            double r0 = r0 * r7
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r3, r0)
            r2 = r4
            r4 = r14
            r6 = r16
            r8 = r18
            r10 = r20
            long r0 = estimateDurationInternal(r2, r3, r4, r6, r8, r10)
            return r0
    }

    public static final long estimateAnimationDurationMillis(double r16, double r18, double r20, double r22, double r24, double r26) {
            r0 = r18
            double r2 = r16 * r20
            double r2 = java.lang.Math.sqrt(r2)
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = r2 * r4
            double r8 = r0 / r2
            double r2 = r0 * r0
            r6 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r6 = r6 * r20
            double r6 = r6 * r16
            double r2 = r2 - r6
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 * r20
            double r6 = r6 / r4
            double r0 = -r0
            androidx.compose.animation.core.ComplexDouble r4 = androidx.compose.animation.core.ComplexDoubleKt.complexSqrt(r2)
            double r10 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r4)
            double r10 = r10 + r0
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r4, r10)
            double r10 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r4)
            double r10 = r10 * r6
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r4, r10)
            double r10 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r4)
            double r10 = r10 * r6
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r4, r10)
            androidx.compose.animation.core.ComplexDouble r2 = androidx.compose.animation.core.ComplexDoubleKt.complexSqrt(r2)
            double r10 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r2)
            r3 = -1
            double r12 = (double) r3
            double r10 = r10 * r12
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r2, r10)
            double r10 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r2)
            double r10 = r10 * r12
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r2, r10)
            double r10 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r2)
            double r10 = r10 + r0
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r2, r10)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r2)
            double r0 = r0 * r6
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r2, r0)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r2)
            double r0 = r0 * r6
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r2, r0)
            r6 = r4
            r7 = r2
            r10 = r22
            r12 = r24
            r14 = r26
            long r0 = estimateDurationInternal(r6, r7, r8, r10, r12, r14)
            return r0
    }

    public static final long estimateAnimationDurationMillis(float r10, float r11, float r12, float r13, float r14) {
            r0 = 0
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb
            r10 = 9223372036854(0x8637bd05af6, double:4.5569512622224E-311)
            return r10
        Lb:
            double r0 = (double) r10
            double r2 = (double) r11
            double r4 = (double) r12
            double r6 = (double) r13
            double r8 = (double) r14
            long r10 = estimateAnimationDurationMillis(r0, r2, r4, r6, r8)
            return r10
    }

    private static final double estimateCriticallyDamped(androidx.compose.animation.core.ComplexDouble r20, double r21, double r23, double r25) {
            r0 = r25
            double r2 = r20.getReal()
            double r4 = r2 * r21
            double r6 = r23 - r4
            double r8 = r0 / r21
            double r8 = java.lang.Math.abs(r8)
            double r8 = java.lang.Math.log(r8)
            double r8 = r8 / r2
            double r10 = r0 / r6
            double r10 = java.lang.Math.abs(r10)
            double r10 = java.lang.Math.log(r10)
            r14 = r10
            r13 = 0
        L21:
            r12 = 6
            if (r13 >= r12) goto L32
            double r14 = r14 / r2
            double r14 = java.lang.Math.abs(r14)
            double r14 = java.lang.Math.log(r14)
            double r14 = r10 - r14
            int r13 = r13 + 1
            goto L21
        L32:
            double r14 = r14 / r2
            boolean r10 = java.lang.Double.isInfinite(r8)
            r11 = 1
            if (r10 != 0) goto L42
            boolean r10 = java.lang.Double.isNaN(r8)
            if (r10 != 0) goto L42
            r10 = r11
            goto L43
        L42:
            r10 = 0
        L43:
            if (r10 != 0) goto L47
            r8 = r14
            goto L5d
        L47:
            boolean r10 = java.lang.Double.isInfinite(r14)
            if (r10 != 0) goto L55
            boolean r10 = java.lang.Double.isNaN(r14)
            if (r10 != 0) goto L55
            r10 = r11
            goto L56
        L55:
            r10 = 0
        L56:
            if (r10 != 0) goto L59
            goto L5d
        L59:
            double r8 = java.lang.Math.max(r8, r14)
        L5d:
            double r12 = r4 + r6
            double r12 = -r12
            double r14 = r2 * r6
            double r12 = r12 / r14
            double r14 = r2 * r12
            double r16 = java.lang.Math.exp(r14)
            double r16 = r16 * r21
            double r18 = r6 * r12
            double r14 = java.lang.Math.exp(r14)
            double r18 = r18 * r14
            double r14 = r16 + r18
            boolean r10 = java.lang.Double.isNaN(r12)
            if (r10 != 0) goto L9e
            r16 = 0
            int r10 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r10 > 0) goto L82
            goto L9e
        L82:
            int r10 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r10 <= 0) goto L96
            double r12 = -r14
            int r10 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r10 >= 0) goto L96
            int r10 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r10 >= 0) goto L9e
            int r10 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r10 <= 0) goto L9e
            r8 = r16
            goto L9e
        L96:
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r8 = r8 / r2
            double r8 = -r8
            double r12 = r21 / r6
            double r8 = r8 - r12
            goto L9f
        L9e:
            double r0 = -r0
        L9f:
            r12 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            r10 = 0
        La5:
            r14 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 <= 0) goto Ld8
            r12 = 100
            if (r10 >= r12) goto Ld8
            int r10 = r10 + 1
            double r12 = r6 * r8
            double r12 = r21 + r12
            double r14 = r2 * r8
            double r16 = java.lang.Math.exp(r14)
            double r12 = r12 * r16
            double r12 = r12 + r0
            r23 = r0
            double r0 = (double) r11
            double r0 = r0 + r14
            double r0 = r0 * r6
            double r0 = r0 + r4
            double r14 = java.lang.Math.exp(r14)
            double r0 = r0 * r14
            double r12 = r12 / r0
            double r0 = r8 - r12
            double r8 = r8 - r0
            double r12 = java.lang.Math.abs(r8)
            r8 = r0
            r0 = r23
            goto La5
        Ld8:
            return r8
    }

    private static final long estimateDurationInternal(androidx.compose.animation.core.ComplexDouble r10, androidx.compose.animation.core.ComplexDouble r11, double r12, double r14, double r16, double r18) {
            r0 = r14
            r2 = 0
            int r4 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r4 != 0) goto Le
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Le
            r0 = 0
            return r0
        Le:
            if (r4 >= 0) goto L11
            double r0 = -r0
        L11:
            double r4 = java.lang.Math.abs(r16)
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r6 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r6 <= 0) goto L25
            r2 = r10
            r3 = r11
            r6 = r0
            r8 = r18
            double r0 = estimateOverDamped(r2, r3, r4, r6, r8)
            goto L3a
        L25:
            int r2 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r2 >= 0) goto L32
            r11 = r4
            r13 = r0
            r15 = r18
            double r0 = estimateUnderDamped(r10, r11, r13, r15)
            goto L3a
        L32:
            r11 = r4
            r13 = r0
            r15 = r18
            double r0 = estimateCriticallyDamped(r10, r11, r13, r15)
        L3a:
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r0 = r0 * r2
            long r0 = (long) r0
            return r0
    }

    private static final double estimateOverDamped(androidx.compose.animation.core.ComplexDouble r29, androidx.compose.animation.core.ComplexDouble r30, double r31, double r33, double r35) {
            r0 = r35
            double r12 = r29.getReal()
            double r14 = r30.getReal()
            double r2 = r12 * r31
            double r2 = r2 - r33
            double r16 = r12 - r14
            double r10 = r2 / r16
            double r18 = r31 - r10
            double r2 = r0 / r18
            double r2 = java.lang.Math.abs(r2)
            double r2 = java.lang.Math.log(r2)
            double r2 = r2 / r12
            double r4 = r0 / r10
            double r4 = java.lang.Math.abs(r4)
            double r4 = java.lang.Math.log(r4)
            double r4 = r4 / r14
            boolean r6 = java.lang.Double.isInfinite(r2)
            r7 = 1
            r20 = 0
            if (r6 != 0) goto L3b
            boolean r6 = java.lang.Double.isNaN(r2)
            if (r6 != 0) goto L3b
            r6 = r7
            goto L3d
        L3b:
            r6 = r20
        L3d:
            if (r6 != 0) goto L42
            r21 = r4
            goto L5a
        L42:
            boolean r6 = java.lang.Double.isInfinite(r4)
            if (r6 != 0) goto L4f
            boolean r6 = java.lang.Double.isNaN(r4)
            if (r6 != 0) goto L4f
            goto L51
        L4f:
            r7 = r20
        L51:
            if (r7 != 0) goto L54
            goto L58
        L54:
            double r2 = java.lang.Math.max(r2, r4)
        L58:
            r21 = r2
        L5a:
            double r23 = r18 * r12
            double r2 = -r10
            double r2 = r2 * r14
            double r2 = r23 / r2
            double r2 = java.lang.Math.log(r2)
            double r4 = r14 - r12
            double r6 = r2 / r4
            boolean r2 = java.lang.Double.isNaN(r6)
            if (r2 != 0) goto La4
            r25 = 0
            int r2 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r2 > 0) goto L75
            goto La4
        L75:
            int r2 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r2 <= 0) goto L94
            r2 = r18
            r4 = r12
            r8 = r10
            r27 = r10
            r10 = r14
            double r2 = estimateOverDamped$xInflection(r2, r4, r6, r8, r10)
            double r2 = -r2
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L96
            int r2 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r2 <= 0) goto La6
            int r2 = (r18 > r25 ? 1 : (r18 == r25 ? 0 : -1))
            if (r2 >= 0) goto La6
            r21 = r25
            goto La6
        L94:
            r27 = r10
        L96:
            double r10 = r27 * r14
            double r10 = r10 * r14
            double r2 = -r10
            double r4 = r23 * r12
            double r2 = r2 / r4
            double r2 = java.lang.Math.log(r2)
            double r21 = r2 / r16
            goto La7
        La4:
            r27 = r10
        La6:
            double r0 = -r0
        La7:
            double r2 = r12 * r21
            double r2 = java.lang.Math.exp(r2)
            double r2 = r2 * r23
            double r10 = r27 * r14
            double r4 = r14 * r21
            double r4 = java.lang.Math.exp(r4)
            double r4 = r4 * r10
            double r2 = r2 + r4
            double r2 = java.lang.Math.abs(r2)
            r4 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto Lc7
            return r21
        Lc7:
            r2 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            r4 = r20
        Lce:
            r5 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto L109
            r2 = 100
            if (r4 >= r2) goto L109
            int r4 = r4 + 1
            double r2 = r12 * r21
            double r5 = java.lang.Math.exp(r2)
            double r5 = r5 * r18
            double r7 = r14 * r21
            double r16 = java.lang.Math.exp(r7)
            double r16 = r16 * r27
            double r5 = r5 + r16
            double r5 = r5 + r0
            double r2 = java.lang.Math.exp(r2)
            double r2 = r2 * r23
            double r7 = java.lang.Math.exp(r7)
            double r7 = r7 * r10
            double r2 = r2 + r7
            double r5 = r5 / r2
            double r2 = r21 - r5
            double r21 = r21 - r2
            double r5 = java.lang.Math.abs(r21)
            r21 = r2
            r2 = r5
            goto Lce
        L109:
            return r21
    }

    private static final double estimateOverDamped$xInflection(double r0, double r2, double r4, double r6, double r8) {
            double r2 = r2 * r4
            double r2 = java.lang.Math.exp(r2)
            double r0 = r0 * r2
            double r8 = r8 * r4
            double r2 = java.lang.Math.exp(r8)
            double r6 = r6 * r2
            double r0 = r0 + r6
            return r0
    }

    private static final double estimateUnderDamped(androidx.compose.animation.core.ComplexDouble r4, double r5, double r7, double r9) {
            double r0 = r4.getReal()
            double r2 = r0 * r5
            double r7 = r7 - r2
            double r2 = r4.getImaginary()
            double r7 = r7 / r2
            double r5 = r5 * r5
            double r7 = r7 * r7
            double r5 = r5 + r7
            double r4 = java.lang.Math.sqrt(r5)
            double r9 = r9 / r4
            double r4 = java.lang.Math.log(r9)
            double r4 = r4 / r0
            return r4
    }

    private static final boolean isNotFinite(double r2) {
            boolean r0 = java.lang.Double.isInfinite(r2)
            r1 = 1
            if (r0 != 0) goto Lf
            boolean r2 = java.lang.Double.isNaN(r2)
            if (r2 != 0) goto Lf
            r2 = r1
            goto L10
        Lf:
            r2 = 0
        L10:
            r2 = r2 ^ r1
            return r2
    }

    private static final double iterateNewtonsMethod(double r2, kotlin.jvm.functions.Function1<? super java.lang.Double, java.lang.Double> r4, kotlin.jvm.functions.Function1<? super java.lang.Double, java.lang.Double> r5) {
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            java.lang.Object r4 = r4.invoke(r0)
            java.lang.Number r4 = (java.lang.Number) r4
            double r0 = r4.doubleValue()
            java.lang.Double r4 = java.lang.Double.valueOf(r2)
            java.lang.Object r4 = r5.invoke(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            double r4 = r4.doubleValue()
            double r0 = r0 / r4
            double r2 = r2 - r0
            return r2
    }
}
