.class public final Lo0/V;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lo0/Y;

.field public b:Lo0/A;

.field public final c:Lo0/U;

.field public final d:Lo0/U;

.field public final e:Lo0/U;


# direct methods
.method public constructor <init>(Lo0/Y;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo0/V;->a:Lo0/Y;

    .line 5
    .line 6
    new-instance p1, Lo0/U;

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    invoke-direct {p1, p0, v0}, Lo0/U;-><init>(Lo0/V;I)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lo0/V;->c:Lo0/U;

    .line 13
    .line 14
    new-instance p1, Lo0/U;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p1, p0, v0}, Lo0/U;-><init>(Lo0/V;I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lo0/V;->d:Lo0/U;

    .line 21
    .line 22
    new-instance p1, Lo0/U;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-direct {p1, p0, v0}, Lo0/U;-><init>(Lo0/V;I)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lo0/V;->e:Lo0/U;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a()Lo0/A;
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/V;->b:Lo0/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v1, "SubcomposeLayoutState is not attached to SubcomposeLayout"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method
