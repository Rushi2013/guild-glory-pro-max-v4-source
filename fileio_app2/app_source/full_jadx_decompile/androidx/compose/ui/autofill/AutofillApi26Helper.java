package androidx.compose.ui.autofill;
/* compiled from: AutofillUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J#\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0017H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/autofill/AutofillApi26Helper;", "", "()V", "getAutofillId", "Landroid/view/autofill/AutofillId;", "structure", "Landroid/view/ViewStructure;", "isDate", "", "value", "Landroid/view/autofill/AutofillValue;", "isList", "isText", "isToggle", "setAutofillHints", "", "hints", "", "", "(Landroid/view/ViewStructure;[Ljava/lang/String;)V", "setAutofillId", "parent", "virtualId", "", "setAutofillType", "type", "textValue", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AutofillApi26Helper {
    public static final int $stable = 0;
    public static final androidx.compose.ui.autofill.AutofillApi26Helper INSTANCE = null;

    static {
            androidx.compose.ui.autofill.AutofillApi26Helper r0 = new androidx.compose.ui.autofill.AutofillApi26Helper
            r0.<init>()
            androidx.compose.ui.autofill.AutofillApi26Helper.INSTANCE = r0
            return
    }

    private AutofillApi26Helper() {
            r0 = this;
            r0.<init>()
            return
    }

    public final android.view.autofill.AutofillId getAutofillId(android.view.ViewStructure r1) {
            r0 = this;
            android.view.autofill.AutofillId r1 = r1.getAutofillId()
            return r1
    }

    public final boolean isDate(android.view.autofill.AutofillValue r1) {
            r0 = this;
            boolean r1 = r1.isDate()
            return r1
    }

    public final boolean isList(android.view.autofill.AutofillValue r1) {
            r0 = this;
            boolean r1 = r1.isList()
            return r1
    }

    public final boolean isText(android.view.autofill.AutofillValue r1) {
            r0 = this;
            boolean r1 = r1.isText()
            return r1
    }

    public final boolean isToggle(android.view.autofill.AutofillValue r1) {
            r0 = this;
            boolean r1 = r1.isToggle()
            return r1
    }

    public final void setAutofillHints(android.view.ViewStructure r1, java.lang.String[] r2) {
            r0 = this;
            r1.setAutofillHints(r2)
            return
    }

    public final void setAutofillId(android.view.ViewStructure r1, android.view.autofill.AutofillId r2, int r3) {
            r0 = this;
            r1.setAutofillId(r2, r3)
            return
    }

    public final void setAutofillType(android.view.ViewStructure r1, int r2) {
            r0 = this;
            r1.setAutofillType(r2)
            return
    }

    public final java.lang.CharSequence textValue(android.view.autofill.AutofillValue r1) {
            r0 = this;
            java.lang.CharSequence r1 = r1.getTextValue()
            return r1
    }
}
