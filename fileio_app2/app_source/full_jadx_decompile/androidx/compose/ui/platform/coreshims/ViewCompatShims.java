package androidx.compose.ui.platform.coreshims;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class ViewCompatShims {
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_AUTO = 0;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_NO = 2;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_NO_EXCLUDE_DESCENDANTS = 8;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_YES = 1;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_YES_EXCLUDE_DESCENDANTS = 4;

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api26Impl {
        private Api26Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        public static android.view.autofill.AutofillId getAutofillId(android.view.View r0) {
                android.view.autofill.AutofillId r0 = r0.getAutofillId()
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static class Api29Impl {
        private Api29Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.view.contentcapture.ContentCaptureSession getContentCaptureSession(android.view.View r0) {
                android.view.contentcapture.ContentCaptureSession r0 = r0.getContentCaptureSession()
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static class Api30Impl {
        private Api30Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static void setImportantForContentCapture(android.view.View r0, int r1) {
                r0.setImportantForContentCapture(r1)
                return
        }
    }

    private ViewCompatShims() {
            r0 = this;
            r0.<init>()
            return
    }

    public static androidx.compose.ui.platform.coreshims.AutofillIdCompat getAutofillId(android.view.View r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto Lf
            android.view.autofill.AutofillId r2 = androidx.compose.ui.platform.coreshims.ViewCompatShims.Api26Impl.getAutofillId(r2)
            androidx.compose.ui.platform.coreshims.AutofillIdCompat r2 = androidx.compose.ui.platform.coreshims.AutofillIdCompat.toAutofillIdCompat(r2)
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public static androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat getContentCaptureSession(android.view.View r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 < r1) goto L13
            android.view.contentcapture.ContentCaptureSession r0 = androidx.compose.ui.platform.coreshims.ViewCompatShims.Api29Impl.getContentCaptureSession(r3)
            if (r0 != 0) goto Le
            return r2
        Le:
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r3 = androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat.toContentCaptureSessionCompat(r0, r3)
            return r3
        L13:
            return r2
    }

    public static void setImportantForContentCapture(android.view.View r2, int r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L9
            androidx.compose.ui.platform.coreshims.ViewCompatShims.Api30Impl.setImportantForContentCapture(r2, r3)
        L9:
            return
    }
}
