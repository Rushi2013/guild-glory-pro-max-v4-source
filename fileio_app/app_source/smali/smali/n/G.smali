.class public final Ln/G;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/p0;
.implements Lq0/p;


# static fields
.field public static final s:Ln/Z;


# instance fields
.field public q:Z

.field public r:Lq0/Z;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ln/Z;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Ln/Z;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ln/G;->s:Ln/Z;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final P(Lq0/Z;)V
    .locals 1

    .line 1
    iput-object p1, p0, Ln/G;->r:Lq0/Z;

    .line 2
    .line 3
    iget-boolean v0, p0, Ln/G;->q:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Lq0/Z;->I0()LS/p;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-boolean p1, p1, LS/p;->p:Z

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Ln/G;->r:Lq0/Z;

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    invoke-virtual {p1}, Lq0/Z;->I0()LS/p;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-boolean p1, p1, LS/p;->p:Z

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Ln/G;->w0()Ln/H;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Ln/G;->r:Lq0/Z;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Ln/H;->w0(Lo0/p;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {p0}, Ln/G;->w0()Ln/H;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p1, v0}, Ln/H;->w0(Lo0/p;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void
.end method

.method public final l0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final t()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Ln/G;->s:Ln/Z;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w0()Ln/H;
    .locals 3

    .line 1
    iget-boolean v0, p0, LS/p;->p:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Ln/H;->r:Ln/Z;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lq0/f;->j(Lq0/l;Ljava/lang/Object;)Lq0/p0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v2, v0, Ln/H;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Ln/H;

    .line 18
    .line 19
    :cond_0
    return-object v1
.end method
