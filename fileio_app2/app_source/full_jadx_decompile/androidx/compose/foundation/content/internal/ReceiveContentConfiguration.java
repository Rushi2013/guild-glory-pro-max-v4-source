package androidx.compose.foundation.content.internal;
/* compiled from: ReceiveContentConfiguration.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "", "()V", "receiveContentListener", "Landroidx/compose/foundation/content/ReceiveContentListener;", "getReceiveContentListener", "()Landroidx/compose/foundation/content/ReceiveContentListener;", "onCommitContent", "", "transferableContent", "Landroidx/compose/foundation/content/TransferableContent;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class ReceiveContentConfiguration {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.content.internal.ReceiveContentConfiguration.Companion Companion = null;

    /* compiled from: ReceiveContentConfiguration.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086\u0002¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration$Companion;", "", "()V", "invoke", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "receiveContentListener", "Landroidx/compose/foundation/content/ReceiveContentListener;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.foundation.content.internal.ReceiveContentConfiguration invoke(androidx.compose.foundation.content.ReceiveContentListener r2) {
                r1 = this;
                androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl r0 = new androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl
                r0.<init>(r2)
                androidx.compose.foundation.content.internal.ReceiveContentConfiguration r0 = (androidx.compose.foundation.content.internal.ReceiveContentConfiguration) r0
                return r0
        }
    }

    static {
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration$Companion r0 = new androidx.compose.foundation.content.internal.ReceiveContentConfiguration$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration.Companion = r0
            return
    }

    public ReceiveContentConfiguration() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract androidx.compose.foundation.content.ReceiveContentListener getReceiveContentListener();

    public final boolean onCommitContent(androidx.compose.foundation.content.TransferableContent r2) {
            r1 = this;
            androidx.compose.foundation.content.ReceiveContentListener r0 = r1.getReceiveContentListener()
            androidx.compose.foundation.content.TransferableContent r0 = r0.onReceive(r2)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            r2 = r2 ^ 1
            return r2
    }
}
