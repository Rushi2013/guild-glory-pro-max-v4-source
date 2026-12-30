.class public abstract LE/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lm/m0;

.field public static final b:Lm/m0;

.field public static final c:Lm/m0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lm/s;

    .line 2
    .line 3
    const v1, 0x3ecccccd    # 0.4f

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const v3, 0x3f19999a    # 0.6f

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, Lm/s;-><init>(FFF)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lm/m0;

    .line 14
    .line 15
    sget-object v2, Lm/x;->a:Lm/s;

    .line 16
    .line 17
    const/16 v3, 0x78

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-direct {v1, v3, v4, v2}, Lm/m0;-><init>(IILm/w;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LE/e;->a:Lm/m0;

    .line 24
    .line 25
    new-instance v1, Lm/m0;

    .line 26
    .line 27
    const/16 v2, 0x96

    .line 28
    .line 29
    invoke-direct {v1, v2, v4, v0}, Lm/m0;-><init>(IILm/w;)V

    .line 30
    .line 31
    .line 32
    sput-object v1, LE/e;->b:Lm/m0;

    .line 33
    .line 34
    new-instance v1, Lm/m0;

    .line 35
    .line 36
    invoke-direct {v1, v3, v4, v0}, Lm/m0;-><init>(IILm/w;)V

    .line 37
    .line 38
    .line 39
    sput-object v1, LE/e;->c:Lm/m0;

    .line 40
    .line 41
    return-void
.end method
