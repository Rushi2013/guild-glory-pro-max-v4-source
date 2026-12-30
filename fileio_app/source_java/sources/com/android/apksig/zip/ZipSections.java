package com.android.apksig.zip;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ZipSections {
    private final long mCentralDirectoryOffset;
    private final int mCentralDirectoryRecordCount;
    private final long mCentralDirectorySizeBytes;
    private final java.nio.ByteBuffer mEocd;
    private final long mEocdOffset;

    public ZipSections(long r1, long r3, int r5, long r6, java.nio.ByteBuffer r8) {
            r0 = this;
            r0.<init>()
            r0.mCentralDirectoryOffset = r1
            r0.mCentralDirectorySizeBytes = r3
            r0.mCentralDirectoryRecordCount = r5
            r0.mEocdOffset = r6
            r0.mEocd = r8
            return
    }

    public long getZipCentralDirectoryOffset() {
            r2 = this;
            long r0 = r2.mCentralDirectoryOffset
            return r0
    }

    public int getZipCentralDirectoryRecordCount() {
            r1 = this;
            int r0 = r1.mCentralDirectoryRecordCount
            return r0
    }

    public long getZipCentralDirectorySizeBytes() {
            r2 = this;
            long r0 = r2.mCentralDirectorySizeBytes
            return r0
    }

    public java.nio.ByteBuffer getZipEndOfCentralDirectory() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.mEocd
            return r0
    }

    public long getZipEndOfCentralDirectoryOffset() {
            r2 = this;
            long r0 = r2.mEocdOffset
            return r0
    }
}
