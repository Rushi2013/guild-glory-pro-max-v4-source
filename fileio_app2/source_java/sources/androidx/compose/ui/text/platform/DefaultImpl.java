package androidx.compose.ui.text.platform;
/* compiled from: EmojiCompatStatus.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/platform/DefaultImpl;", "Landroidx/compose/ui/text/platform/EmojiCompatStatusDelegate;", "()V", "fontLoaded", "Landroidx/compose/runtime/State;", "", "getFontLoaded", "()Landroidx/compose/runtime/State;", "loadState", "getFontLoadState", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultImpl implements androidx.compose.ui.text.platform.EmojiCompatStatusDelegate {
    private androidx.compose.runtime.State<java.lang.Boolean> loadState;

    public DefaultImpl() {
            r1 = this;
            r1.<init>()
            boolean r0 = androidx.emoji2.text.EmojiCompat.isConfigured()
            if (r0 == 0) goto Le
            androidx.compose.runtime.State r0 = r1.getFontLoadState()
            goto Lf
        Le:
            r0 = 0
        Lf:
            r1.loadState = r0
            return
    }

    public static final /* synthetic */ void access$setLoadState$p(androidx.compose.ui.text.platform.DefaultImpl r0, androidx.compose.runtime.State r1) {
            r0.loadState = r1
            return
    }

    private final androidx.compose.runtime.State<java.lang.Boolean> getFontLoadState() {
            r4 = this;
            androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.get()
            int r1 = r0.getLoadState()
            r2 = 1
            if (r1 != r2) goto L13
            androidx.compose.ui.text.platform.ImmutableBool r0 = new androidx.compose.ui.text.platform.ImmutableBool
            r0.<init>(r2)
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            goto L2b
        L13:
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2 = 2
            r3 = 0
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r3, r2, r3)
            androidx.compose.ui.text.platform.DefaultImpl$getFontLoadState$initCallback$1 r2 = new androidx.compose.ui.text.platform.DefaultImpl$getFontLoadState$initCallback$1
            r2.<init>(r1, r4)
            androidx.emoji2.text.EmojiCompat$InitCallback r2 = (androidx.emoji2.text.EmojiCompat.InitCallback) r2
            r0.registerInitCallback(r2)
            r0 = r1
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
        L2b:
            return r0
    }

    @Override // androidx.compose.ui.text.platform.EmojiCompatStatusDelegate
    public androidx.compose.runtime.State<java.lang.Boolean> getFontLoaded() {
            r1 = this;
            androidx.compose.runtime.State<java.lang.Boolean> r0 = r1.loadState
            if (r0 == 0) goto L8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L1e
        L8:
            boolean r0 = androidx.emoji2.text.EmojiCompat.isConfigured()
            if (r0 == 0) goto L18
            androidx.compose.runtime.State r0 = r1.getFontLoadState()
            r1.loadState = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L1e
        L18:
            androidx.compose.ui.text.platform.ImmutableBool r0 = androidx.compose.ui.text.platform.EmojiCompatStatus_androidKt.access$getFalsey$p()
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
        L1e:
            return r0
    }
}
