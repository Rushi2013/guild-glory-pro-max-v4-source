package androidx.compose.foundation.relocation;
/* compiled from: BringIntoViewRequester.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0007\u001a\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¨\u0006\u0004"}, d2 = {"BringIntoViewRequester", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "bringIntoViewRequester", "Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/foundation/relocation/BringIntoViewRequesterKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final /* synthetic */ class BringIntoViewRequesterKt__BringIntoViewRequesterKt {
    public static final androidx.compose.foundation.relocation.BringIntoViewRequester BringIntoViewRequester() {
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl r0 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl
            r0.<init>()
            androidx.compose.foundation.relocation.BringIntoViewRequester r0 = (androidx.compose.foundation.relocation.BringIntoViewRequester) r0
            return r0
    }

    public static final androidx.compose.ui.Modifier bringIntoViewRequester(androidx.compose.ui.Modifier r1, androidx.compose.foundation.relocation.BringIntoViewRequester r2) {
            androidx.compose.foundation.relocation.BringIntoViewRequesterElement r0 = new androidx.compose.foundation.relocation.BringIntoViewRequesterElement
            r0.<init>(r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }
}
