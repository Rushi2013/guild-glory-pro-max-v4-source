package androidx.compose.animation.core;
/* compiled from: ComplexDouble.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\u001a,\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0000\u001a\u0015\u0010\t\u001a\u00020\u0002*\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0080\n\u001a\u0015\u0010\u000b\u001a\u00020\u0002*\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0080\n\u001a\u0015\u0010\f\u001a\u00020\u0002*\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0080\n¨\u0006\r"}, d2 = {"complexQuadraticFormula", "Lkotlin/Pair;", "Landroidx/compose/animation/core/ComplexDouble;", "a", "", "b", "c", "complexSqrt", "num", "minus", "other", "plus", "times", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComplexDoubleKt {
    public static final kotlin.Pair<androidx.compose.animation.core.ComplexDouble, androidx.compose.animation.core.ComplexDouble> complexQuadraticFormula(double r4, double r6, double r8) {
            double r0 = r6 * r6
            r2 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r2 = r2 * r4
            double r2 = r2 * r8
            double r0 = r0 - r2
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r4 = r4 * r8
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r8 = r8 / r4
            double r4 = -r6
            androidx.compose.animation.core.ComplexDouble r6 = complexSqrt(r0)
            double r2 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r6)
            double r2 = r2 + r4
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r6, r2)
            double r2 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r6)
            double r2 = r2 * r8
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r6, r2)
            double r2 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r6)
            double r2 = r2 * r8
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r6, r2)
            androidx.compose.animation.core.ComplexDouble r7 = complexSqrt(r0)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r7)
            r2 = -1
            double r2 = (double) r2
            double r0 = r0 * r2
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r7, r0)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r7)
            double r0 = r0 * r2
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r7, r0)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r7)
            double r0 = r0 + r4
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r7, r0)
            double r4 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r7)
            double r4 = r4 * r8
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r7, r4)
            double r4 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r7)
            double r4 = r4 * r8
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r7, r4)
            kotlin.Pair r4 = kotlin.TuplesKt.to(r6, r7)
            return r4
    }

    public static final androidx.compose.animation.core.ComplexDouble complexSqrt(double r3) {
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 >= 0) goto L14
            androidx.compose.animation.core.ComplexDouble r2 = new androidx.compose.animation.core.ComplexDouble
            double r3 = java.lang.Math.abs(r3)
            double r3 = java.lang.Math.sqrt(r3)
            r2.<init>(r0, r3)
            goto L1d
        L14:
            androidx.compose.animation.core.ComplexDouble r2 = new androidx.compose.animation.core.ComplexDouble
            double r3 = java.lang.Math.sqrt(r3)
            r2.<init>(r3, r0)
        L1d:
            return r2
    }

    public static final androidx.compose.animation.core.ComplexDouble minus(double r4, androidx.compose.animation.core.ComplexDouble r6) {
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r6)
            r2 = -1
            double r2 = (double) r2
            double r0 = r0 * r2
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r6, r0)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r6)
            double r0 = r0 * r2
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r6, r0)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r6)
            double r0 = r0 + r4
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r6, r0)
            return r6
    }

    public static final androidx.compose.animation.core.ComplexDouble plus(double r2, androidx.compose.animation.core.ComplexDouble r4) {
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r4)
            double r0 = r0 + r2
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r4, r0)
            return r4
    }

    public static final androidx.compose.animation.core.ComplexDouble times(double r2, androidx.compose.animation.core.ComplexDouble r4) {
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_real$p(r4)
            double r0 = r0 * r2
            androidx.compose.animation.core.ComplexDouble.access$set_real$p(r4, r0)
            double r0 = androidx.compose.animation.core.ComplexDouble.access$get_imaginary$p(r4)
            double r0 = r0 * r2
            androidx.compose.animation.core.ComplexDouble.access$set_imaginary$p(r4, r0)
            return r4
    }
}
