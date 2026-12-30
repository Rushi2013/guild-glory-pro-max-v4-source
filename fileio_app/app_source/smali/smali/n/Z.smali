.class public final Ln/Z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln/K;
.implements Ln/c0;
.implements LZ/O;


# static fields
.field public static final e:Ln/Z;

.field public static final f:Ln/Z;


# instance fields
.field public final synthetic d:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ln/Z;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ln/Z;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ln/Z;->e:Ln/Z;

    .line 8
    .line 9
    new-instance v0, Ln/Z;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Ln/Z;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ln/Z;->f:Ln/Z;

    .line 16
    .line 17
    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Ln/Z;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()LS/q;
    .locals 1

    .line 1
    sget-object v0, LS/n;->a:LS/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(JLL0/k;LL0/b;)LZ/H;
    .locals 3

    .line 1
    iget p3, p0, Ln/Z;->d:I

    .line 2
    .line 3
    packed-switch p3, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget p3, Ln/u;->a:F

    .line 7
    .line 8
    invoke-interface {p4, p3}, LL0/b;->k(F)I

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    int-to-float p3, p3

    .line 13
    new-instance p4, LZ/F;

    .line 14
    .line 15
    new-instance v0, LY/e;

    .line 16
    .line 17
    neg-float v1, p3

    .line 18
    invoke-static {p1, p2}, LY/i;->d(J)F

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    add-float/2addr v2, p3

    .line 23
    invoke-static {p1, p2}, LY/i;->b(J)F

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-direct {v0, v1, p2, v2, p1}, LY/e;-><init>(FFFF)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p4, v0}, LZ/F;-><init>(LY/e;)V

    .line 32
    .line 33
    .line 34
    return-object p4

    .line 35
    :pswitch_0
    sget p3, Ln/u;->a:F

    .line 36
    .line 37
    invoke-interface {p4, p3}, LL0/b;->k(F)I

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    int-to-float p3, p3

    .line 42
    new-instance p4, LZ/F;

    .line 43
    .line 44
    new-instance v0, LY/e;

    .line 45
    .line 46
    neg-float v1, p3

    .line 47
    invoke-static {p1, p2}, LY/i;->d(J)F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-static {p1, p2}, LY/i;->b(J)F

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    add-float/2addr p1, p3

    .line 56
    const/4 p2, 0x0

    .line 57
    invoke-direct {v0, p2, v1, v2, p1}, LY/e;-><init>(FFFF)V

    .line 58
    .line 59
    .line 60
    invoke-direct {p4, v0}, LZ/F;-><init>(LY/e;)V

    .line 61
    .line 62
    .line 63
    return-object p4

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public c(JLp/s0;Lv1/d;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lp/s0;

    .line 2
    .line 3
    iget-object p3, p3, Lp/s0;->k:Lp/u0;

    .line 4
    .line 5
    invoke-direct {v0, p3, p4}, Lp/s0;-><init>(Lp/u0;Lv1/d;)V

    .line 6
    .line 7
    .line 8
    iput-wide p1, v0, Lp/s0;->j:J

    .line 9
    .line 10
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lp/s0;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    sget-object p3, Lw1/a;->d:Lw1/a;

    .line 17
    .line 18
    if-ne p2, p3, :cond_0

    .line 19
    .line 20
    return-object p2

    .line 21
    :cond_0
    return-object p1
.end method

.method public d(Lq0/F;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lq0/F;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public f(JILA/h0;)J
    .locals 1

    .line 1
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p3, p4, LA/h0;->f:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p3, Lp/u0;

    .line 7
    .line 8
    iget-object p4, p3, Lp/u0;->h:Lp/U;

    .line 9
    .line 10
    iget v0, p3, Lp/u0;->g:I

    .line 11
    .line 12
    invoke-static {p3, p4, p1, p2, v0}, Lp/u0;->a(Lp/u0;Lp/U;JI)J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    new-instance p3, LY/c;

    .line 17
    .line 18
    invoke-direct {p3, p1, p2}, LY/c;-><init>(J)V

    .line 19
    .line 20
    .line 21
    iget-wide p1, p3, LY/c;->a:J

    .line 22
    .line 23
    return-wide p1
.end method
