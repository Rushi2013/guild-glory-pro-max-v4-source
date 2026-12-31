package androidx.compose.ui.graphics;
/* compiled from: AndroidMatrixConversions.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\t"}, d2 = {"setFrom", "", "Landroid/graphics/Matrix;", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "setFrom-EL8BTi8", "(Landroid/graphics/Matrix;[F)V", "setFrom-tU-YjHk", "([FLandroid/graphics/Matrix;)V", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidMatrixConversions_androidKt {
    /* renamed from: setFrom-EL8BTi8  reason: not valid java name */
    public static final void m3710setFromEL8BTi8(android.graphics.Matrix r21, float[] r22) {
            r0 = 0
            r1 = r22[r0]
            r2 = 1
            r3 = r22[r2]
            r4 = 2
            r5 = r22[r4]
            r6 = 3
            r7 = r22[r6]
            r8 = 4
            r9 = r22[r8]
            r10 = 5
            r11 = r22[r10]
            r12 = 6
            r13 = r22[r12]
            r14 = 7
            r15 = r22[r14]
            r16 = 8
            r17 = r22[r16]
            r18 = 12
            r18 = r22[r18]
            r19 = 13
            r19 = r22[r19]
            r20 = 15
            r20 = r22[r20]
            r22[r0] = r1
            r22[r2] = r9
            r22[r4] = r18
            r22[r6] = r3
            r22[r8] = r11
            r22[r10] = r19
            r22[r12] = r7
            r22[r14] = r15
            r22[r16] = r20
            r21.setValues(r22)
            r22[r0] = r1
            r22[r2] = r3
            r22[r4] = r5
            r22[r6] = r7
            r22[r8] = r9
            r22[r10] = r11
            r22[r12] = r13
            r22[r14] = r15
            r22[r16] = r17
            return
    }

    /* renamed from: setFrom-tU-YjHk  reason: not valid java name */
    public static final void m3711setFromtUYjHk(float[] r19, android.graphics.Matrix r20) {
            r0 = r19
            r1 = r20
            r1.getValues(r0)
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r4 = r0[r3]
            r5 = 2
            r6 = r0[r5]
            r7 = 3
            r8 = r0[r7]
            r9 = 4
            r10 = r0[r9]
            r11 = 5
            r12 = r0[r11]
            r13 = 6
            r14 = r0[r13]
            r15 = 7
            r16 = r0[r15]
            r17 = 8
            r18 = r0[r17]
            r0[r1] = r2
            r0[r3] = r8
            r1 = 0
            r0[r5] = r1
            r0[r7] = r14
            r0[r9] = r4
            r0[r11] = r10
            r0[r13] = r1
            r0[r15] = r16
            r0[r17] = r1
            r2 = 9
            r0[r2] = r1
            r2 = 10
            r3 = 1065353216(0x3f800000, float:1.0)
            r0[r2] = r3
            r2 = 11
            r0[r2] = r1
            r2 = 12
            r0[r2] = r6
            r2 = 13
            r0[r2] = r12
            r2 = 14
            r0[r2] = r1
            r1 = 15
            r0[r1] = r18
            return
    }
}
