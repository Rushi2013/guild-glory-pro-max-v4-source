package androidx.compose.ui.platform;
/* compiled from: AndroidClipboardManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/ClipEntry;", "", "clipData", "Landroid/content/ClipData;", "(Landroid/content/ClipData;)V", "getClipData", "()Landroid/content/ClipData;", "clipMetadata", "Landroidx/compose/ui/platform/ClipMetadata;", "getClipMetadata", "()Landroidx/compose/ui/platform/ClipMetadata;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ClipEntry {
    public static final int $stable = 8;
    private final android.content.ClipData clipData;

    static {
            return
    }

    public ClipEntry(android.content.ClipData r1) {
            r0 = this;
            r0.<init>()
            r0.clipData = r1
            return
    }

    public final android.content.ClipData getClipData() {
            r1 = this;
            android.content.ClipData r0 = r1.clipData
            return r0
    }

    public final androidx.compose.ui.platform.ClipMetadata getClipMetadata() {
            r1 = this;
            android.content.ClipData r0 = r1.clipData
            android.content.ClipDescription r0 = r0.getDescription()
            androidx.compose.ui.platform.ClipMetadata r0 = androidx.compose.ui.platform.AndroidClipboardManager_androidKt.toClipMetadata(r0)
            return r0
    }
}
