package androidx.compose.ui.semantics;
/* compiled from: SemanticsProperties.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "", "label", "", "action", "Lkotlin/Function0;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getAction", "()Lkotlin/jvm/functions/Function0;", "getLabel", "()Ljava/lang/String;", "equals", "other", "hashCode", "", "toString", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CustomAccessibilityAction {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> action;
    private final java.lang.String label;

    static {
            return
    }

    public CustomAccessibilityAction(java.lang.String r1, kotlin.jvm.functions.Function0<java.lang.Boolean> r2) {
            r0 = this;
            r0.<init>()
            r0.label = r1
            r0.action = r2
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.semantics.CustomAccessibilityAction
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.String r1 = r4.label
            androidx.compose.ui.semantics.CustomAccessibilityAction r5 = (androidx.compose.ui.semantics.CustomAccessibilityAction) r5
            java.lang.String r3 = r5.label
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r4.action
            kotlin.jvm.functions.Function0<java.lang.Boolean> r5 = r5.action
            if (r1 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> getAction() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.action
            return r0
    }

    public final java.lang.String getLabel() {
            r1 = this;
            java.lang.String r0 = r1.label
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.label
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r2.action
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CustomAccessibilityAction(label="
            r0.<init>(r1)
            java.lang.String r1 = r2.label
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", action="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r2.action
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
