package androidx.compose.ui.autofill;
/* compiled from: AutofillTree.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001d\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006H\u0086\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/autofill/AutofillTree;", "", "()V", "children", "", "", "Landroidx/compose/ui/autofill/AutofillNode;", "getChildren", "()Ljava/util/Map;", "performAutofill", "", "id", "value", "", "(ILjava/lang/String;)Lkotlin/Unit;", "plusAssign", "autofillNode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AutofillTree {
    public static final int $stable = 8;
    private final java.util.Map<java.lang.Integer, androidx.compose.ui.autofill.AutofillNode> children;

    static {
            return
    }

    public AutofillTree() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r1.children = r0
            return
    }

    public final java.util.Map<java.lang.Integer, androidx.compose.ui.autofill.AutofillNode> getChildren() {
            r1 = this;
            java.util.Map<java.lang.Integer, androidx.compose.ui.autofill.AutofillNode> r0 = r1.children
            return r0
    }

    public final kotlin.Unit performAutofill(int r2, java.lang.String r3) {
            r1 = this;
            java.util.Map<java.lang.Integer, androidx.compose.ui.autofill.AutofillNode> r0 = r1.children
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.ui.autofill.AutofillNode r2 = (androidx.compose.ui.autofill.AutofillNode) r2
            if (r2 == 0) goto L1a
            kotlin.jvm.functions.Function1 r2 = r2.getOnFill()
            if (r2 == 0) goto L1a
            r2.invoke(r3)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            goto L1b
        L1a:
            r2 = 0
        L1b:
            return r2
    }

    public final void plusAssign(androidx.compose.ui.autofill.AutofillNode r3) {
            r2 = this;
            java.util.Map<java.lang.Integer, androidx.compose.ui.autofill.AutofillNode> r0 = r2.children
            int r1 = r3.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r1, r3)
            return
    }
}
