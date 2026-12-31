package androidx.compose.foundation.lazy.layout;
/* compiled from: Lazy.android.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0083\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/layout/DefaultLazyKey;", "Landroid/os/Parcelable;", "index", "", "(I)V", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultLazyKey implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.compose.foundation.lazy.layout.DefaultLazyKey> CREATOR = null;
    public static final androidx.compose.foundation.lazy.layout.DefaultLazyKey.Companion Companion = null;
    private final int index;

    /* compiled from: Lazy.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0002¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/layout/DefaultLazyKey$Companion;", "", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Landroidx/compose/foundation/lazy/layout/DefaultLazyKey;", "getCREATOR$annotations", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getCREATOR$annotations() {
                return
        }
    }

    static {
            androidx.compose.foundation.lazy.layout.DefaultLazyKey$Companion r0 = new androidx.compose.foundation.lazy.layout.DefaultLazyKey$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.layout.DefaultLazyKey.Companion = r0
            androidx.compose.foundation.lazy.layout.DefaultLazyKey$Companion$CREATOR$1 r0 = new androidx.compose.foundation.lazy.layout.DefaultLazyKey$Companion$CREATOR$1
            r0.<init>()
            android.os.Parcelable$Creator r0 = (android.os.Parcelable.Creator) r0
            androidx.compose.foundation.lazy.layout.DefaultLazyKey.CREATOR = r0
            return
    }

    public DefaultLazyKey(int r1) {
            r0 = this;
            r0.<init>()
            r0.index = r1
            return
    }

    private final int component1() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.lazy.layout.DefaultLazyKey copy$default(androidx.compose.foundation.lazy.layout.DefaultLazyKey r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            int r1 = r0.index
        L6:
            androidx.compose.foundation.lazy.layout.DefaultLazyKey r0 = r0.copy(r1)
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.DefaultLazyKey copy(int r2) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.DefaultLazyKey r0 = new androidx.compose.foundation.lazy.layout.DefaultLazyKey
            r0.<init>(r2)
            return r0
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r1 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.lazy.layout.DefaultLazyKey
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.lazy.layout.DefaultLazyKey r4 = (androidx.compose.foundation.lazy.layout.DefaultLazyKey) r4
            int r1 = r3.index
            int r4 = r4.index
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.index
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DefaultLazyKey(index="
            r0.<init>(r1)
            int r1 = r2.index
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.index
            r1.writeInt(r2)
            return
    }
}
