package androidx.compose.ui.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {
    public static final S.q a(kotlin.jvm.functions.Function3 r1) {
            androidx.compose.ui.layout.LayoutElement r0 = new androidx.compose.ui.layout.LayoutElement
            r0.<init>(r1)
            return r0
    }

    public static final S.q b(S.q r1, kotlin.jvm.functions.Function1 r2) {
            androidx.compose.ui.layout.OnGloballyPositionedElement r0 = new androidx.compose.ui.layout.OnGloballyPositionedElement
            r0.<init>(r2)
            S.q r1 = r1.i(r0)
            return r1
    }

    public static final S.q c(S.q r1, kotlin.jvm.functions.Function1 r2) {
            androidx.compose.ui.layout.OnSizeChangedModifier r0 = new androidx.compose.ui.layout.OnSizeChangedModifier
            r0.<init>(r2)
            S.q r1 = r1.i(r0)
            return r1
    }
}
