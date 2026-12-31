package androidx.compose.ui.platform.coreshims;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class AutofillIdCompat {
    private final java.lang.Object mWrappedObj;

    private AutofillIdCompat(android.view.autofill.AutofillId r1) {
            r0 = this;
            r0.<init>()
            r0.mWrappedObj = r1
            return
    }

    public static androidx.compose.ui.platform.coreshims.AutofillIdCompat toAutofillIdCompat(android.view.autofill.AutofillId r1) {
            androidx.compose.ui.platform.coreshims.AutofillIdCompat r0 = new androidx.compose.ui.platform.coreshims.AutofillIdCompat
            r0.<init>(r1)
            return r0
    }

    public android.view.autofill.AutofillId toAutofillId() {
            r1 = this;
            java.lang.Object r0 = r1.mWrappedObj
            android.view.autofill.AutofillId r0 = (android.view.autofill.AutofillId) r0
            return r0
    }
}
