.class public final Ln/w;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/o;


# instance fields
.field public final q:Lq/i;

.field public r:Z

.field public s:Z

.field public t:Z


# direct methods
.method public constructor <init>(Lq/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS/p;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln/w;->q:Lq/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e(Lq0/F;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Lq0/F;->a()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Ln/w;->r:Z

    .line 5
    .line 6
    iget-object v1, p1, Lq0/F;->d:Lb0/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-wide v2, LZ/t;->b:J

    .line 11
    .line 12
    const v0, 0x3e99999a    # 0.3f

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v2, v3}, LZ/t;->b(FJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide v5

    .line 19
    invoke-interface {v1}, Lb0/d;->g()J

    .line 20
    .line 21
    .line 22
    move-result-wide v7

    .line 23
    const/16 v9, 0x7a

    .line 24
    .line 25
    move-object v4, p1

    .line 26
    invoke-static/range {v4 .. v9}, Lb0/d;->K(Lb0/d;JJI)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-boolean v0, p0, Ln/w;->s:Z

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    iget-boolean v0, p0, Ln/w;->t:Z

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    :cond_1
    sget-wide v2, LZ/t;->b:J

    .line 39
    .line 40
    const v0, 0x3dcccccd    # 0.1f

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v2, v3}, LZ/t;->b(FJ)J

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    invoke-interface {v1}, Lb0/d;->g()J

    .line 48
    .line 49
    .line 50
    move-result-wide v7

    .line 51
    const/16 v9, 0x7a

    .line 52
    .line 53
    move-object v4, p1

    .line 54
    invoke-static/range {v4 .. v9}, Lb0/d;->K(Lb0/d;JJI)V

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_0
    return-void
.end method

.method public final o0()V
    .locals 5

    .line 1
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ln/v;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Ln/v;-><init>(Ln/w;Lv1/d;)V

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-static {v0, v2, v4, v1, v3}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 14
    .line 15
    .line 16
    return-void
.end method
