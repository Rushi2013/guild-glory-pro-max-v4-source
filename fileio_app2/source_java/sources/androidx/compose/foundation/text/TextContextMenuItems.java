package androidx.compose.foundation.text;
/* compiled from: ContextMenu.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/text/TextContextMenuItems;", "", "stringId", "", "(Ljava/lang/String;II)V", "resolvedString", "", "(Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Cut", "Copy", "Paste", "SelectAll", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum TextContextMenuItems extends java.lang.Enum<androidx.compose.foundation.text.TextContextMenuItems> {
    private static final /* synthetic */ androidx.compose.foundation.text.TextContextMenuItems[] $VALUES = null;
    public static final androidx.compose.foundation.text.TextContextMenuItems Copy = null;
    public static final androidx.compose.foundation.text.TextContextMenuItems Cut = null;
    public static final androidx.compose.foundation.text.TextContextMenuItems Paste = null;
    public static final androidx.compose.foundation.text.TextContextMenuItems SelectAll = null;
    private final int stringId;

    private static final /* synthetic */ androidx.compose.foundation.text.TextContextMenuItems[] $values() {
            androidx.compose.foundation.text.TextContextMenuItems r0 = androidx.compose.foundation.text.TextContextMenuItems.Cut
            androidx.compose.foundation.text.TextContextMenuItems r1 = androidx.compose.foundation.text.TextContextMenuItems.Copy
            androidx.compose.foundation.text.TextContextMenuItems r2 = androidx.compose.foundation.text.TextContextMenuItems.Paste
            androidx.compose.foundation.text.TextContextMenuItems r3 = androidx.compose.foundation.text.TextContextMenuItems.SelectAll
            androidx.compose.foundation.text.TextContextMenuItems[] r0 = new androidx.compose.foundation.text.TextContextMenuItems[]{r0, r1, r2, r3}
            return r0
    }

    static {
            androidx.compose.foundation.text.TextContextMenuItems r0 = new androidx.compose.foundation.text.TextContextMenuItems
            r1 = 0
            r2 = 17039363(0x1040003, float:2.424458E-38)
            java.lang.String r3 = "Cut"
            r0.<init>(r3, r1, r2)
            androidx.compose.foundation.text.TextContextMenuItems.Cut = r0
            androidx.compose.foundation.text.TextContextMenuItems r0 = new androidx.compose.foundation.text.TextContextMenuItems
            r1 = 1
            r2 = 17039361(0x1040001, float:2.4244574E-38)
            java.lang.String r3 = "Copy"
            r0.<init>(r3, r1, r2)
            androidx.compose.foundation.text.TextContextMenuItems.Copy = r0
            androidx.compose.foundation.text.TextContextMenuItems r0 = new androidx.compose.foundation.text.TextContextMenuItems
            r1 = 2
            r2 = 17039371(0x104000b, float:2.4244602E-38)
            java.lang.String r3 = "Paste"
            r0.<init>(r3, r1, r2)
            androidx.compose.foundation.text.TextContextMenuItems.Paste = r0
            androidx.compose.foundation.text.TextContextMenuItems r0 = new androidx.compose.foundation.text.TextContextMenuItems
            r1 = 3
            r2 = 17039373(0x104000d, float:2.4244607E-38)
            java.lang.String r3 = "SelectAll"
            r0.<init>(r3, r1, r2)
            androidx.compose.foundation.text.TextContextMenuItems.SelectAll = r0
            androidx.compose.foundation.text.TextContextMenuItems[] r0 = $values()
            androidx.compose.foundation.text.TextContextMenuItems.$VALUES = r0
            return
    }

    TextContextMenuItems(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.stringId = r3
            return
    }

    public static androidx.compose.foundation.text.TextContextMenuItems valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.TextContextMenuItems> r0 = androidx.compose.foundation.text.TextContextMenuItems.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.TextContextMenuItems r1 = (androidx.compose.foundation.text.TextContextMenuItems) r1
            return r1
    }

    public static androidx.compose.foundation.text.TextContextMenuItems[] values() {
            androidx.compose.foundation.text.TextContextMenuItems[] r0 = androidx.compose.foundation.text.TextContextMenuItems.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.TextContextMenuItems[] r0 = (androidx.compose.foundation.text.TextContextMenuItems[]) r0
            return r0
    }

    public final java.lang.String resolvedString(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(resolvedString)89@3128L24:ContextMenu.android.kt#423gt5"
            r1 = -309609081(0xffffffffed8bbd87, float:-5.4059426E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (ContextMenu.android.kt:89)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            int r5 = r3.stringId
            r0 = 0
            java.lang.String r5 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L24
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L24:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }
}
