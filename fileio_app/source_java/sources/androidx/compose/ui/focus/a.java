package androidx.compose.ui.focus;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {
    public static final S.q a(X.p r1) {
            androidx.compose.ui.focus.FocusRequesterElement r0 = new androidx.compose.ui.focus.FocusRequesterElement
            r0.<init>(r1)
            return r0
    }

    public static final S.q b(S.q r1, kotlin.jvm.functions.Function1 r2) {
            androidx.compose.ui.focus.FocusChangedElement r0 = new androidx.compose.ui.focus.FocusChangedElement
            r0.<init>(r2)
            S.q r1 = r1.i(r0)
            return r1
    }
}
