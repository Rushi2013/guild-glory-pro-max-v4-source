package androidx.graphics.path;
/* compiled from: ConicConverter.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0004J1\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0082 J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0006R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Landroidx/graphics/path/ConicConverter;", "", "()V", "currentQuadratic", "", "getCurrentQuadratic", "()I", "setCurrentQuadratic", "(I)V", "<set-?>", "quadraticCount", "getQuadraticCount", "quadraticData", "", "convert", "", "points", "weight", "", "tolerance", "offset", "internalConicToQuadratics", "conicPoints", "quadraticPoints", "nextQuadratic", "", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ConicConverter {
    private int currentQuadratic;
    private int quadraticCount;
    private float[] quadraticData;

    public ConicConverter() {
            r1 = this;
            r1.<init>()
            r0 = 130(0x82, float:1.82E-43)
            float[] r0 = new float[r0]
            r1.quadraticData = r0
            return
    }

    public static /* synthetic */ void convert$default(androidx.graphics.path.ConicConverter r0, float[] r1, float r2, float r3, int r4, int r5, java.lang.Object r6) {
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            r0.convert(r1, r2, r3, r4)
            return
    }

    private final native int internalConicToQuadratics(float[] r1, int r2, float[] r3, float r4, float r5);

    public static /* synthetic */ boolean nextQuadratic$default(androidx.graphics.path.ConicConverter r0, float[] r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            boolean r0 = r0.nextQuadratic(r1, r2)
            return r0
    }

    public final void convert(float[] r9, float r10, float r11, int r12) {
            r8 = this;
            java.lang.String r0 = "points"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            float[] r4 = r8.quadraticData
            r1 = r8
            r2 = r9
            r3 = r12
            r5 = r10
            r6 = r11
            int r0 = r1.internalConicToQuadratics(r2, r3, r4, r5, r6)
            r8.quadraticCount = r0
            int r0 = r0 * 4
            int r0 = r0 + 2
            float[] r1 = r8.quadraticData
            int r1 = r1.length
            if (r0 <= r1) goto L2a
            float[] r5 = new float[r0]
            r8.quadraticData = r5
            r2 = r8
            r3 = r9
            r4 = r12
            r6 = r10
            r7 = r11
            int r9 = r2.internalConicToQuadratics(r3, r4, r5, r6, r7)
            r8.quadraticCount = r9
        L2a:
            r9 = 0
            r8.currentQuadratic = r9
            return
    }

    public final int getCurrentQuadratic() {
            r1 = this;
            int r0 = r1.currentQuadratic
            return r0
    }

    public final int getQuadraticCount() {
            r1 = this;
            int r0 = r1.quadraticCount
            return r0
    }

    public final boolean nextQuadratic(float[] r6, int r7) {
            r5 = this;
            java.lang.String r0 = "points"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5.currentQuadratic
            int r1 = r5.quadraticCount
            if (r0 >= r1) goto L40
            int r1 = r0 * 4
            float[] r2 = r5.quadraticData
            r3 = r2[r1]
            r6[r7] = r3
            int r3 = r7 + 1
            int r4 = r1 + 1
            r4 = r2[r4]
            r6[r3] = r4
            int r3 = r7 + 2
            int r4 = r1 + 2
            r4 = r2[r4]
            r6[r3] = r4
            int r3 = r7 + 3
            int r4 = r1 + 3
            r4 = r2[r4]
            r6[r3] = r4
            int r3 = r7 + 4
            int r4 = r1 + 4
            r4 = r2[r4]
            r6[r3] = r4
            int r7 = r7 + 5
            int r1 = r1 + 5
            r1 = r2[r1]
            r6[r7] = r1
            r6 = 1
            int r0 = r0 + r6
            r5.currentQuadratic = r0
            return r6
        L40:
            r6 = 0
            return r6
    }

    public final void setCurrentQuadratic(int r1) {
            r0 = this;
            r0.currentQuadratic = r1
            return
    }
}
