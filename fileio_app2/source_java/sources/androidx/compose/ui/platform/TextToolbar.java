package androidx.compose.ui.platform;
/* compiled from: TextToolbar.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&JX\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/TextToolbar;", "", "status", "Landroidx/compose/ui/platform/TextToolbarStatus;", "getStatus", "()Landroidx/compose/ui/platform/TextToolbarStatus;", "hide", "", "showMenu", "rect", "Landroidx/compose/ui/geometry/Rect;", "onCopyRequested", "Lkotlin/Function0;", "onPasteRequested", "onCutRequested", "onSelectAllRequested", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface TextToolbar {

    /* compiled from: TextToolbar.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void showMenu$default(androidx.compose.ui.platform.TextToolbar r0, androidx.compose.ui.geometry.Rect r1, kotlin.jvm.functions.Function0 r2, kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0 r4, kotlin.jvm.functions.Function0 r5, int r6, java.lang.Object r7) {
                androidx.compose.ui.platform.TextToolbar.showMenu$default(r0, r1, r2, r3, r4, r5, r6, r7)
                return
        }
    }

    static /* synthetic */ void showMenu$default(androidx.compose.ui.platform.TextToolbar r7, androidx.compose.ui.geometry.Rect r8, kotlin.jvm.functions.Function0 r9, kotlin.jvm.functions.Function0 r10, kotlin.jvm.functions.Function0 r11, kotlin.jvm.functions.Function0 r12, int r13, java.lang.Object r14) {
            if (r14 != 0) goto L25
            r14 = r13 & 2
            r0 = 0
            if (r14 == 0) goto L9
            r3 = r0
            goto La
        L9:
            r3 = r9
        La:
            r9 = r13 & 4
            if (r9 == 0) goto L10
            r4 = r0
            goto L11
        L10:
            r4 = r10
        L11:
            r9 = r13 & 8
            if (r9 == 0) goto L17
            r5 = r0
            goto L18
        L17:
            r5 = r11
        L18:
            r9 = r13 & 16
            if (r9 == 0) goto L1e
            r6 = r0
            goto L1f
        L1e:
            r6 = r12
        L1f:
            r1 = r7
            r2 = r8
            r1.showMenu(r2, r3, r4, r5, r6)
            return
        L25:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.String r8 = "Super calls with default arguments not supported in this target, function: showMenu"
            r7.<init>(r8)
            throw r7
    }

    androidx.compose.ui.platform.TextToolbarStatus getStatus();

    void hide();

    void showMenu(androidx.compose.ui.geometry.Rect r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5);
}
