.class public abstract LC/y;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/k;
.implements Lq0/o;
.implements Lq0/v;


# instance fields
.field public final q:Lq/i;

.field public final r:Z

.field public final s:F

.field public final t:LA/Z;

.field public final u:LD/J;

.field public v:LC/F;

.field public w:F

.field public x:J

.field public y:Z

.field public final z:Lj/x;


# direct methods
.method public constructor <init>(Lq/i;ZFLA/Z;LD/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LS/p;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC/y;->q:Lq/i;

    .line 5
    .line 6
    iput-boolean p2, p0, LC/y;->r:Z

    .line 7
    .line 8
    iput p3, p0, LC/y;->s:F

    .line 9
    .line 10
    iput-object p4, p0, LC/y;->t:LA/Z;

    .line 11
    .line 12
    iput-object p5, p0, LC/y;->u:LD/J;

    .line 13
    .line 14
    const-wide/16 p1, 0x0

    .line 15
    .line 16
    iput-wide p1, p0, LC/y;->x:J

    .line 17
    .line 18
    new-instance p1, Lj/x;

    .line 19
    .line 20
    invoke-direct {p1}, Lj/x;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LC/y;->z:Lj/x;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final e(Lq0/F;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lq0/F;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LC/y;->v:LC/F;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v1, p0, LC/y;->w:F

    .line 9
    .line 10
    iget-object v2, p0, LC/y;->t:LA/Z;

    .line 11
    .line 12
    invoke-virtual {v2}, LA/Z;->u()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {v0, p1, v1, v2, v3}, LC/F;->a(Lq0/F;FJ)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0, p1}, LC/y;->x0(Lq0/F;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final l0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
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
    new-instance v1, LC/x;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, LC/x;-><init>(LC/y;Lv1/d;)V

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

.method public abstract w0(Lq/k;JF)V
.end method

.method public abstract x0(Lq0/F;)V
.end method

.method public final y0(Lq/m;)V
    .locals 3

    .line 1
    instance-of v0, p1, Lq/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lq/k;

    .line 6
    .line 7
    iget-wide v0, p0, LC/y;->x:J

    .line 8
    .line 9
    iget v2, p0, LC/y;->w:F

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0, v1, v2}, LC/y;->w0(Lq/k;JF)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    instance-of v0, p1, Lq/l;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast p1, Lq/l;

    .line 20
    .line 21
    iget-object p1, p1, Lq/l;->a:Lq/k;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, LC/y;->z0(Lq/k;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    instance-of v0, p1, Lq/j;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    check-cast p1, Lq/j;

    .line 32
    .line 33
    iget-object p1, p1, Lq/j;->a:Lq/k;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, LC/y;->z0(Lq/k;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_0
    return-void
.end method

.method public final z(J)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LC/y;->y:Z

    .line 3
    .line 4
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lq0/D;->t:LL0/b;

    .line 9
    .line 10
    invoke-static {p1, p2}, Li0/c;->I(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    iput-wide p1, p0, LC/y;->x:J

    .line 15
    .line 16
    iget p1, p0, LC/y;->s:F

    .line 17
    .line 18
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    iget-boolean p1, p0, LC/y;->r:Z

    .line 25
    .line 26
    iget-wide v1, p0, LC/y;->x:J

    .line 27
    .line 28
    invoke-static {v0, p1, v1, v2}, LC/q;->a(LL0/b;ZJ)F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-interface {v0, p1}, LL0/b;->H(F)F

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    :goto_0
    iput p1, p0, LC/y;->w:F

    .line 38
    .line 39
    iget-object p1, p0, LC/y;->z:Lj/x;

    .line 40
    .line 41
    iget-object p2, p1, Lj/x;->a:[Ljava/lang/Object;

    .line 42
    .line 43
    iget v0, p1, Lj/x;->b:I

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    move v2, v1

    .line 47
    :goto_1
    if-ge v2, v0, :cond_1

    .line 48
    .line 49
    aget-object v3, p2, v2

    .line 50
    .line 51
    check-cast v3, Lq/m;

    .line 52
    .line 53
    invoke-virtual {p0, v3}, LC/y;->y0(Lq/m;)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    iget-object p2, p1, Lj/x;->a:[Ljava/lang/Object;

    .line 60
    .line 61
    iget v0, p1, Lj/x;->b:I

    .line 62
    .line 63
    invoke-static {p2, v1, v0}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 64
    .line 65
    .line 66
    iput v1, p1, Lj/x;->b:I

    .line 67
    .line 68
    return-void
.end method

.method public abstract z0(Lq/k;)V
.end method
