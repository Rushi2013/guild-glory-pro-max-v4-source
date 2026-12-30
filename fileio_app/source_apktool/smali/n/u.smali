.class public abstract Ln/u;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:LS/q;

.field public static final c:LS/q;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0x1e

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Ln/u;->a:F

    .line 5
    .line 6
    sget-object v0, LS/n;->a:LS/n;

    .line 7
    .line 8
    new-instance v1, Ln/Z;

    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    invoke-direct {v1, v2}, Ln/Z;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, La/a;->p(LS/q;LZ/O;)LS/q;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sput-object v1, Ln/u;->b:LS/q;

    .line 19
    .line 20
    new-instance v1, Ln/Z;

    .line 21
    .line 22
    const/4 v2, 0x4

    .line 23
    invoke-direct {v1, v2}, Ln/Z;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0, v1}, La/a;->p(LS/q;LZ/O;)LS/q;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Ln/u;->c:LS/q;

    .line 31
    .line 32
    return-void
.end method
