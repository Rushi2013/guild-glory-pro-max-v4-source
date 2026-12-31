package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\bg\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\u0005\"\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0005\"\u0004\b\f\u0010\tR\u0018\u0010\r\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0005\"\u0004\b\u000f\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/BottomAppBarState;", "", "collapsedFraction", "", "getCollapsedFraction", "()F", "contentOffset", "getContentOffset", "setContentOffset", "(F)V", "heightOffset", "getHeightOffset", "setHeightOffset", "heightOffsetLimit", "getHeightOffsetLimit", "setHeightOffsetLimit", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface BottomAppBarState {
    public static final androidx.compose.material3.BottomAppBarState.Companion Companion = null;

    /* compiled from: AppBar.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/BottomAppBarState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/BottomAppBarState;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.material3.BottomAppBarState.Companion $$INSTANCE = null;
        private static final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.BottomAppBarState, ?> Saver = null;

        static {
                androidx.compose.material3.BottomAppBarState$Companion r0 = new androidx.compose.material3.BottomAppBarState$Companion
                r0.<init>()
                androidx.compose.material3.BottomAppBarState.Companion.$$INSTANCE = r0
                androidx.compose.material3.BottomAppBarState$Companion$Saver$1 r0 = androidx.compose.material3.BottomAppBarState$Companion$Saver$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.material3.BottomAppBarState$Companion$Saver$2 r1 = androidx.compose.material3.BottomAppBarState$Companion$Saver$2.INSTANCE
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
                androidx.compose.material3.BottomAppBarState.Companion.Saver = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.BottomAppBarState, ?> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver<androidx.compose.material3.BottomAppBarState, ?> r0 = androidx.compose.material3.BottomAppBarState.Companion.Saver
                return r0
        }
    }

    static {
            androidx.compose.material3.BottomAppBarState$Companion r0 = androidx.compose.material3.BottomAppBarState.Companion.$$INSTANCE
            androidx.compose.material3.BottomAppBarState.Companion = r0
            return
    }

    float getCollapsedFraction();

    float getContentOffset();

    float getHeightOffset();

    float getHeightOffsetLimit();

    void setContentOffset(float r1);

    void setHeightOffset(float r1);

    void setHeightOffsetLimit(float r1);
}
