package u0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class b {
    public static android.view.autofill.AutofillId a(android.view.contentcapture.ContentCaptureSession r0, android.view.autofill.AutofillId r1, long r2) {
            android.view.autofill.AutofillId r0 = r0.newAutofillId(r1, r2)
            return r0
    }

    public static android.view.ViewStructure b(android.view.contentcapture.ContentCaptureSession r0, android.view.View r1) {
            android.view.ViewStructure r0 = r0.newViewStructure(r1)
            return r0
    }

    public static android.view.ViewStructure c(android.view.contentcapture.ContentCaptureSession r0, android.view.autofill.AutofillId r1, long r2) {
            android.view.ViewStructure r0 = r0.newVirtualViewStructure(r1, r2)
            return r0
    }

    public static void d(android.view.contentcapture.ContentCaptureSession r0, android.view.ViewStructure r1) {
            r0.notifyViewAppeared(r1)
            return
    }

    public static void e(android.view.contentcapture.ContentCaptureSession r0, android.view.autofill.AutofillId r1, java.lang.CharSequence r2) {
            r0.notifyViewTextChanged(r1, r2)
            return
    }

    public static void f(android.view.contentcapture.ContentCaptureSession r0, android.view.autofill.AutofillId r1, long[] r2) {
            r0.notifyViewsDisappeared(r1, r2)
            return
    }
}
