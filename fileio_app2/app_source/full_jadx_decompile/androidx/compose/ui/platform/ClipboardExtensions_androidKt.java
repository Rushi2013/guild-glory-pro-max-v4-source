package androidx.compose.ui.platform;
/* compiled from: ClipboardExtensions.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0007¨\u0006\u0003"}, d2 = {"firstUriOrNull", "Landroid/net/Uri;", "Landroidx/compose/ui/platform/ClipEntry;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ClipboardExtensions_androidKt {
    public static final android.net.Uri firstUriOrNull(androidx.compose.ui.platform.ClipEntry r3) {
            android.content.ClipData r0 = r3.getClipData()
            int r0 = r0.getItemCount()
            r1 = 0
        L9:
            if (r1 >= r0) goto L1d
            android.content.ClipData r2 = r3.getClipData()
            android.content.ClipData$Item r2 = r2.getItemAt(r1)
            android.net.Uri r2 = r2.getUri()
            if (r2 == 0) goto L1a
            return r2
        L1a:
            int r1 = r1 + 1
            goto L9
        L1d:
            r3 = 0
            return r3
    }
}
