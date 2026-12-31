package androidx.compose.animation;
/* compiled from: SplineBasedDecay.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u000e\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"EndTension", "", "Inflection", "P1", "P2", "StartTension", "computeSplineInfo", "", "splinePositions", "", "splineTimes", "nbSamples", "", "splineBasedDecay", "Landroidx/compose/animation/core/DecayAnimationSpec;", "T", "density", "Landroidx/compose/ui/unit/Density;", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SplineBasedDecayKt {
    private static final float EndTension = 1.0f;
    private static final float Inflection = 0.35f;
    private static final float P1 = 0.175f;
    private static final float P2 = 0.35000002f;
    private static final float StartTension = 0.5f;

    public static final /* synthetic */ void access$computeSplineInfo(float[] r0, float[] r1, int r2) {
            computeSplineInfo(r0, r1, r2)
            return
    }

    private static final void computeSplineInfo(float[] r19, float[] r20, int r21) {
            r0 = r21
            r1 = 0
            r2 = 0
            r3 = r2
            r2 = r1
        L6:
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r3 >= r0) goto L83
            float r5 = (float) r3
            float r6 = (float) r0
            float r5 = r5 / r6
            r6 = r4
        Le:
            float r7 = r6 - r1
            r8 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r8
            float r7 = r7 + r1
            r9 = 1077936128(0x40400000, float:3.0)
            float r10 = r7 * r9
            float r11 = r4 - r7
            float r10 = r10 * r11
            r12 = 1043542835(0x3e333333, float:0.175)
            float r13 = r11 * r12
            r14 = 1051931444(0x3eb33334, float:0.35000002)
            float r15 = r7 * r14
            float r13 = r13 + r15
            float r13 = r13 * r10
            float r15 = r7 * r7
            float r15 = r15 * r7
            float r13 = r13 + r15
            float r16 = r13 - r5
            float r14 = java.lang.Math.abs(r16)
            double r8 = (double) r14
            r17 = 4532020583610935537(0x3ee4f8b588e368f1, double:1.0E-5)
            int r8 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r8 < 0) goto L43
            int r8 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r8 <= 0) goto L41
            r6 = r7
            goto Le
        L41:
            r1 = r7
            goto Le
        L43:
            r6 = 1056964608(0x3f000000, float:0.5)
            float r11 = r11 * r6
            float r11 = r11 + r7
            float r10 = r10 * r11
            float r10 = r10 + r15
            r19[r3] = r10
            r7 = r4
        L4c:
            float r8 = r7 - r2
            r9 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 / r9
            float r8 = r8 + r2
            r10 = 1077936128(0x40400000, float:3.0)
            float r11 = r8 * r10
            float r13 = r4 - r8
            float r11 = r11 * r13
            float r14 = r13 * r6
            float r14 = r14 + r8
            float r14 = r14 * r11
            float r15 = r8 * r8
            float r15 = r15 * r8
            float r14 = r14 + r15
            float r16 = r14 - r5
            float r6 = java.lang.Math.abs(r16)
            double r9 = (double) r6
            int r6 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r6 < 0) goto L76
            int r6 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r6 <= 0) goto L72
            r7 = r8
            goto L73
        L72:
            r2 = r8
        L73:
            r6 = 1056964608(0x3f000000, float:0.5)
            goto L4c
        L76:
            float r13 = r13 * r12
            r4 = 1051931444(0x3eb33334, float:0.35000002)
            float r8 = r8 * r4
            float r13 = r13 + r8
            float r11 = r11 * r13
            float r11 = r11 + r15
            r20[r3] = r11
            int r3 = r3 + 1
            goto L6
        L83:
            r20[r0] = r4
            r19[r0] = r4
            return
    }

    public static final <T> androidx.compose.animation.core.DecayAnimationSpec<T> splineBasedDecay(androidx.compose.ui.unit.Density r1) {
            androidx.compose.animation.SplineBasedFloatDecayAnimationSpec r0 = new androidx.compose.animation.SplineBasedFloatDecayAnimationSpec
            r0.<init>(r1)
            androidx.compose.animation.core.FloatDecayAnimationSpec r0 = (androidx.compose.animation.core.FloatDecayAnimationSpec) r0
            androidx.compose.animation.core.DecayAnimationSpec r1 = androidx.compose.animation.core.DecayAnimationSpecKt.generateDecayAnimationSpec(r0)
            return r1
    }
}
