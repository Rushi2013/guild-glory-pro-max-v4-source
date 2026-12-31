package androidx.compose.ui.platform;
/* compiled from: AndroidUriHandler.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidUriHandler;", "Landroidx/compose/ui/platform/UriHandler;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "openUri", "", "uri", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidUriHandler implements androidx.compose.ui.platform.UriHandler {
    public static final int $stable = 8;
    private final android.content.Context context;

    static {
            return
    }

    public AndroidUriHandler(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.context = r1
            return
    }

    @Override // androidx.compose.ui.platform.UriHandler
    public void openUri(java.lang.String r5) {
            r4 = this;
            android.content.Context r0 = r4.context     // Catch: android.content.ActivityNotFoundException -> L11
            android.content.Intent r1 = new android.content.Intent     // Catch: android.content.ActivityNotFoundException -> L11
            java.lang.String r2 = "android.intent.action.VIEW"
            android.net.Uri r3 = android.net.Uri.parse(r5)     // Catch: android.content.ActivityNotFoundException -> L11
            r1.<init>(r2, r3)     // Catch: android.content.ActivityNotFoundException -> L11
            r0.startActivity(r1)     // Catch: android.content.ActivityNotFoundException -> L11
            return
        L11:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Can't open "
            r2.<init>(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            r2 = 46
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            r1.<init>(r5, r0)
            throw r1
    }
}
