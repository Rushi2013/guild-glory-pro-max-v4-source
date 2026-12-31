package androidx.compose.ui.autofill;
/* compiled from: AndroidAutofill.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/autofill/AndroidAutofill;", "Landroidx/compose/ui/autofill/Autofill;", "view", "Landroid/view/View;", "autofillTree", "Landroidx/compose/ui/autofill/AutofillTree;", "(Landroid/view/View;Landroidx/compose/ui/autofill/AutofillTree;)V", "autofillManager", "Landroid/view/autofill/AutofillManager;", "getAutofillManager", "()Landroid/view/autofill/AutofillManager;", "getAutofillTree", "()Landroidx/compose/ui/autofill/AutofillTree;", "getView", "()Landroid/view/View;", "cancelAutofillForNode", "", "autofillNode", "Landroidx/compose/ui/autofill/AutofillNode;", "requestAutofillForNode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidAutofill implements androidx.compose.ui.autofill.Autofill {
    public static final int $stable = 8;
    private final android.view.autofill.AutofillManager autofillManager;
    private final androidx.compose.ui.autofill.AutofillTree autofillTree;
    private final android.view.View view;

    static {
            return
    }

    public AndroidAutofill(android.view.View r2, androidx.compose.ui.autofill.AutofillTree r3) {
            r1 = this;
            r1.<init>()
            r1.view = r2
            r1.autofillTree = r3
            android.content.Context r3 = r2.getContext()
            java.lang.Class<android.view.autofill.AutofillManager> r0 = android.view.autofill.AutofillManager.class
            java.lang.Object r3 = r3.getSystemService(r0)
            android.view.autofill.AutofillManager r3 = (android.view.autofill.AutofillManager) r3
            if (r3 == 0) goto L1c
            r1.autofillManager = r3
            r3 = 1
            r2.setImportantForAutofill(r3)
            return
        L1c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Autofill service could not be located."
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // androidx.compose.ui.autofill.Autofill
    public void cancelAutofillForNode(androidx.compose.ui.autofill.AutofillNode r3) {
            r2 = this;
            android.view.autofill.AutofillManager r0 = r2.autofillManager
            android.view.View r1 = r2.view
            int r3 = r3.getId()
            r0.notifyViewExited(r1, r3)
            return
    }

    public final android.view.autofill.AutofillManager getAutofillManager() {
            r1 = this;
            android.view.autofill.AutofillManager r0 = r1.autofillManager
            return r0
    }

    public final androidx.compose.ui.autofill.AutofillTree getAutofillTree() {
            r1 = this;
            androidx.compose.ui.autofill.AutofillTree r0 = r1.autofillTree
            return r0
    }

    public final android.view.View getView() {
            r1 = this;
            android.view.View r0 = r1.view
            return r0
    }

    @Override // androidx.compose.ui.autofill.Autofill
    public void requestAutofillForNode(androidx.compose.ui.autofill.AutofillNode r8) {
            r7 = this;
            androidx.compose.ui.geometry.Rect r0 = r8.getBoundingBox()
            if (r0 == 0) goto L37
            android.view.autofill.AutofillManager r1 = r7.autofillManager
            android.view.View r2 = r7.view
            int r8 = r8.getId()
            android.graphics.Rect r3 = new android.graphics.Rect
            float r4 = r0.getLeft()
            int r4 = java.lang.Math.round(r4)
            float r5 = r0.getTop()
            int r5 = java.lang.Math.round(r5)
            float r6 = r0.getRight()
            int r6 = java.lang.Math.round(r6)
            float r0 = r0.getBottom()
            int r0 = java.lang.Math.round(r0)
            r3.<init>(r4, r5, r6, r0)
            r1.notifyViewEntered(r2, r8, r3)
            return
        L37:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "requestAutofill called before onChildPositioned()"
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
    }
}
