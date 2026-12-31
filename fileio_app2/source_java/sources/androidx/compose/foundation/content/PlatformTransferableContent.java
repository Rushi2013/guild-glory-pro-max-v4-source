package androidx.compose.foundation.content;
/* compiled from: TransferableContent.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/content/PlatformTransferableContent;", "", "linkUri", "Landroid/net/Uri;", "extras", "Landroid/os/Bundle;", "(Landroid/net/Uri;Landroid/os/Bundle;)V", "getExtras", "()Landroid/os/Bundle;", "getLinkUri", "()Landroid/net/Uri;", "equals", "", "other", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlatformTransferableContent {
    public static final int $stable = 8;
    private final android.os.Bundle extras;
    private final android.net.Uri linkUri;

    static {
            return
    }

    public PlatformTransferableContent(android.net.Uri r1, android.os.Bundle r2) {
            r0 = this;
            r0.<init>()
            r0.linkUri = r1
            r0.extras = r2
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.content.PlatformTransferableContent
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            android.net.Uri r1 = r4.linkUri
            androidx.compose.foundation.content.PlatformTransferableContent r5 = (androidx.compose.foundation.content.PlatformTransferableContent) r5
            android.net.Uri r3 = r5.linkUri
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            android.os.Bundle r1 = r4.extras
            android.os.Bundle r5 = r5.extras
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final android.os.Bundle getExtras() {
            r1 = this;
            android.os.Bundle r0 = r1.extras
            return r0
    }

    public final android.net.Uri getLinkUri() {
            r1 = this;
            android.net.Uri r0 = r1.linkUri
            return r0
    }

    public int hashCode() {
            r2 = this;
            android.net.Uri r0 = r2.linkUri
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            int r0 = r0 * 31
            android.os.Bundle r1 = r2.extras
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlatformTransferableContent(linkUri="
            r0.<init>(r1)
            android.net.Uri r1 = r2.linkUri
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", extras="
            java.lang.StringBuilder r0 = r0.append(r1)
            android.os.Bundle r1 = r2.extras
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
