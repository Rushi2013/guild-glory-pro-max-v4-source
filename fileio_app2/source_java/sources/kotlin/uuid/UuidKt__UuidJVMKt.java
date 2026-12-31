package kotlin.uuid;
/* compiled from: UuidJVM.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0001\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0003H\u0007\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0001H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001H\u0007\u001a\r\u0010\b\u001a\u00020\t*\u00020\tH\u0080\b\u001a\r\u0010\n\u001a\u00020\u000b*\u00020\u0001H\u0087\b\u001a\r\u0010\f\u001a\u00020\u0001*\u00020\u000bH\u0087\b¨\u0006\r"}, d2 = {"secureRandomUuid", "Lkotlin/uuid/Uuid;", "getUuid", "Ljava/nio/ByteBuffer;", "index", "", "putUuid", "uuid", "reverseBytes", "", "toJavaUuid", "Ljava/util/UUID;", "toKotlinUuid", "kotlin-stdlib"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/uuid/UuidKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
class UuidKt__UuidJVMKt {
    public UuidKt__UuidJVMKt() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final kotlin.uuid.Uuid getUuid(java.nio.ByteBuffer r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.position()
            int r0 = r0 + 15
            int r1 = r5.limit()
            if (r0 >= r1) goto L34
            long r0 = r5.getLong()
            long r2 = r5.getLong()
            java.nio.ByteOrder r5 = r5.order()
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r5 == 0) goto L2d
            long r0 = java.lang.Long.reverseBytes(r0)
            long r2 = java.lang.Long.reverseBytes(r2)
        L2d:
            kotlin.uuid.Uuid$Companion r5 = kotlin.uuid.Uuid.Companion
            kotlin.uuid.Uuid r5 = r5.fromLongs(r0, r2)
            return r5
        L34:
            java.nio.BufferUnderflowException r5 = new java.nio.BufferUnderflowException
            r5.<init>()
            throw r5
    }

    public static final kotlin.uuid.Uuid getUuid(java.nio.ByteBuffer r4, int r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r5 < 0) goto L5d
            int r0 = r5 + 15
            int r1 = r4.limit()
            if (r0 >= r1) goto L34
            long r0 = r4.getLong(r5)
            int r5 = r5 + 8
            long r2 = r4.getLong(r5)
            java.nio.ByteOrder r4 = r4.order()
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L2d
            long r0 = java.lang.Long.reverseBytes(r0)
            long r2 = java.lang.Long.reverseBytes(r2)
        L2d:
            kotlin.uuid.Uuid$Companion r4 = kotlin.uuid.Uuid.Companion
            kotlin.uuid.Uuid r4 = r4.fromLongs(r0, r2)
            return r4
        L34:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Not enough bytes to read a uuid at index: "
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r1 = ", with limit: "
            java.lang.StringBuilder r5 = r5.append(r1)
            int r4 = r4.limit()
            java.lang.StringBuilder r4 = r5.append(r4)
            r5 = 32
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L5d:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Negative index: "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public static final java.nio.ByteBuffer putUuid(java.nio.ByteBuffer r5, int r6, kotlin.uuid.Uuid r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "uuid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            long r0 = r7.getMostSignificantBits()
            long r2 = r7.getLeastSignificantBits()
            if (r6 < 0) goto L72
            int r7 = r6 + 15
            int r4 = r5.limit()
            if (r7 >= r4) goto L49
            java.nio.ByteOrder r7 = r5.order()
            java.nio.ByteOrder r4 = java.nio.ByteOrder.BIG_ENDIAN
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r7 == 0) goto L32
            r5.putLong(r6, r0)
            int r6 = r6 + 8
            java.nio.ByteBuffer r5 = r5.putLong(r6, r2)
            goto L43
        L32:
            long r0 = java.lang.Long.reverseBytes(r0)
            r5.putLong(r6, r0)
            int r6 = r6 + 8
            long r0 = java.lang.Long.reverseBytes(r2)
            java.nio.ByteBuffer r5 = r5.putLong(r6, r0)
        L43:
            java.lang.String r6 = "toLongs(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            return r5
        L49:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Not enough capacity to write a uuid at index: "
            r0.<init>(r1)
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r0 = ", with limit: "
            java.lang.StringBuilder r6 = r6.append(r0)
            int r5 = r5.limit()
            java.lang.StringBuilder r5 = r6.append(r5)
            r6 = 32
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r7.<init>(r5)
            throw r7
        L72:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Negative index: "
            r7.<init>(r0)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    public static final java.nio.ByteBuffer putUuid(java.nio.ByteBuffer r5, kotlin.uuid.Uuid r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "uuid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            long r0 = r6.getMostSignificantBits()
            long r2 = r6.getLeastSignificantBits()
            int r6 = r5.position()
            int r6 = r6 + 15
            int r4 = r5.limit()
            if (r6 >= r4) goto L47
            java.nio.ByteOrder r6 = r5.order()
            java.nio.ByteOrder r4 = java.nio.ByteOrder.BIG_ENDIAN
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r6 == 0) goto L32
            r5.putLong(r0)
            java.nio.ByteBuffer r5 = r5.putLong(r2)
            goto L41
        L32:
            long r0 = java.lang.Long.reverseBytes(r0)
            r5.putLong(r0)
            long r0 = java.lang.Long.reverseBytes(r2)
            java.nio.ByteBuffer r5 = r5.putLong(r0)
        L41:
            java.lang.String r6 = "toLongs(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            return r5
        L47:
            java.nio.BufferOverflowException r5 = new java.nio.BufferOverflowException
            r5.<init>()
            throw r5
    }

    public static final long reverseBytes(long r0) {
            long r0 = java.lang.Long.reverseBytes(r0)
            return r0
    }

    public static final kotlin.uuid.Uuid secureRandomUuid() {
            r0 = 16
            byte[] r0 = new byte[r0]
            kotlin.uuid.SecureRandomHolder r1 = kotlin.uuid.SecureRandomHolder.INSTANCE
            java.security.SecureRandom r1 = r1.getInstance()
            r1.nextBytes(r0)
            kotlin.uuid.Uuid r0 = kotlin.uuid.UuidKt.uuidFromRandomBytes(r0)
            return r0
    }

    public static final java.util.UUID toJavaUuid(kotlin.uuid.Uuid r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            long r0 = r4.getMostSignificantBits()
            long r2 = r4.getLeastSignificantBits()
            java.util.UUID r4 = new java.util.UUID
            r4.<init>(r0, r2)
            return r4
    }

    public static final kotlin.uuid.Uuid toKotlinUuid(java.util.UUID r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.uuid.Uuid$Companion r0 = kotlin.uuid.Uuid.Companion
            long r1 = r5.getMostSignificantBits()
            long r3 = r5.getLeastSignificantBits()
            kotlin.uuid.Uuid r5 = r0.fromLongs(r1, r3)
            return r5
    }
}
