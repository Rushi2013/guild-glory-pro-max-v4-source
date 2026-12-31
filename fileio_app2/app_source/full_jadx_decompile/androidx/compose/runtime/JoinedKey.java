package androidx.compose.runtime;
/* compiled from: JoinedKey.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0003J!\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0002J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0006¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/JoinedKey;", "", "left", "right", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getLeft", "()Ljava/lang/Object;", "getRight", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "hashCodeOf", "value", "toString", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class JoinedKey {
    public static final int $stable = 8;
    private final java.lang.Object left;
    private final java.lang.Object right;

    static {
            return
    }

    public JoinedKey(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.left = r1
            r0.right = r2
            return
    }

    public static /* synthetic */ androidx.compose.runtime.JoinedKey copy$default(androidx.compose.runtime.JoinedKey r0, java.lang.Object r1, java.lang.Object r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.Object r1 = r0.left
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.Object r2 = r0.right
        Lc:
            androidx.compose.runtime.JoinedKey r0 = r0.copy(r1, r2)
            return r0
    }

    private final int hashCodeOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.lang.Enum
            if (r0 == 0) goto Lb
            java.lang.Enum r2 = (java.lang.Enum) r2
            int r2 = r2.ordinal()
            goto L13
        Lb:
            if (r2 == 0) goto L12
            int r2 = r2.hashCode()
            goto L13
        L12:
            r2 = 0
        L13:
            return r2
    }

    public final java.lang.Object component1() {
            r1 = this;
            java.lang.Object r0 = r1.left
            return r0
    }

    public final java.lang.Object component2() {
            r1 = this;
            java.lang.Object r0 = r1.right
            return r0
    }

    public final androidx.compose.runtime.JoinedKey copy(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            androidx.compose.runtime.JoinedKey r0 = new androidx.compose.runtime.JoinedKey
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.runtime.JoinedKey
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.runtime.JoinedKey r5 = (androidx.compose.runtime.JoinedKey) r5
            java.lang.Object r1 = r4.left
            java.lang.Object r3 = r5.left
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Object r1 = r4.right
            java.lang.Object r5 = r5.right
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.Object getLeft() {
            r1 = this;
            java.lang.Object r0 = r1.left
            return r0
    }

    public final java.lang.Object getRight() {
            r1 = this;
            java.lang.Object r0 = r1.right
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.Object r0 = r2.left
            int r0 = r2.hashCodeOf(r0)
            int r0 = r0 * 31
            java.lang.Object r1 = r2.right
            int r1 = r2.hashCodeOf(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JoinedKey(left="
            r0.<init>(r1)
            java.lang.Object r1 = r2.left
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", right="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Object r1 = r2.right
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
