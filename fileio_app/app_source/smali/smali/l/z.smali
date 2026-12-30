.class public abstract Ll/z;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ly/s;

.field public static final b:Lm/Q;

.field public static final c:Lm/Q;

.field public static final d:Lm/Q;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget-object v0, Ll/c;->g:Ll/c;

    .line 2
    .line 3
    sget-object v1, Ll/c;->h:Ll/c;

    .line 4
    .line 5
    sget-object v2, Lm/n0;->a:Ly/s;

    .line 6
    .line 7
    new-instance v2, Ly/s;

    .line 8
    .line 9
    const/16 v3, 0xc

    .line 10
    .line 11
    invoke-direct {v2, v0, v3, v1}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sput-object v2, Ll/z;->a:Ly/s;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    const/high16 v1, 0x43c80000    # 400.0f

    .line 18
    .line 19
    const/4 v2, 0x5

    .line 20
    invoke-static {v1, v0, v2}, Lm/e;->k(FLjava/lang/Object;I)Lm/Q;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Ll/z;->b:Lm/Q;

    .line 25
    .line 26
    sget-object v0, Lm/v0;->a:Ljava/lang/Object;

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    invoke-static {v0, v0}, La/a;->d(II)J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    new-instance v4, LL0/h;

    .line 34
    .line 35
    invoke-direct {v4, v2, v3}, LL0/h;-><init>(J)V

    .line 36
    .line 37
    .line 38
    invoke-static {v1, v4, v0}, Lm/e;->k(FLjava/lang/Object;I)Lm/Q;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    sput-object v2, Ll/z;->c:Lm/Q;

    .line 43
    .line 44
    invoke-static {v0, v0}, Li0/c;->c(II)J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    new-instance v4, LL0/j;

    .line 49
    .line 50
    invoke-direct {v4, v2, v3}, LL0/j;-><init>(J)V

    .line 51
    .line 52
    .line 53
    invoke-static {v1, v4, v0}, Lm/e;->k(FLjava/lang/Object;I)Lm/Q;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sput-object v0, Ll/z;->d:Lm/Q;

    .line 58
    .line 59
    return-void
.end method

.method public static a(Lm/m0;)Ll/D;
    .locals 8

    .line 1
    new-instance v0, Ll/D;

    .line 2
    .line 3
    new-instance v7, Ll/L;

    .line 4
    .line 5
    new-instance v2, Ll/F;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v2, v1, p0}, Ll/F;-><init>(FLm/y;)V

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/16 v6, 0x3e

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    move-object v1, v7

    .line 17
    invoke-direct/range {v1 .. v6}, Ll/L;-><init>(Ll/F;LY/f;ZLjava/util/LinkedHashMap;I)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v7}, Ll/D;-><init>(Ll/L;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method
