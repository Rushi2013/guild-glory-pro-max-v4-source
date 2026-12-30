.class public abstract LF/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lz0/G;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v10, LK0/e;

    .line 2
    .line 3
    sget v0, LK0/d;->a:F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v10, v0, v1}, LK0/e;-><init>(FI)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lz0/G;->d:Lz0/G;

    .line 10
    .line 11
    sget-object v9, LE/c;->a:Lz0/u;

    .line 12
    .line 13
    const-wide/16 v5, 0x0

    .line 14
    .line 15
    const-wide/16 v7, 0x0

    .line 16
    .line 17
    const-wide/16 v1, 0x0

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const v11, 0xe7ffff

    .line 22
    .line 23
    .line 24
    invoke-static/range {v0 .. v11}, Lz0/G;->a(Lz0/G;JLE0/l;LE0/r;JJLz0/u;LK0/e;I)Lz0/G;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sput-object v0, LF/n;->a:Lz0/G;

    .line 29
    .line 30
    return-void
.end method
