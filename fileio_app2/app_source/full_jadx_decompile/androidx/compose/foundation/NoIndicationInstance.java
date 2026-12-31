package androidx.compose.foundation;
/* compiled from: Indication.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/NoIndicationInstance;", "Landroidx/compose/foundation/IndicationInstance;", "()V", "drawIndication", "", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class NoIndicationInstance implements androidx.compose.foundation.IndicationInstance {
    public static final androidx.compose.foundation.NoIndicationInstance INSTANCE = null;

    static {
            androidx.compose.foundation.NoIndicationInstance r0 = new androidx.compose.foundation.NoIndicationInstance
            r0.<init>()
            androidx.compose.foundation.NoIndicationInstance.INSTANCE = r0
            return
    }

    private NoIndicationInstance() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.IndicationInstance
    public void drawIndication(androidx.compose.ui.graphics.drawscope.ContentDrawScope r1) {
            r0 = this;
            r1.drawContent()
            return
    }
}
