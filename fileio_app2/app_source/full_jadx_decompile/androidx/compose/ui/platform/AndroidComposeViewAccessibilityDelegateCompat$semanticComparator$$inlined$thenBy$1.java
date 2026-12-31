package androidx.compose.ui.platform;
/* compiled from: Comparisons.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"<anonymous>", "", "T", "K", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1<T> implements java.util.Comparator {
    final /* synthetic */ java.util.Comparator $comparator;
    final /* synthetic */ java.util.Comparator $this_thenBy;

    public AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1(java.util.Comparator r1, java.util.Comparator r2) {
            r0 = this;
            r0.$this_thenBy = r1
            r0.$comparator = r2
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r2, T r3) {
            r1 = this;
            java.util.Comparator r0 = r1.$this_thenBy
            int r0 = r0.compare(r2, r3)
            if (r0 == 0) goto L9
            goto L1b
        L9:
            java.util.Comparator r0 = r1.$comparator
            androidx.compose.ui.semantics.SemanticsNode r2 = (androidx.compose.ui.semantics.SemanticsNode) r2
            androidx.compose.ui.node.LayoutNode r2 = r2.getLayoutNode$ui_release()
            androidx.compose.ui.semantics.SemanticsNode r3 = (androidx.compose.ui.semantics.SemanticsNode) r3
            androidx.compose.ui.node.LayoutNode r3 = r3.getLayoutNode$ui_release()
            int r0 = r0.compare(r2, r3)
        L1b:
            return r0
    }
}
