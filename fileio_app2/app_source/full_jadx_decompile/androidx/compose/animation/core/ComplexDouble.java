package androidx.compose.animation.core;
/* compiled from: ComplexDouble.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÂ\u0003J\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0011\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\nJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0011\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\nJ\u0011\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\nJ\u0011\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\nJ\u0011\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\nJ\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0000H\u0086\nR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u001a"}, d2 = {"Landroidx/compose/animation/core/ComplexDouble;", "", "_real", "", "_imaginary", "(DD)V", "imaginary", "getImaginary", "()D", "real", "getReal", "component1", "component2", "copy", "div", "other", "equals", "", "hashCode", "", "minus", "plus", "times", "toString", "", "unaryMinus", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComplexDouble {
    public static final int $stable = 8;
    private double _imaginary;
    private double _real;

    static {
            return
    }

    public ComplexDouble(double r1, double r3) {
            r0 = this;
            r0.<init>()
            r0._real = r1
            r0._imaginary = r3
            return
    }

    public static final /* synthetic */ double access$get_imaginary$p(androidx.compose.animation.core.ComplexDouble r2) {
            double r0 = r2._imaginary
            return r0
    }

    public static final /* synthetic */ double access$get_real$p(androidx.compose.animation.core.ComplexDouble r2) {
            double r0 = r2._real
            return r0
    }

    public static final /* synthetic */ void access$set_imaginary$p(androidx.compose.animation.core.ComplexDouble r0, double r1) {
            r0._imaginary = r1
            return
    }

    public static final /* synthetic */ void access$set_real$p(androidx.compose.animation.core.ComplexDouble r0, double r1) {
            r0._real = r1
            return
    }

    private final double component1() {
            r2 = this;
            double r0 = r2._real
            return r0
    }

    private final double component2() {
            r2 = this;
            double r0 = r2._imaginary
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.core.ComplexDouble copy$default(androidx.compose.animation.core.ComplexDouble r0, double r1, double r3, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            double r1 = r0._real
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            double r3 = r0._imaginary
        Lc:
            androidx.compose.animation.core.ComplexDouble r0 = r0.copy(r1, r3)
            return r0
    }

    public final androidx.compose.animation.core.ComplexDouble copy(double r2, double r4) {
            r1 = this;
            androidx.compose.animation.core.ComplexDouble r0 = new androidx.compose.animation.core.ComplexDouble
            r0.<init>(r2, r4)
            return r0
    }

    public final androidx.compose.animation.core.ComplexDouble div(double r3) {
            r2 = this;
            double r0 = access$get_real$p(r2)
            double r0 = r0 / r3
            access$set_real$p(r2, r0)
            double r0 = access$get_imaginary$p(r2)
            double r0 = r0 / r3
            access$set_imaginary$p(r2, r0)
            return r2
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.animation.core.ComplexDouble
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.core.ComplexDouble r8 = (androidx.compose.animation.core.ComplexDouble) r8
            double r3 = r7._real
            double r5 = r8._real
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L17
            return r2
        L17:
            double r3 = r7._imaginary
            double r5 = r8._imaginary
            int r8 = java.lang.Double.compare(r3, r5)
            if (r8 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final double getImaginary() {
            r2 = this;
            double r0 = r2._imaginary
            return r0
    }

    public final double getReal() {
            r2 = this;
            double r0 = r2._real
            return r0
    }

    public int hashCode() {
            r3 = this;
            double r0 = r3._real
            int r0 = java.lang.Double.hashCode(r0)
            int r0 = r0 * 31
            double r1 = r3._imaginary
            int r1 = java.lang.Double.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.animation.core.ComplexDouble minus(double r3) {
            r2 = this;
            double r3 = -r3
            double r0 = access$get_real$p(r2)
            double r0 = r0 + r3
            access$set_real$p(r2, r0)
            return r2
    }

    public final androidx.compose.animation.core.ComplexDouble minus(androidx.compose.animation.core.ComplexDouble r5) {
            r4 = this;
            double r0 = access$get_real$p(r5)
            r2 = -1
            double r2 = (double) r2
            double r0 = r0 * r2
            access$set_real$p(r5, r0)
            double r0 = access$get_imaginary$p(r5)
            double r0 = r0 * r2
            access$set_imaginary$p(r5, r0)
            double r0 = access$get_real$p(r4)
            double r2 = r5.getReal()
            double r0 = r0 + r2
            access$set_real$p(r4, r0)
            double r0 = access$get_imaginary$p(r4)
            double r2 = r5.getImaginary()
            double r0 = r0 + r2
            access$set_imaginary$p(r4, r0)
            return r4
    }

    public final androidx.compose.animation.core.ComplexDouble plus(double r3) {
            r2 = this;
            double r0 = access$get_real$p(r2)
            double r0 = r0 + r3
            access$set_real$p(r2, r0)
            return r2
    }

    public final androidx.compose.animation.core.ComplexDouble plus(androidx.compose.animation.core.ComplexDouble r5) {
            r4 = this;
            double r0 = access$get_real$p(r4)
            double r2 = r5.getReal()
            double r0 = r0 + r2
            access$set_real$p(r4, r0)
            double r0 = access$get_imaginary$p(r4)
            double r2 = r5.getImaginary()
            double r0 = r0 + r2
            access$set_imaginary$p(r4, r0)
            return r4
    }

    public final androidx.compose.animation.core.ComplexDouble times(double r3) {
            r2 = this;
            double r0 = access$get_real$p(r2)
            double r0 = r0 * r3
            access$set_real$p(r2, r0)
            double r0 = access$get_imaginary$p(r2)
            double r0 = r0 * r3
            access$set_imaginary$p(r2, r0)
            return r2
    }

    public final androidx.compose.animation.core.ComplexDouble times(androidx.compose.animation.core.ComplexDouble r7) {
            r6 = this;
            double r0 = r6.getReal()
            double r2 = r7.getReal()
            double r0 = r0 * r2
            double r2 = r6.getImaginary()
            double r4 = r7.getImaginary()
            double r2 = r2 * r4
            double r0 = r0 - r2
            access$set_real$p(r6, r0)
            double r0 = r6.getReal()
            double r2 = r7.getImaginary()
            double r0 = r0 * r2
            double r2 = r7.getReal()
            double r4 = r6.getImaginary()
            double r2 = r2 * r4
            double r0 = r0 + r2
            access$set_imaginary$p(r6, r0)
            return r6
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ComplexDouble(_real="
            r0.<init>(r1)
            double r1 = r3._real
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", _imaginary="
            java.lang.StringBuilder r0 = r0.append(r1)
            double r1 = r3._imaginary
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final androidx.compose.animation.core.ComplexDouble unaryMinus() {
            r4 = this;
            double r0 = access$get_real$p(r4)
            r2 = -1
            double r2 = (double) r2
            double r0 = r0 * r2
            access$set_real$p(r4, r0)
            double r0 = access$get_imaginary$p(r4)
            double r0 = r0 * r2
            access$set_imaginary$p(r4, r0)
            return r4
    }
}
