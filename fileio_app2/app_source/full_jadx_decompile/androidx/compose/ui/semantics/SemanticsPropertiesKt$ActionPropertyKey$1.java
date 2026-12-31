package androidx.compose.ui.semantics;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: SemanticsProperties.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Landroidx/compose/ui/semantics/AccessibilityAction;", "T", "Lkotlin/Function;", "", "parentValue", "childValue", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsPropertiesKt$ActionPropertyKey$1<T> extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.semantics.AccessibilityAction<T>, androidx.compose.ui.semantics.AccessibilityAction<T>, androidx.compose.ui.semantics.AccessibilityAction<T>> {
    public static final androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1 INSTANCE = null;

    static {
            androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1 r0 = new androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1
            r0.<init>()
            androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1.INSTANCE = r0
            return
    }

    public SemanticsPropertiesKt$ActionPropertyKey$1() {
            r1 = this;
            r0 = 2
            r1.<init>(r0)
            return
    }

    public final androidx.compose.ui.semantics.AccessibilityAction<T> invoke(androidx.compose.ui.semantics.AccessibilityAction<T> r3, androidx.compose.ui.semantics.AccessibilityAction<T> r4) {
            r2 = this;
            androidx.compose.ui.semantics.AccessibilityAction r0 = new androidx.compose.ui.semantics.AccessibilityAction
            if (r3 == 0) goto La
            java.lang.String r1 = r3.getLabel()
            if (r1 != 0) goto Le
        La:
            java.lang.String r1 = r4.getLabel()
        Le:
            if (r3 == 0) goto L16
            kotlin.Function r3 = r3.getAction()
            if (r3 != 0) goto L1a
        L16:
            kotlin.Function r3 = r4.getAction()
        L1a:
            r0.<init>(r1, r3)
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            androidx.compose.ui.semantics.AccessibilityAction r1 = (androidx.compose.ui.semantics.AccessibilityAction) r1
            androidx.compose.ui.semantics.AccessibilityAction r2 = (androidx.compose.ui.semantics.AccessibilityAction) r2
            androidx.compose.ui.semantics.AccessibilityAction r1 = r0.invoke(r1, r2)
            return r1
    }
}
