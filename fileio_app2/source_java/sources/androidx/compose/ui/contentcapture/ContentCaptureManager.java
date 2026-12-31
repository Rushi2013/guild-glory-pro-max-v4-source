package androidx.compose.ui.contentcapture;
/* compiled from: ContentCaptureManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/contentcapture/ContentCaptureManager;", "", "Companion", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ContentCaptureManager {
    public static final androidx.compose.ui.contentcapture.ContentCaptureManager.Companion Companion = null;

    /* compiled from: ContentCaptureManager.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R,\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048G@GX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/contentcapture/ContentCaptureManager$Companion;", "", "()V", "<set-?>", "", "isEnabled", "isEnabled$annotations", "()Z", "setEnabled", "(Z)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.contentcapture.ContentCaptureManager.Companion $$INSTANCE = null;
        private static boolean isEnabled;

        static {
                androidx.compose.ui.contentcapture.ContentCaptureManager$Companion r0 = new androidx.compose.ui.contentcapture.ContentCaptureManager$Companion
                r0.<init>()
                androidx.compose.ui.contentcapture.ContentCaptureManager.Companion.$$INSTANCE = r0
                r0 = 1
                androidx.compose.ui.contentcapture.ContentCaptureManager.Companion.isEnabled = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void isEnabled$annotations() {
                return
        }

        public final boolean isEnabled() {
                r1 = this;
                boolean r0 = androidx.compose.ui.contentcapture.ContentCaptureManager.Companion.isEnabled
                return r0
        }

        public final void setEnabled(boolean r1) {
                r0 = this;
                androidx.compose.ui.contentcapture.ContentCaptureManager.Companion.isEnabled = r1
                return
        }
    }

    static {
            androidx.compose.ui.contentcapture.ContentCaptureManager$Companion r0 = androidx.compose.ui.contentcapture.ContentCaptureManager.Companion.$$INSTANCE
            androidx.compose.ui.contentcapture.ContentCaptureManager.Companion = r0
            return
    }
}
