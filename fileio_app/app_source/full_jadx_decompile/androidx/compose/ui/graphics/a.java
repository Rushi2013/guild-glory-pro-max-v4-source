package androidx.compose.ui.graphics;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {
    public static final S.q a(kotlin.jvm.functions.Function1 r1) {
            androidx.compose.ui.graphics.BlockGraphicsLayerElement r0 = new androidx.compose.ui.graphics.BlockGraphicsLayerElement
            r0.<init>(r1)
            return r0
    }

    public static S.q b(S.q r22, float r23, float r24, Z.O r25, boolean r26, int r27) {
            r0 = r27
            r1 = r0 & 4
            if (r1 == 0) goto La
            r1 = 1065353216(0x3f800000, float:1.0)
            r5 = r1
            goto Lc
        La:
            r5 = r23
        Lc:
            r1 = r0 & 32
            if (r1 == 0) goto L13
            r1 = 0
            r8 = r1
            goto L15
        L13:
            r8 = r24
        L15:
            long r13 = Z.T.f3252b
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L1f
            E0.a r1 = Z.J.f3203a
            r15 = r1
            goto L21
        L1f:
            r15 = r25
        L21:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L29
            r0 = 0
            r16 = r0
            goto L2b
        L29:
            r16 = r26
        L2b:
            long r19 = Z.B.f3192a
            androidx.compose.ui.graphics.GraphicsLayerElement r0 = new androidx.compose.ui.graphics.GraphicsLayerElement
            r2 = r0
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 1090519040(0x41000000, float:8.0)
            r21 = 0
            r17 = r19
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r19, r21)
            r1 = r22
            S.q r0 = r1.i(r0)
            return r0
    }
}
