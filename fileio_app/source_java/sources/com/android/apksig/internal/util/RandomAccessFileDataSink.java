package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class RandomAccessFileDataSink implements com.android.apksig.util.DataSink {
    private final java.io.RandomAccessFile mFile;
    private final java.nio.channels.FileChannel mFileChannel;
    private long mPosition;

    public RandomAccessFileDataSink(java.io.RandomAccessFile r3) {
            r2 = this;
            r0 = 0
            r2.<init>(r3, r0)
            return
    }

    public RandomAccessFileDataSink(java.io.RandomAccessFile r4, long r5) {
            r3 = this;
            r3.<init>()
            if (r4 == 0) goto L2f
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L16
            r3.mFile = r4
            java.nio.channels.FileChannel r0 = r4.getChannel()
            r3.mFileChannel = r0
            r3.mPosition = r5
            return
        L16:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "startPosition: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "file == null"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(java.nio.ByteBuffer r7) throws java.io.IOException {
            r6 = this;
            int r0 = r7.remaining()
            if (r0 != 0) goto L7
            return
        L7:
            java.io.RandomAccessFile r1 = r6.mFile
            monitor-enter(r1)
            java.io.RandomAccessFile r2 = r6.mFile     // Catch: java.lang.Throwable -> L25
            long r3 = r6.mPosition     // Catch: java.lang.Throwable -> L25
            r2.seek(r3)     // Catch: java.lang.Throwable -> L25
        L11:
            boolean r2 = r7.hasRemaining()     // Catch: java.lang.Throwable -> L25
            if (r2 == 0) goto L1d
            java.nio.channels.FileChannel r2 = r6.mFileChannel     // Catch: java.lang.Throwable -> L25
            r2.write(r7)     // Catch: java.lang.Throwable -> L25
            goto L11
        L1d:
            long r2 = r6.mPosition     // Catch: java.lang.Throwable -> L25
            long r4 = (long) r0     // Catch: java.lang.Throwable -> L25
            long r2 = r2 + r4
            r6.mPosition = r2     // Catch: java.lang.Throwable -> L25
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L25
            return
        L25:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L25
            throw r2
    }

    @Override // com.android.apksig.util.DataSink
    public void consume(byte[] r6, int r7, int r8) throws java.io.IOException {
            r5 = this;
            if (r7 < 0) goto L46
            int r0 = r6.length
            if (r7 > r0) goto L22
            if (r8 != 0) goto L8
            return
        L8:
            java.io.RandomAccessFile r0 = r5.mFile
            monitor-enter(r0)
            java.io.RandomAccessFile r1 = r5.mFile     // Catch: java.lang.Throwable -> L1f
            long r2 = r5.mPosition     // Catch: java.lang.Throwable -> L1f
            r1.seek(r2)     // Catch: java.lang.Throwable -> L1f
            java.io.RandomAccessFile r1 = r5.mFile     // Catch: java.lang.Throwable -> L1f
            r1.write(r6, r7, r8)     // Catch: java.lang.Throwable -> L1f
            long r1 = r5.mPosition     // Catch: java.lang.Throwable -> L1f
            long r3 = (long) r8     // Catch: java.lang.Throwable -> L1f
            long r1 = r1 + r3
            r5.mPosition = r1     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            return
        L1f:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r1
        L22:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "offset: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r2 = ", buf.length: "
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r6.length
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L46:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "offset: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public java.io.RandomAccessFile getFile() {
            r1 = this;
            java.io.RandomAccessFile r0 = r1.mFile
            return r0
    }
}
