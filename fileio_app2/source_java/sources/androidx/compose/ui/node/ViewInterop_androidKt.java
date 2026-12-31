package androidx.compose.ui.node;
/* compiled from: ViewInterop.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a1\u0010\u0005\u001a\u0002H\u0006\"\b\b\u0000\u0010\u0006*\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00060\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\f\u0010\r\u001a\u00020\u000e*\u00020\bH\u0000\u001a\u000e\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"viewAdaptersKey", "", "tagKey", "key", "", "getOrAddAdapter", "T", "Landroidx/compose/ui/node/ViewAdapter;", "Landroid/view/View;", "id", "factory", "Lkotlin/Function0;", "(Landroid/view/View;ILkotlin/jvm/functions/Function0;)Landroidx/compose/ui/node/ViewAdapter;", "getViewAdapter", "Landroidx/compose/ui/node/MergedViewAdapter;", "getViewAdapterIfExists", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ViewInterop_androidKt {
    private static final int viewAdaptersKey = 0;

    static {
            java.lang.String r0 = "ViewAdapter"
            int r0 = tagKey(r0)
            androidx.compose.ui.node.ViewInterop_androidKt.viewAdaptersKey = r0
            return
    }

    public static final <T extends androidx.compose.ui.node.ViewAdapter> T getOrAddAdapter(android.view.View r6, int r7, kotlin.jvm.functions.Function0<? extends T> r8) {
            androidx.compose.ui.node.MergedViewAdapter r6 = getViewAdapter(r6)
            java.util.List r0 = r6.getAdapters()
            int r1 = r0.size()
            r2 = 0
        Ld:
            r3 = 0
            if (r2 >= r1) goto L21
            java.lang.Object r4 = r0.get(r2)
            r5 = r4
            androidx.compose.ui.node.ViewAdapter r5 = (androidx.compose.ui.node.ViewAdapter) r5
            int r5 = r5.getId()
            if (r5 != r7) goto L1e
            goto L22
        L1e:
            int r2 = r2 + 1
            goto Ld
        L21:
            r4 = r3
        L22:
            boolean r7 = r4 instanceof androidx.compose.ui.node.ViewAdapter
            if (r7 == 0) goto L29
            r3 = r4
            androidx.compose.ui.node.ViewAdapter r3 = (androidx.compose.ui.node.ViewAdapter) r3
        L29:
            if (r3 != 0) goto L39
            java.lang.Object r7 = r8.invoke()
            r3 = r7
            androidx.compose.ui.node.ViewAdapter r3 = (androidx.compose.ui.node.ViewAdapter) r3
            java.util.List r6 = r6.getAdapters()
            r6.add(r3)
        L39:
            return r3
    }

    public static final androidx.compose.ui.node.MergedViewAdapter getViewAdapter(android.view.View r3) {
            int r0 = androidx.compose.ui.node.ViewInterop_androidKt.viewAdaptersKey
            java.lang.Object r1 = r3.getTag(r0)
            boolean r2 = r1 instanceof androidx.compose.ui.node.MergedViewAdapter
            if (r2 == 0) goto Ld
            androidx.compose.ui.node.MergedViewAdapter r1 = (androidx.compose.ui.node.MergedViewAdapter) r1
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 != 0) goto L18
            androidx.compose.ui.node.MergedViewAdapter r1 = new androidx.compose.ui.node.MergedViewAdapter
            r1.<init>()
            r3.setTag(r0, r1)
        L18:
            return r1
    }

    public static final androidx.compose.ui.node.MergedViewAdapter getViewAdapterIfExists(android.view.View r1) {
            int r0 = androidx.compose.ui.node.ViewInterop_androidKt.viewAdaptersKey
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof androidx.compose.ui.node.MergedViewAdapter
            if (r0 == 0) goto Ld
            androidx.compose.ui.node.MergedViewAdapter r1 = (androidx.compose.ui.node.MergedViewAdapter) r1
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
    }

    public static final int tagKey(java.lang.String r1) {
            r0 = 50331648(0x3000000, float:3.761582E-37)
            int r1 = r1.hashCode()
            r1 = r1 | r0
            return r1
    }
}
