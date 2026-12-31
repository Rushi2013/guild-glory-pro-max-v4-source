package androidx.compose.ui.autofill;
/* compiled from: AutofillUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007J@\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0007J6\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0007¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/autofill/AutofillApi23Helper;", "", "()V", "addChildCount", "", "structure", "Landroid/view/ViewStructure;", "num", "newChild", "index", "setDimens", "", "left", "top", "scrollX", "scrollY", "width", "height", "setId", "id", "packageName", "", "typeName", "entryName", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AutofillApi23Helper {
    public static final int $stable = 0;
    public static final androidx.compose.ui.autofill.AutofillApi23Helper INSTANCE = null;

    static {
            androidx.compose.ui.autofill.AutofillApi23Helper r0 = new androidx.compose.ui.autofill.AutofillApi23Helper
            r0.<init>()
            androidx.compose.ui.autofill.AutofillApi23Helper.INSTANCE = r0
            return
    }

    private AutofillApi23Helper() {
            r0 = this;
            r0.<init>()
            return
    }

    public final int addChildCount(android.view.ViewStructure r1, int r2) {
            r0 = this;
            int r1 = r1.addChildCount(r2)
            return r1
    }

    public final android.view.ViewStructure newChild(android.view.ViewStructure r1, int r2) {
            r0 = this;
            android.view.ViewStructure r1 = r1.newChild(r2)
            return r1
    }

    public final void setDimens(android.view.ViewStructure r1, int r2, int r3, int r4, int r5, int r6, int r7) {
            r0 = this;
            r1.setDimens(r2, r3, r4, r5, r6, r7)
            return
    }

    public final void setId(android.view.ViewStructure r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r0 = this;
            r1.setId(r2, r3, r4, r5)
            return
    }
}
