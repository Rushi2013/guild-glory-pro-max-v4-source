package com.android.apksig.internal.zip;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class EocdRecord {
    private static final int CD_OFFSET_OFFSET = 16;
    private static final int CD_RECORD_COUNT_ON_DISK_OFFSET = 8;
    private static final int CD_RECORD_COUNT_TOTAL_OFFSET = 10;
    private static final int CD_SIZE_OFFSET = 12;

    public EocdRecord() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.nio.ByteBuffer createWithModifiedCentralDirectoryInfo(java.nio.ByteBuffer r2, int r3, long r4, long r6) {
            int r0 = r2.remaining()
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r1)
            java.nio.ByteBuffer r1 = r2.slice()
            r0.put(r1)
            r0.flip()
            r1 = 8
            com.android.apksig.internal.zip.ZipUtils.setUnsignedInt16(r0, r1, r3)
            r1 = 10
            com.android.apksig.internal.zip.ZipUtils.setUnsignedInt16(r0, r1, r3)
            r1 = 12
            com.android.apksig.internal.zip.ZipUtils.setUnsignedInt32(r0, r1, r4)
            r1 = 16
            com.android.apksig.internal.zip.ZipUtils.setUnsignedInt32(r0, r1, r6)
            return r0
    }

    public static java.nio.ByteBuffer createWithPaddedComment(java.nio.ByteBuffer r2, int r3) {
            int r0 = r2.remaining()
            int r0 = r0 + r3
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r1)
            java.nio.ByteBuffer r1 = r2.slice()
            r0.put(r1)
            r0.rewind()
            com.android.apksig.internal.zip.ZipUtils.updateZipEocdCommentLen(r0)
            return r0
    }
}
