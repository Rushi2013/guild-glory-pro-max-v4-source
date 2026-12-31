package androidx.compose.ui.platform.actionmodecallback;
/* compiled from: TextActionModeCallback.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001Bi\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0000¢\u0006\u0002\b J(\u0010!\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0002J\u001a\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u001e\u001a\u0004\u0018\u00010'J\u001a\u0010(\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010)\u001a\u00020\u0004J\u001a\u0010*\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0015\u0010+\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b,R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0010R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0010R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006-"}, d2 = {"Landroidx/compose/ui/platform/actionmodecallback/TextActionModeCallback;", "", "onActionModeDestroy", "Lkotlin/Function0;", "", "rect", "Landroidx/compose/ui/geometry/Rect;", "onCopyRequested", "onPasteRequested", "onCutRequested", "onSelectAllRequested", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnActionModeDestroy", "()Lkotlin/jvm/functions/Function0;", "getOnCopyRequested", "setOnCopyRequested", "(Lkotlin/jvm/functions/Function0;)V", "getOnCutRequested", "setOnCutRequested", "getOnPasteRequested", "setOnPasteRequested", "getOnSelectAllRequested", "setOnSelectAllRequested", "getRect", "()Landroidx/compose/ui/geometry/Rect;", "setRect", "(Landroidx/compose/ui/geometry/Rect;)V", "addMenuItem", "menu", "Landroid/view/Menu;", "item", "Landroidx/compose/ui/platform/actionmodecallback/MenuItemOption;", "addMenuItem$ui_release", "addOrRemoveMenuItem", "callback", "onActionItemClicked", "", "mode", "Landroid/view/ActionMode;", "Landroid/view/MenuItem;", "onCreateActionMode", "onDestroyActionMode", "onPrepareActionMode", "updateMenuItems", "updateMenuItems$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextActionModeCallback {
    public static final int $stable = 8;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onActionModeDestroy;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onCopyRequested;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onCutRequested;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onPasteRequested;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onSelectAllRequested;
    private androidx.compose.ui.geometry.Rect rect;

    static {
            return
    }

    public TextActionModeCallback() {
            r9 = this;
            r7 = 63
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public TextActionModeCallback(kotlin.jvm.functions.Function0<kotlin.Unit> r1, androidx.compose.ui.geometry.Rect r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.onActionModeDestroy = r1
            r0.rect = r2
            r0.onCopyRequested = r3
            r0.onPasteRequested = r4
            r0.onCutRequested = r5
            r0.onSelectAllRequested = r6
            return
    }

    public /* synthetic */ TextActionModeCallback(kotlin.jvm.functions.Function0 r6, androidx.compose.ui.geometry.Rect r7, kotlin.jvm.functions.Function0 r8, kotlin.jvm.functions.Function0 r9, kotlin.jvm.functions.Function0 r10, kotlin.jvm.functions.Function0 r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L7
            r13 = r0
            goto L8
        L7:
            r13 = r6
        L8:
            r6 = r12 & 2
            if (r6 == 0) goto L12
            androidx.compose.ui.geometry.Rect$Companion r6 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r7 = r6.getZero()
        L12:
            r1 = r7
            r6 = r12 & 4
            if (r6 == 0) goto L19
            r2 = r0
            goto L1a
        L19:
            r2 = r8
        L1a:
            r6 = r12 & 8
            if (r6 == 0) goto L20
            r3 = r0
            goto L21
        L20:
            r3 = r9
        L21:
            r6 = r12 & 16
            if (r6 == 0) goto L27
            r4 = r0
            goto L28
        L27:
            r4 = r10
        L28:
            r6 = r12 & 32
            if (r6 == 0) goto L2e
            r12 = r0
            goto L2f
        L2e:
            r12 = r11
        L2f:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
    }

    private final void addOrRemoveMenuItem(android.view.Menu r2, androidx.compose.ui.platform.actionmodecallback.MenuItemOption r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
            r1 = this;
            if (r4 == 0) goto L10
            int r0 = r3.getId()
            android.view.MenuItem r0 = r2.findItem(r0)
            if (r0 != 0) goto L10
            r1.addMenuItem$ui_release(r2, r3)
            goto L23
        L10:
            if (r4 != 0) goto L23
            int r4 = r3.getId()
            android.view.MenuItem r4 = r2.findItem(r4)
            if (r4 == 0) goto L23
            int r3 = r3.getId()
            r2.removeItem(r3)
        L23:
            return
    }

    public final void addMenuItem$ui_release(android.view.Menu r4, androidx.compose.ui.platform.actionmodecallback.MenuItemOption r5) {
            r3 = this;
            int r0 = r5.getId()
            int r1 = r5.getOrder()
            int r5 = r5.getTitleResource()
            r2 = 0
            android.view.MenuItem r4 = r4.add(r2, r0, r1, r5)
            r5 = 1
            r4.setShowAsAction(r5)
            return
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnActionModeDestroy() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onActionModeDestroy
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnCopyRequested() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onCopyRequested
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnCutRequested() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onCutRequested
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnPasteRequested() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onPasteRequested
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnSelectAllRequested() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onSelectAllRequested
            return r0
    }

    public final androidx.compose.ui.geometry.Rect getRect() {
            r1 = this;
            androidx.compose.ui.geometry.Rect r0 = r1.rect
            return r0
    }

    public final boolean onActionItemClicked(android.view.ActionMode r2, android.view.MenuItem r3) {
            r1 = this;
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r3 = r3.getItemId()
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Copy
            int r0 = r0.getId()
            if (r3 != r0) goto L17
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r1.onCopyRequested
            if (r3 == 0) goto L46
            r3.invoke()
            goto L46
        L17:
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Paste
            int r0 = r0.getId()
            if (r3 != r0) goto L27
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r1.onPasteRequested
            if (r3 == 0) goto L46
            r3.invoke()
            goto L46
        L27:
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Cut
            int r0 = r0.getId()
            if (r3 != r0) goto L37
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r1.onCutRequested
            if (r3 == 0) goto L46
            r3.invoke()
            goto L46
        L37:
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.SelectAll
            int r0 = r0.getId()
            if (r3 != r0) goto L4d
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r1.onSelectAllRequested
            if (r3 == 0) goto L46
            r3.invoke()
        L46:
            if (r2 == 0) goto L4b
            r2.finish()
        L4b:
            r2 = 1
            return r2
        L4d:
            r2 = 0
            return r2
    }

    public final boolean onCreateActionMode(android.view.ActionMode r1, android.view.Menu r2) {
            r0 = this;
            if (r2 == 0) goto L36
            if (r1 == 0) goto L2a
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r0.onCopyRequested
            if (r1 == 0) goto Ld
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Copy
            r0.addMenuItem$ui_release(r2, r1)
        Ld:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r0.onPasteRequested
            if (r1 == 0) goto L16
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Paste
            r0.addMenuItem$ui_release(r2, r1)
        L16:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r0.onCutRequested
            if (r1 == 0) goto L1f
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Cut
            r0.addMenuItem$ui_release(r2, r1)
        L1f:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r0.onSelectAllRequested
            if (r1 == 0) goto L28
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.SelectAll
            r0.addMenuItem$ui_release(r2, r1)
        L28:
            r1 = 1
            return r1
        L2a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "onCreateActionMode requires a non-null mode"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L36:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "onCreateActionMode requires a non-null menu"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public final void onDestroyActionMode() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onActionModeDestroy
            if (r0 == 0) goto L7
            r0.invoke()
        L7:
            return
    }

    public final boolean onPrepareActionMode(android.view.ActionMode r1, android.view.Menu r2) {
            r0 = this;
            if (r1 == 0) goto La
            if (r2 != 0) goto L5
            goto La
        L5:
            r0.updateMenuItems$ui_release(r2)
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public final void setOnCopyRequested(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.onCopyRequested = r1
            return
    }

    public final void setOnCutRequested(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.onCutRequested = r1
            return
    }

    public final void setOnPasteRequested(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.onPasteRequested = r1
            return
    }

    public final void setOnSelectAllRequested(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.onSelectAllRequested = r1
            return
    }

    public final void setRect(androidx.compose.ui.geometry.Rect r1) {
            r0 = this;
            r0.rect = r1
            return
    }

    public final void updateMenuItems$ui_release(android.view.Menu r3) {
            r2 = this;
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Copy
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.onCopyRequested
            r2.addOrRemoveMenuItem(r3, r0, r1)
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Paste
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.onPasteRequested
            r2.addOrRemoveMenuItem(r3, r0, r1)
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Cut
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.onCutRequested
            r2.addOrRemoveMenuItem(r3, r0, r1)
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.SelectAll
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.onSelectAllRequested
            r2.addOrRemoveMenuItem(r3, r0, r1)
            return
    }
}
