package androidx.compose.foundation;
/* compiled from: Hoverable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"hoverable", "Landroidx/compose/ui/Modifier;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "enabled", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HoverableKt {
    public static final androidx.compose.ui.Modifier hoverable(androidx.compose.ui.Modifier r0, androidx.compose.foundation.interaction.MutableInteractionSource r1, boolean r2) {
            if (r2 == 0) goto La
            androidx.compose.foundation.HoverableElement r2 = new androidx.compose.foundation.HoverableElement
            r2.<init>(r1)
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Lf
        La:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r2 = r1
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
        Lf:
            androidx.compose.ui.Modifier r0 = r0.then(r2)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier hoverable$default(androidx.compose.ui.Modifier r0, androidx.compose.foundation.interaction.MutableInteractionSource r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 1
        L5:
            androidx.compose.ui.Modifier r0 = hoverable(r0, r1, r2)
            return r0
    }
}
