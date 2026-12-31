package androidx.compose.ui.platform;
/* compiled from: SemanticsUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/SemanticsNodeCopy;", "", "semanticsNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "currentSemanticsNodes", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/collection/IntObjectMap;)V", "children", "Landroidx/collection/MutableIntSet;", "getChildren", "()Landroidx/collection/MutableIntSet;", "unmergedConfig", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "getUnmergedConfig", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsNodeCopy {
    public static final int $stable = 8;
    private final androidx.collection.MutableIntSet children;
    private final androidx.compose.ui.semantics.SemanticsConfiguration unmergedConfig;

    static {
            return
    }

    public SemanticsNodeCopy(androidx.compose.ui.semantics.SemanticsNode r5, androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> r6) {
            r4 = this;
            r4.<init>()
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r5.getUnmergedConfig$ui_release()
            r4.unmergedConfig = r0
            androidx.collection.MutableIntSet r0 = androidx.collection.IntSetKt.mutableIntSetOf()
            r4.children = r0
            java.util.List r5 = r5.getReplacedChildren$ui_release()
            int r0 = r5.size()
            r1 = 0
        L18:
            if (r1 >= r0) goto L36
            java.lang.Object r2 = r5.get(r1)
            androidx.compose.ui.semantics.SemanticsNode r2 = (androidx.compose.ui.semantics.SemanticsNode) r2
            int r3 = r2.getId()
            boolean r3 = r6.contains(r3)
            if (r3 == 0) goto L33
            androidx.collection.MutableIntSet r3 = r4.children
            int r2 = r2.getId()
            r3.add(r2)
        L33:
            int r1 = r1 + 1
            goto L18
        L36:
            return
    }

    public final androidx.collection.MutableIntSet getChildren() {
            r1 = this;
            androidx.collection.MutableIntSet r0 = r1.children
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsConfiguration getUnmergedConfig() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r1.unmergedConfig
            return r0
    }
}
