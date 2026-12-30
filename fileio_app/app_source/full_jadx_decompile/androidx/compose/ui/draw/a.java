package androidx.compose.ui.draw;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {
    public static final S.q a(S.q r1, kotlin.jvm.functions.Function1 r2) {
            androidx.compose.ui.draw.DrawBehindElement r0 = new androidx.compose.ui.draw.DrawBehindElement
            r0.<init>(r2)
            S.q r1 = r1.i(r0)
            return r1
    }

    public static final S.q b(S.q r1, kotlin.jvm.functions.Function1 r2) {
            androidx.compose.ui.draw.DrawWithCacheElement r0 = new androidx.compose.ui.draw.DrawWithCacheElement
            r0.<init>(r2)
            S.q r1 = r1.i(r0)
            return r1
    }

    public static final S.q c(S.q r1, kotlin.jvm.functions.Function1 r2) {
            androidx.compose.ui.draw.DrawWithContentElement r0 = new androidx.compose.ui.draw.DrawWithContentElement
            r0.<init>(r2)
            S.q r1 = r1.i(r0)
            return r1
    }

    public static S.q d(S.q r8, f0.C0320A r9, Z.C0211l r10) {
            o0.H r4 = o0.C0557i.f5271a
            S.i r3 = S.b.f2837h
            androidx.compose.ui.draw.PainterElement r7 = new androidx.compose.ui.draw.PainterElement
            r2 = 1
            r5 = 1065353216(0x3f800000, float:1.0)
            r0 = r7
            r1 = r9
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            S.q r8 = r8.i(r7)
            return r8
    }
}
