.class public final Lw0/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LG/j0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    sget-object v1, LG/W;->i:LG/W;

    .line 7
    .line 8
    invoke-static {v0, v1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lw0/k;->a:LG/j0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Lx0/n;Lv1/i;Ljava/util/function/Consumer;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Lx0/n;",
            "Lv1/i;",
            "Ljava/util/function/Consumer<",
            "Landroid/view/ScrollCaptureTarget;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    new-instance v2, LI/d;

    .line 4
    .line 5
    const/16 v3, 0x10

    .line 6
    .line 7
    new-array v3, v3, [Lw0/l;

    .line 8
    .line 9
    invoke-direct {v2, v3}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2}, Lx0/n;->a()Lx0/m;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    new-instance v3, Lw0/j;

    .line 17
    .line 18
    invoke-direct {v3, v2}, Lw0/j;-><init>(LI/d;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p2, v1, v3}, LY/f;->E(Lx0/m;ILw0/j;)V

    .line 22
    .line 23
    .line 24
    const/4 p2, 0x2

    .line 25
    new-array p2, p2, [Lkotlin/jvm/functions/Function1;

    .line 26
    .line 27
    sget-object v3, Lw0/d;->g:Lw0/d;

    .line 28
    .line 29
    aput-object v3, p2, v1

    .line 30
    .line 31
    sget-object v1, Lw0/d;->h:Lw0/d;

    .line 32
    .line 33
    aput-object v1, p2, v0

    .line 34
    .line 35
    new-instance v1, Lu1/a;

    .line 36
    .line 37
    invoke-direct {v1, p2}, Lu1/a;-><init>([Lkotlin/jvm/functions/Function1;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v1}, LI/d;->p(Ljava/util/Comparator;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, LI/d;->k()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_0

    .line 48
    .line 49
    const/4 p2, 0x0

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget p2, v2, LI/d;->f:I

    .line 52
    .line 53
    sub-int/2addr p2, v0

    .line 54
    iget-object v1, v2, LI/d;->d:[Ljava/lang/Object;

    .line 55
    .line 56
    aget-object p2, v1, p2

    .line 57
    .line 58
    :goto_0
    check-cast p2, Lw0/l;

    .line 59
    .line 60
    if-nez p2, :cond_1

    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    invoke-static {p3}, LM1/x;->a(Lv1/i;)LR1/d;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    new-instance v1, Lw0/f;

    .line 68
    .line 69
    iget-object v2, p2, Lw0/l;->a:Lx0/m;

    .line 70
    .line 71
    iget-object v3, p2, Lw0/l;->c:LL0/i;

    .line 72
    .line 73
    invoke-direct {v1, v2, v3, p3, p0}, Lw0/f;-><init>(Lx0/m;LL0/i;LR1/d;Lw0/k;)V

    .line 74
    .line 75
    .line 76
    iget-object p2, p2, Lw0/l;->d:Lq0/Z;

    .line 77
    .line 78
    invoke-static {p2}, Lo0/S;->g(Lo0/p;)Lo0/p;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    invoke-interface {p3, p2, v0}, Lo0/p;->W(Lo0/p;Z)LY/e;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    iget p3, v3, LL0/i;->a:I

    .line 87
    .line 88
    iget v0, v3, LL0/i;->b:I

    .line 89
    .line 90
    invoke-static {p3, v0}, La/a;->d(II)J

    .line 91
    .line 92
    .line 93
    move-result-wide v4

    .line 94
    iget p3, p2, LY/e;->a:F

    .line 95
    .line 96
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    .line 97
    .line 98
    .line 99
    move-result p3

    .line 100
    iget v0, p2, LY/e;->b:F

    .line 101
    .line 102
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iget v2, p2, LY/e;->c:F

    .line 107
    .line 108
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    iget p2, p2, LY/e;->d:F

    .line 113
    .line 114
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    new-instance v6, Landroid/graphics/Rect;

    .line 119
    .line 120
    invoke-direct {v6, p3, v0, v2, p2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 121
    .line 122
    .line 123
    new-instance p2, Landroid/graphics/Point;

    .line 124
    .line 125
    const/16 p3, 0x20

    .line 126
    .line 127
    shr-long v7, v4, p3

    .line 128
    .line 129
    long-to-int p3, v7

    .line 130
    const-wide v7, 0xffffffffL

    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    and-long/2addr v4, v7

    .line 136
    long-to-int v0, v4

    .line 137
    invoke-direct {p2, p3, v0}, Landroid/graphics/Point;-><init>(II)V

    .line 138
    .line 139
    .line 140
    invoke-static {p1, v6, p2, v1}, LA0/n;->d(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Point;Landroid/view/ScrollCaptureCallback;)Landroid/view/ScrollCaptureTarget;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-static {v3}, LZ/J;->y(LL0/i;)Landroid/graphics/Rect;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    invoke-static {p1, p2}, LA0/n;->q(Landroid/view/ScrollCaptureTarget;Landroid/graphics/Rect;)V

    .line 149
    .line 150
    .line 151
    invoke-interface {p4, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method
