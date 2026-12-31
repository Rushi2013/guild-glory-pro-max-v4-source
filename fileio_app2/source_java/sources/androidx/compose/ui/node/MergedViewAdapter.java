package androidx.compose.ui.node;
/* compiled from: ViewInterop.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J.\u0010\u0012\u001a\u0002H\u0013\"\b\b\u0000\u0010\u0013*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0015H\u0086\b¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/node/MergedViewAdapter;", "Landroidx/compose/ui/node/ViewAdapter;", "()V", "adapters", "", "getAdapters", "()Ljava/util/List;", "id", "", "getId", "()I", "didInsert", "", "view", "Landroid/view/View;", "parent", "Landroid/view/ViewGroup;", "didUpdate", "get", "T", "factory", "Lkotlin/Function0;", "(ILkotlin/jvm/functions/Function0;)Landroidx/compose/ui/node/ViewAdapter;", "willInsert", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MergedViewAdapter implements androidx.compose.ui.node.ViewAdapter {
    public static final int $stable = 8;
    private final java.util.List<androidx.compose.ui.node.ViewAdapter> adapters;
    private final int id;

    static {
            return
    }

    public MergedViewAdapter() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.adapters = r0
            return
    }

    @Override // androidx.compose.ui.node.ViewAdapter
    public void didInsert(android.view.View r5, android.view.ViewGroup r6) {
            r4 = this;
            java.util.List<androidx.compose.ui.node.ViewAdapter> r0 = r4.adapters
            int r1 = r0.size()
            r2 = 0
        L7:
            if (r2 >= r1) goto L15
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.node.ViewAdapter r3 = (androidx.compose.ui.node.ViewAdapter) r3
            r3.didInsert(r5, r6)
            int r2 = r2 + 1
            goto L7
        L15:
            return
    }

    @Override // androidx.compose.ui.node.ViewAdapter
    public void didUpdate(android.view.View r5, android.view.ViewGroup r6) {
            r4 = this;
            java.util.List<androidx.compose.ui.node.ViewAdapter> r0 = r4.adapters
            int r1 = r0.size()
            r2 = 0
        L7:
            if (r2 >= r1) goto L15
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.node.ViewAdapter r3 = (androidx.compose.ui.node.ViewAdapter) r3
            r3.didUpdate(r5, r6)
            int r2 = r2 + 1
            goto L7
        L15:
            return
    }

    public final <T extends androidx.compose.ui.node.ViewAdapter> T get(int r7, kotlin.jvm.functions.Function0<? extends T> r8) {
            r6 = this;
            java.util.List r0 = r6.getAdapters()
            int r1 = r0.size()
            r2 = 0
        L9:
            r3 = 0
            if (r2 >= r1) goto L1d
            java.lang.Object r4 = r0.get(r2)
            r5 = r4
            androidx.compose.ui.node.ViewAdapter r5 = (androidx.compose.ui.node.ViewAdapter) r5
            int r5 = r5.getId()
            if (r5 != r7) goto L1a
            goto L1e
        L1a:
            int r2 = r2 + 1
            goto L9
        L1d:
            r4 = r3
        L1e:
            boolean r7 = r4 instanceof androidx.compose.ui.node.ViewAdapter
            if (r7 == 0) goto L25
            r3 = r4
            androidx.compose.ui.node.ViewAdapter r3 = (androidx.compose.ui.node.ViewAdapter) r3
        L25:
            if (r3 == 0) goto L28
            return r3
        L28:
            java.lang.Object r7 = r8.invoke()
            androidx.compose.ui.node.ViewAdapter r7 = (androidx.compose.ui.node.ViewAdapter) r7
            java.util.List r8 = r6.getAdapters()
            r8.add(r7)
            return r7
    }

    public final java.util.List<androidx.compose.ui.node.ViewAdapter> getAdapters() {
            r1 = this;
            java.util.List<androidx.compose.ui.node.ViewAdapter> r0 = r1.adapters
            return r0
    }

    @Override // androidx.compose.ui.node.ViewAdapter
    public int getId() {
            r1 = this;
            int r0 = r1.id
            return r0
    }

    @Override // androidx.compose.ui.node.ViewAdapter
    public void willInsert(android.view.View r5, android.view.ViewGroup r6) {
            r4 = this;
            java.util.List<androidx.compose.ui.node.ViewAdapter> r0 = r4.adapters
            int r1 = r0.size()
            r2 = 0
        L7:
            if (r2 >= r1) goto L15
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.ui.node.ViewAdapter r3 = (androidx.compose.ui.node.ViewAdapter) r3
            r3.willInsert(r5, r6)
            int r2 = r2 + 1
            goto L7
        L15:
            return
    }
}
