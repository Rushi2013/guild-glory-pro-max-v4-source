package androidx.compose.foundation.text.handwriting;
/* compiled from: StylusHandwriting.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0000\u0010\u0002¨\u0006\u0003"}, d2 = {"isStylusHandwritingSupported", "", "()Z", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StylusHandwriting_androidKt {
    private static final boolean isStylusHandwritingSupported = false;

    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt.isStylusHandwritingSupported = r0
            return
    }

    public static final boolean isStylusHandwritingSupported() {
            boolean r0 = androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt.isStylusHandwritingSupported
            return r0
    }
}
