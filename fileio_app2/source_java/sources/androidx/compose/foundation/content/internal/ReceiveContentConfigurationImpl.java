package androidx.compose.foundation.content.internal;
/* compiled from: ReceiveContentConfiguration.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/content/internal/ReceiveContentConfigurationImpl;", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "receiveContentListener", "Landroidx/compose/foundation/content/ReceiveContentListener;", "(Landroidx/compose/foundation/content/ReceiveContentListener;)V", "getReceiveContentListener", "()Landroidx/compose/foundation/content/ReceiveContentListener;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ReceiveContentConfigurationImpl extends androidx.compose.foundation.content.internal.ReceiveContentConfiguration {
    private final androidx.compose.foundation.content.ReceiveContentListener receiveContentListener;

    public ReceiveContentConfigurationImpl(androidx.compose.foundation.content.ReceiveContentListener r1) {
            r0 = this;
            r0.<init>()
            r0.receiveContentListener = r1
            return
    }

    public static /* synthetic */ androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl copy$default(androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl r0, androidx.compose.foundation.content.ReceiveContentListener r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            androidx.compose.foundation.content.ReceiveContentListener r1 = r0.receiveContentListener
        L6:
            androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl r0 = r0.copy(r1)
            return r0
    }

    public final androidx.compose.foundation.content.ReceiveContentListener component1() {
            r1 = this;
            androidx.compose.foundation.content.ReceiveContentListener r0 = r1.receiveContentListener
            return r0
    }

    public final androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl copy(androidx.compose.foundation.content.ReceiveContentListener r2) {
            r1 = this;
            androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl r0 = new androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl r4 = (androidx.compose.foundation.content.internal.ReceiveContentConfigurationImpl) r4
            androidx.compose.foundation.content.ReceiveContentListener r1 = r3.receiveContentListener
            androidx.compose.foundation.content.ReceiveContentListener r4 = r4.receiveContentListener
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // androidx.compose.foundation.content.internal.ReceiveContentConfiguration
    public androidx.compose.foundation.content.ReceiveContentListener getReceiveContentListener() {
            r1 = this;
            androidx.compose.foundation.content.ReceiveContentListener r0 = r1.receiveContentListener
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.foundation.content.ReceiveContentListener r0 = r1.receiveContentListener
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ReceiveContentConfigurationImpl(receiveContentListener="
            r0.<init>(r1)
            androidx.compose.foundation.content.ReceiveContentListener r1 = r2.receiveContentListener
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
