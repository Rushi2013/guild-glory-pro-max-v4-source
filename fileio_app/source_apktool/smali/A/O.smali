.class public abstract LA/O;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lm/l;

.field public static final b:Ly/s;

.field public static final c:J

.field public static final d:Lm/Q;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lm/l;

    .line 2
    .line 3
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 4
    .line 5
    invoke-direct {v0, v1, v1}, Lm/l;-><init>(FF)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LA/O;->a:Lm/l;

    .line 9
    .line 10
    sget-object v0, LA/H;->f:LA/H;

    .line 11
    .line 12
    sget-object v1, LA/H;->g:LA/H;

    .line 13
    .line 14
    sget-object v2, Lm/n0;->a:Ly/s;

    .line 15
    .line 16
    new-instance v2, Ly/s;

    .line 17
    .line 18
    const/16 v3, 0xc

    .line 19
    .line 20
    invoke-direct {v2, v0, v3, v1}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    sput-object v2, LA/O;->b:Ly/s;

    .line 24
    .line 25
    const v0, 0x3c23d70a    # 0.01f

    .line 26
    .line 27
    .line 28
    invoke-static {v0, v0}, LY/d;->z(FF)J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    sput-wide v0, LA/O;->c:J

    .line 33
    .line 34
    new-instance v2, Lm/Q;

    .line 35
    .line 36
    new-instance v3, LY/c;

    .line 37
    .line 38
    invoke-direct {v3, v0, v1}, LY/c;-><init>(J)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v2, v3}, Lm/Q;-><init>(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    sput-object v2, LA/O;->d:Lm/Q;

    .line 45
    .line 46
    return-void
.end method
