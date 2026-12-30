package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface I {
    static void a(Z.I r6, Y.g r7) {
            Z.i r6 = (Z.C0208i) r6
            android.graphics.RectF r0 = r6.f3272b
            if (r0 != 0) goto Ld
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r6.f3272b = r0
        Ld:
            android.graphics.RectF r0 = r6.f3272b
            D1.i.b(r0)
            float r1 = r7.f3106d
            float r2 = r7.f3104b
            float r3 = r7.f3103a
            float r4 = r7.f3105c
            r0.set(r3, r2, r4, r1)
            float[] r0 = r6.f3273c
            if (r0 != 0) goto L27
            r0 = 8
            float[] r0 = new float[r0]
            r6.f3273c = r0
        L27:
            float[] r0 = r6.f3273c
            D1.i.b(r0)
            long r1 = r7.f3107e
            float r3 = Y.a.b(r1)
            r4 = 0
            r0[r4] = r3
            float r1 = Y.a.c(r1)
            r2 = 1
            r0[r2] = r1
            long r3 = r7.f3108f
            float r1 = Y.a.b(r3)
            r5 = 2
            r0[r5] = r1
            float r1 = Y.a.c(r3)
            r3 = 3
            r0[r3] = r1
            long r3 = r7.f3109g
            float r1 = Y.a.b(r3)
            r5 = 4
            r0[r5] = r1
            float r1 = Y.a.c(r3)
            r3 = 5
            r0[r3] = r1
            long r3 = r7.f3110h
            float r7 = Y.a.b(r3)
            r1 = 6
            r0[r1] = r7
            float r7 = Y.a.c(r3)
            r1 = 7
            r0[r1] = r7
            android.graphics.RectF r7 = r6.f3272b
            D1.i.b(r7)
            float[] r0 = r6.f3273c
            D1.i.b(r0)
            int r1 = m.AbstractC0457g.c(r2)
            if (r1 == 0) goto L87
            if (r1 != r2) goto L81
            android.graphics.Path$Direction r1 = android.graphics.Path.Direction.CW
            goto L89
        L81:
            M1.o r6 = new M1.o
            r6.<init>()
            throw r6
        L87:
            android.graphics.Path$Direction r1 = android.graphics.Path.Direction.CCW
        L89:
            android.graphics.Path r6 = r6.f3271a
            r6.addRoundRect(r7, r0, r1)
            return
    }
}
