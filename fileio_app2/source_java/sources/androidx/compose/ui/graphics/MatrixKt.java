package androidx.compose.ui.graphics;
/* compiled from: Matrix.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a2\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0014\u0010\n\u001a\u00020\u000b*\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"dot", "", "m1", "Landroidx/compose/ui/graphics/Matrix;", "row", "", "m2", "column", "dot-p89u6pk", "([FI[FI)F", "isIdentity", "", "isIdentity-58bKbWc", "([F)Z", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MatrixKt {
    /* renamed from: access$dot-p89u6pk  reason: not valid java name */
    public static final /* synthetic */ float m4093access$dotp89u6pk(float[] r0, int r1, float[] r2, int r3) {
            float r0 = m4094dotp89u6pk(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: dot-p89u6pk  reason: not valid java name */
    private static final float m4094dotp89u6pk(float[] r3, int r4, float[] r5, int r6) {
            r0 = 4
            int r4 = r4 * r0
            r1 = r3[r4]
            r2 = r5[r6]
            float r1 = r1 * r2
            int r2 = r4 + 1
            r2 = r3[r2]
            int r0 = r0 + r6
            r0 = r5[r0]
            float r2 = r2 * r0
            float r1 = r1 + r2
            int r0 = r4 + 2
            r0 = r3[r0]
            r2 = 8
            int r2 = r2 + r6
            r2 = r5[r2]
            float r0 = r0 * r2
            float r1 = r1 + r0
            int r4 = r4 + 3
            r3 = r3[r4]
            r4 = 12
            int r4 = r4 + r6
            r4 = r5[r4]
            float r3 = r3 * r4
            float r1 = r1 + r3
            return r1
    }

    /* renamed from: isIdentity-58bKbWc  reason: not valid java name */
    public static final boolean m4095isIdentity58bKbWc(float[] r6) {
            r0 = 0
            r1 = r0
        L2:
            r2 = 4
            if (r1 >= r2) goto L1e
            r3 = r0
        L6:
            if (r3 >= r2) goto L1b
            if (r1 != r3) goto Ld
            r4 = 1065353216(0x3f800000, float:1.0)
            goto Le
        Ld:
            r4 = 0
        Le:
            int r5 = r1 * 4
            int r5 = r5 + r3
            r5 = r6[r5]
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L1a
            int r3 = r3 + 1
            goto L6
        L1a:
            return r0
        L1b:
            int r1 = r1 + 1
            goto L2
        L1e:
            r6 = 1
            return r6
    }
}
