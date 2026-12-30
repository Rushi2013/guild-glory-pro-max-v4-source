.class public final Ln/s;
.super Lq0/m;
.source "SourceFile"

# interfaces
.implements Lq0/k0;
.implements Li0/d;
.implements LX/c;
.implements Lq0/m0;
.implements Lq0/p0;


# static fields
.field public static final J:Ln/Z;


# instance fields
.field public A:Lk0/C;

.field public B:Lq0/l;

.field public C:Lq/k;

.field public D:Lq/f;

.field public final E:Ljava/util/LinkedHashMap;

.field public F:J

.field public G:Lq/i;

.field public H:Z

.field public final I:Ln/Z;

.field public s:Lq/i;

.field public t:Ln/O;

.field public u:Ljava/lang/String;

.field public v:Lx0/f;

.field public w:Z

.field public x:Lkotlin/jvm/functions/Function0;

.field public final y:Ln/A;

.field public final z:Ln/E;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ln/Z;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Ln/Z;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ln/s;->J:Ln/Z;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lq/i;Ln/O;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lq0/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln/s;->s:Lq/i;

    .line 5
    .line 6
    iput-object p2, p0, Ln/s;->t:Ln/O;

    .line 7
    .line 8
    iput-object p4, p0, Ln/s;->u:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, Ln/s;->v:Lx0/f;

    .line 11
    .line 12
    iput-boolean p3, p0, Ln/s;->w:Z

    .line 13
    .line 14
    iput-object p6, p0, Ln/s;->x:Lkotlin/jvm/functions/Function0;

    .line 15
    .line 16
    new-instance p2, Ln/A;

    .line 17
    .line 18
    invoke-direct {p2}, LS/p;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, Ln/s;->y:Ln/A;

    .line 22
    .line 23
    new-instance p2, Ln/E;

    .line 24
    .line 25
    invoke-direct {p2, p1}, Ln/E;-><init>(Lq/i;)V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Ln/s;->z:Ln/E;

    .line 29
    .line 30
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Ln/s;->E:Ljava/util/LinkedHashMap;

    .line 36
    .line 37
    const-wide/16 p1, 0x0

    .line 38
    .line 39
    iput-wide p1, p0, Ln/s;->F:J

    .line 40
    .line 41
    iget-object p1, p0, Ln/s;->s:Lq/i;

    .line 42
    .line 43
    iput-object p1, p0, Ln/s;->G:Lq/i;

    .line 44
    .line 45
    if-nez p1, :cond_0

    .line 46
    .line 47
    iget-object p1, p0, Ln/s;->t:Ln/O;

    .line 48
    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 p1, 0x0

    .line 54
    :goto_0
    iput-boolean p1, p0, Ln/s;->H:Z

    .line 55
    .line 56
    sget-object p1, Ln/s;->J:Ln/Z;

    .line 57
    .line 58
    iput-object p1, p0, Ln/s;->I:Ln/Z;

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 3

    .line 1
    iget-object v0, p0, Ln/s;->B:Lq0/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Ln/s;->t:Ln/O;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v1, p0, Ln/s;->s:Lq/i;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    new-instance v1, Lq/i;

    .line 15
    .line 16
    invoke-direct {v1}, Lq/i;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Ln/s;->s:Lq/i;

    .line 20
    .line 21
    :cond_1
    iget-object v1, p0, Ln/s;->z:Ln/E;

    .line 22
    .line 23
    iget-object v2, p0, Ln/s;->s:Lq/i;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ln/E;->z0(Lq/i;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Ln/s;->s:Lq/i;

    .line 29
    .line 30
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1}, Ln/O;->a(Lq/i;)Lq0/l;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, Lq0/m;->w0(Lq0/l;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Ln/s;->B:Lq0/l;

    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public final C(Lx0/i;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ln/s;->v:Lx0/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lx0/f;->a:I

    .line 6
    .line 7
    invoke-static {p1, v0}, Lx0/r;->d(Lx0/i;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Ln/s;->u:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v1, LA/K;

    .line 13
    .line 14
    const/16 v2, 0x12

    .line 15
    .line 16
    invoke-direct {v1, v2, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sget-object v2, Lx0/r;->a:[LJ1/d;

    .line 20
    .line 21
    sget-object v2, Lx0/h;->b:Lx0/s;

    .line 22
    .line 23
    new-instance v3, Lx0/a;

    .line 24
    .line 25
    invoke-direct {v3, v0, v1}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v2, v3}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-boolean v0, p0, Ln/s;->w:Z

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Ln/s;->z:Ln/E;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ln/E;->C(Lx0/i;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    sget-object v0, Lx0/p;->i:Lx0/s;

    .line 42
    .line 43
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 44
    .line 45
    invoke-virtual {p1, v0, v1}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void
.end method

.method public final L(LX/s;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LX/s;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ln/s;->A0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-boolean v0, p0, Ln/s;->w:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Ln/s;->z:Ln/E;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ln/E;->L(LX/s;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final N()V
    .locals 3

    .line 1
    iget-object v0, p0, Ln/s;->s:Lq/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Ln/s;->D:Lq/f;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v2, Lq/g;

    .line 10
    .line 11
    invoke-direct {v2, v1}, Lq/g;-><init>(Lq/f;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v2}, Lq/i;->b(Lq/h;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Ln/s;->D:Lq/f;

    .line 19
    .line 20
    iget-object v0, p0, Ln/s;->A:Lk0/C;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lk0/C;->N()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final R()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final W(Lk0/i;Lk0/j;J)V
    .locals 8

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    shr-long v1, p3, v0

    .line 4
    .line 5
    const/16 v3, 0x20

    .line 6
    .line 7
    shl-long/2addr v1, v3

    .line 8
    shl-long v4, p3, v3

    .line 9
    .line 10
    shr-long/2addr v4, v0

    .line 11
    const-wide v6, 0xffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    and-long/2addr v4, v6

    .line 17
    or-long v0, v1, v4

    .line 18
    .line 19
    shr-long v2, v0, v3

    .line 20
    .line 21
    long-to-int v2, v2

    .line 22
    int-to-float v2, v2

    .line 23
    and-long/2addr v0, v6

    .line 24
    long-to-int v0, v0

    .line 25
    int-to-float v0, v0

    .line 26
    invoke-static {v2, v0}, LY/d;->z(FF)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    iput-wide v0, p0, Ln/s;->F:J

    .line 31
    .line 32
    invoke-virtual {p0}, Ln/s;->A0()V

    .line 33
    .line 34
    .line 35
    iget-boolean v0, p0, Ln/s;->w:Z

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    sget-object v0, Lk0/j;->e:Lk0/j;

    .line 41
    .line 42
    if-ne p2, v0, :cond_1

    .line 43
    .line 44
    iget v0, p1, Lk0/i;->c:I

    .line 45
    .line 46
    const/4 v2, 0x4

    .line 47
    invoke-static {v0, v2}, Lk0/q;->d(II)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v4, 0x3

    .line 53
    if-eqz v2, :cond_0

    .line 54
    .line 55
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v2, Ln/g;

    .line 60
    .line 61
    invoke-direct {v2, p0, v1}, Ln/g;-><init>(Ln/s;Lv1/d;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v0, v1, v3, v2, v4}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const/4 v2, 0x5

    .line 69
    invoke-static {v0, v2}, Lk0/q;->d(II)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_1

    .line 74
    .line 75
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v2, Ln/h;

    .line 80
    .line 81
    invoke-direct {v2, p0, v1}, Ln/h;-><init>(Ln/s;Lv1/d;)V

    .line 82
    .line 83
    .line 84
    invoke-static {v0, v1, v3, v2, v4}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 85
    .line 86
    .line 87
    :cond_1
    :goto_0
    iget-object v0, p0, Ln/s;->A:Lk0/C;

    .line 88
    .line 89
    if-nez v0, :cond_2

    .line 90
    .line 91
    new-instance v0, Ln/i;

    .line 92
    .line 93
    invoke-direct {v0, p0, v1}, Ln/i;-><init>(Ln/s;Lv1/d;)V

    .line 94
    .line 95
    .line 96
    sget-object v2, Lk0/w;->a:Lk0/i;

    .line 97
    .line 98
    new-instance v2, Lk0/C;

    .line 99
    .line 100
    invoke-direct {v2, v1, v1, v1, v0}, Lk0/C;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v2}, Lq0/m;->w0(Lq0/l;)V

    .line 104
    .line 105
    .line 106
    iput-object v2, p0, Ln/s;->A:Lk0/C;

    .line 107
    .line 108
    :cond_2
    iget-object v0, p0, Ln/s;->A:Lk0/C;

    .line 109
    .line 110
    if-eqz v0, :cond_3

    .line 111
    .line 112
    invoke-virtual {v0, p1, p2, p3, p4}, Lk0/C;->W(Lk0/i;Lk0/j;J)V

    .line 113
    .line 114
    .line 115
    :cond_3
    return-void
.end method

.method public final l0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final n(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final o0()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ln/s;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ln/s;->A0()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-boolean v0, p0, Ln/s;->w:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Ln/s;->y:Ln/A;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lq0/m;->w0(Lq0/l;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Ln/s;->z:Ln/E;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lq0/m;->w0(Lq0/l;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final p0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ln/s;->z0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ln/s;->G:Lq/i;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object v1, p0, Ln/s;->s:Lq/i;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Ln/s;->B:Lq0/l;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lq0/m;->x0(Lq0/l;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iput-object v1, p0, Ln/s;->B:Lq0/l;

    .line 19
    .line 20
    return-void
.end method

.method public final r(Landroid/view/KeyEvent;)Z
    .locals 12

    .line 1
    invoke-virtual {p0}, Ln/s;->A0()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Ln/s;->w:Z

    .line 5
    .line 6
    iget-object v1, p0, Ln/s;->E:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    const/16 v3, 0xa0

    .line 10
    .line 11
    const/16 v4, 0x42

    .line 12
    .line 13
    const/16 v5, 0x17

    .line 14
    .line 15
    const/16 v6, 0x20

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x1

    .line 19
    const/4 v9, 0x0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    sget v0, Ln/t;->b:I

    .line 23
    .line 24
    invoke-static {p1}, Li0/c;->A(Landroid/view/KeyEvent;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v10, 0x2

    .line 29
    invoke-static {v0, v10}, LY/h;->o(II)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-static {p1}, Li0/c;->u(Landroid/view/KeyEvent;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v10

    .line 39
    shr-long/2addr v10, v6

    .line 40
    long-to-int v0, v10

    .line 41
    if-eq v0, v5, :cond_0

    .line 42
    .line 43
    if-eq v0, v4, :cond_0

    .line 44
    .line 45
    if-eq v0, v3, :cond_0

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-static {v0}, LY/d;->u(I)J

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    new-instance v0, Li0/a;

    .line 57
    .line 58
    invoke-direct {v0, v3, v4}, Li0/a;-><init>(J)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_5

    .line 66
    .line 67
    new-instance v0, Lq/k;

    .line 68
    .line 69
    iget-wide v3, p0, Ln/s;->F:J

    .line 70
    .line 71
    invoke-direct {v0, v3, v4}, Lq/k;-><init>(J)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    invoke-static {p1}, LY/d;->u(I)J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    new-instance p1, Li0/a;

    .line 83
    .line 84
    invoke-direct {p1, v3, v4}, Li0/a;-><init>(J)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Ln/s;->s:Lq/i;

    .line 91
    .line 92
    if-eqz p1, :cond_1

    .line 93
    .line 94
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    new-instance v1, Ln/e;

    .line 99
    .line 100
    invoke-direct {v1, p0, v0, v9}, Ln/e;-><init>(Ln/s;Lq/k;Lv1/d;)V

    .line 101
    .line 102
    .line 103
    invoke-static {p1, v9, v7, v1, v2}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 104
    .line 105
    .line 106
    :cond_1
    :goto_0
    move v7, v8

    .line 107
    goto :goto_2

    .line 108
    :cond_2
    :goto_1
    iget-boolean v0, p0, Ln/s;->w:Z

    .line 109
    .line 110
    if-eqz v0, :cond_5

    .line 111
    .line 112
    sget v0, Ln/t;->b:I

    .line 113
    .line 114
    invoke-static {p1}, Li0/c;->A(Landroid/view/KeyEvent;)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    invoke-static {v0, v8}, LY/h;->o(II)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_5

    .line 123
    .line 124
    invoke-static {p1}, Li0/c;->u(Landroid/view/KeyEvent;)J

    .line 125
    .line 126
    .line 127
    move-result-wide v10

    .line 128
    shr-long/2addr v10, v6

    .line 129
    long-to-int v0, v10

    .line 130
    if-eq v0, v5, :cond_3

    .line 131
    .line 132
    if-eq v0, v4, :cond_3

    .line 133
    .line 134
    if-eq v0, v3, :cond_3

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    invoke-static {p1}, LY/d;->u(I)J

    .line 142
    .line 143
    .line 144
    move-result-wide v3

    .line 145
    new-instance p1, Li0/a;

    .line 146
    .line 147
    invoke-direct {p1, v3, v4}, Li0/a;-><init>(J)V

    .line 148
    .line 149
    .line 150
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, Lq/k;

    .line 155
    .line 156
    if-eqz p1, :cond_4

    .line 157
    .line 158
    iget-object v0, p0, Ln/s;->s:Lq/i;

    .line 159
    .line 160
    if-eqz v0, :cond_4

    .line 161
    .line 162
    invoke-virtual {p0}, LS/p;->k0()LM1/w;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    new-instance v1, Ln/f;

    .line 167
    .line 168
    invoke-direct {v1, p0, p1, v9}, Ln/f;-><init>(Ln/s;Lq/k;Lv1/d;)V

    .line 169
    .line 170
    .line 171
    invoke-static {v0, v9, v7, v1, v2}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 172
    .line 173
    .line 174
    :cond_4
    iget-object p1, p0, Ln/s;->x:Lkotlin/jvm/functions/Function0;

    .line 175
    .line 176
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_5
    :goto_2
    return v7
.end method

.method public final t()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ln/s;->I:Ln/Z;

    .line 2
    .line 3
    return-object v0
.end method

.method public final z0()V
    .locals 5

    .line 1
    iget-object v0, p0, Ln/s;->s:Lq/i;

    .line 2
    .line 3
    iget-object v1, p0, Ln/s;->E:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v2, p0, Ln/s;->C:Lq/k;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    new-instance v3, Lq/j;

    .line 12
    .line 13
    invoke-direct {v3, v2}, Lq/j;-><init>(Lq/k;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v3}, Lq/i;->b(Lq/h;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v2, p0, Ln/s;->D:Lq/f;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    new-instance v3, Lq/g;

    .line 24
    .line 25
    invoke-direct {v3, v2}, Lq/g;-><init>(Lq/f;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v3}, Lq/i;->b(Lq/h;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ljava/lang/Iterable;

    .line 36
    .line 37
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Lq/k;

    .line 52
    .line 53
    new-instance v4, Lq/j;

    .line 54
    .line 55
    invoke-direct {v4, v3}, Lq/j;-><init>(Lq/k;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v4}, Lq/i;->b(Lq/h;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v0, 0x0

    .line 63
    iput-object v0, p0, Ln/s;->C:Lq/k;

    .line 64
    .line 65
    iput-object v0, p0, Ln/s;->D:Lq/f;

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    .line 68
    .line 69
    .line 70
    return-void
.end method
