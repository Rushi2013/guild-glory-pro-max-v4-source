.class public final Lm/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm/p0;


# instance fields
.field public final d:I

.field public final e:I

.field public final f:Lc1/t;


# direct methods
.method public constructor <init>(IILm/w;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lm/u0;->d:I

    .line 5
    .line 6
    iput p2, p0, Lm/u0;->e:I

    .line 7
    .line 8
    new-instance v0, Lc1/t;

    .line 9
    .line 10
    new-instance v1, Lm/B;

    .line 11
    .line 12
    invoke-direct {v1, p1, p2, p3}, Lm/B;-><init>(IILm/w;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1}, Lc1/t;-><init>(Lm/z;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lm/u0;->f:Lc1/t;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final d(JLm/o;Lm/o;Lm/o;)Lm/o;
    .locals 6

    .line 1
    iget-object v0, p0, Lm/u0;->f:Lc1/t;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    invoke-virtual/range {v0 .. v5}, Lc1/t;->d(JLm/o;Lm/o;Lm/o;)Lm/o;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final f(JLm/o;Lm/o;Lm/o;)Lm/o;
    .locals 6

    .line 1
    iget-object v0, p0, Lm/u0;->f:Lc1/t;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    invoke-virtual/range {v0 .. v5}, Lc1/t;->f(JLm/o;Lm/o;Lm/o;)Lm/o;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final j()I
    .locals 1

    .line 1
    iget v0, p0, Lm/u0;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final l()I
    .locals 1

    .line 1
    iget v0, p0, Lm/u0;->e:I

    .line 2
    .line 3
    return v0
.end method
