.class public final Lq0/c;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/w;
.implements Lq0/o;
.implements Lq0/m0;
.implements Lq0/k0;
.implements Lp0/e;
.implements Lp0/g;
.implements Lq0/i0;
.implements Lq0/v;
.implements Lq0/p;
.implements LX/c;
.implements LX/n;
.implements LX/q;
.implements Lq0/g0;
.implements LW/a;


# instance fields
.field public q:LS/o;

.field public r:Lp0/a;

.field public s:Ljava/util/HashSet;


# virtual methods
.method public final C(Lx0/i;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    .line 9
    .line 10
    new-instance v1, Lx0/i;

    .line 11
    .line 12
    invoke-direct {v1}, Lx0/i;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-boolean v2, v0, Landroidx/compose/ui/semantics/AppendedSemanticsElement;->a:Z

    .line 16
    .line 17
    iput-boolean v2, v1, Lx0/i;->e:Z

    .line 18
    .line 19
    iget-object v0, v0, Landroidx/compose/ui/semantics/AppendedSemanticsElement;->b:Lkotlin/jvm/functions/Function1;

    .line 20
    .line 21
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration"

    .line 25
    .line 26
    invoke-static {p1, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-boolean v0, v1, Lx0/i;->e:Z

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iput-boolean v2, p1, Lx0/i;->e:Z

    .line 35
    .line 36
    :cond_0
    iget-boolean v0, v1, Lx0/i;->f:Z

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    iput-boolean v2, p1, Lx0/i;->f:Z

    .line 41
    .line 42
    :cond_1
    iget-object v0, v1, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_6

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Ljava/util/Map$Entry;

    .line 63
    .line 64
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    check-cast v2, Lx0/s;

    .line 69
    .line 70
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iget-object v3, p1, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 75
    .line 76
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_3

    .line 81
    .line 82
    invoke-interface {v3, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    instance-of v4, v1, Lx0/a;

    .line 87
    .line 88
    if-eqz v4, :cond_2

    .line 89
    .line 90
    invoke-virtual {v3, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"

    .line 95
    .line 96
    invoke-static {v4, v5}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    check-cast v4, Lx0/a;

    .line 100
    .line 101
    new-instance v5, Lx0/a;

    .line 102
    .line 103
    iget-object v6, v4, Lx0/a;->a:Ljava/lang/String;

    .line 104
    .line 105
    if-nez v6, :cond_4

    .line 106
    .line 107
    move-object v6, v1

    .line 108
    check-cast v6, Lx0/a;

    .line 109
    .line 110
    iget-object v6, v6, Lx0/a;->a:Ljava/lang/String;

    .line 111
    .line 112
    :cond_4
    iget-object v4, v4, Lx0/a;->b:Lr1/c;

    .line 113
    .line 114
    if-nez v4, :cond_5

    .line 115
    .line 116
    check-cast v1, Lx0/a;

    .line 117
    .line 118
    iget-object v4, v1, Lx0/a;->b:Lr1/c;

    .line 119
    .line 120
    :cond_5
    invoke-direct {v5, v6, v4}, Lx0/a;-><init>(Ljava/lang/String;Lr1/c;)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v3, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_6
    return-void
.end method

.method public final J()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LS/p;->p:Z

    .line 2
    .line 3
    return v0
.end method

.method public final L(LX/s;)V
    .locals 0

    .line 1
    const-string p1, "onFocusEvent called on wrong node"

    .line 2
    .line 3
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    throw p1
.end method

.method public final N()V
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/lang/ClassCastException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final P(Lq0/Z;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier"

    .line 4
    .line 5
    invoke-static {p1, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p1, Lt/d;

    .line 9
    .line 10
    iget-boolean v0, p1, Lt/d;->a:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p1, Lt/d;->a:Z

    .line 16
    .line 17
    iget-object v0, p1, Lt/d;->b:Lv1/k;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lv1/k;->r(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    iput-object v0, p1, Lt/d;->b:Lv1/k;

    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final W(Lk0/i;Lk0/j;J)V
    .locals 0

    .line 1
    iget-object p1, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string p2, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 4
    .line 5
    invoke-static {p1, p2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Ljava/lang/ClassCastException;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public final Z(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p1, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier"

    .line 4
    .line 5
    invoke-static {p1, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p1, Ll/j;

    .line 9
    .line 10
    return-object p1
.end method

.method public final a(Lq0/N;Lo0/D;I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Lo0/q;

    .line 9
    .line 10
    invoke-interface {v0, p1, p2, p3}, Lo0/q;->a(Lq0/N;Lo0/D;I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final a0()V
    .locals 0

    .line 1
    invoke-static {p0}, Lq0/f;->m(Lq0/o;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b()LL0/b;
    .locals 1

    .line 1
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lq0/D;->t:LL0/b;

    .line 6
    .line 7
    return-object v0
.end method

.method public final c(Lq0/N;Lo0/D;I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Lo0/q;

    .line 9
    .line 10
    invoke-interface {v0, p1, p2, p3}, Lo0/q;->c(Lq0/N;Lo0/D;I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final c0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/lang/ClassCastException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final d(Lq0/N;Lo0/D;I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Lo0/q;

    .line 9
    .line 10
    invoke-interface {v0, p1, p2, p3}, Lo0/q;->d(Lq0/N;Lo0/D;I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final e(Lq0/F;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, LW/e;

    .line 9
    .line 10
    invoke-interface {v0, p1}, LW/e;->e(Lq0/F;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final f(Lq0/N;Lo0/D;I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Lo0/q;

    .line 9
    .line 10
    invoke-interface {v0, p1, p2, p3}, Lo0/q;->f(Lq0/N;Lo0/D;I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final g()J
    .locals 2

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    invoke-static {p0, v0}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v0, v0, Lo0/M;->f:J

    .line 8
    .line 9
    invoke-static {v0, v1}, Li0/c;->I(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final getLayoutDirection()LL0/k;
    .locals 1

    .line 1
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lq0/D;->u:LL0/k;

    .line 6
    .line 7
    return-object v0
.end method

.method public final h(Lo0/G;Lo0/D;J)Lo0/F;
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast v0, Lo0/q;

    .line 9
    .line 10
    invoke-interface {v0, p1, p2, p3, p4}, Lo0/q;->h(Lo0/G;Lo0/D;J)Lo0/F;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final h0(LX/k;)V
    .locals 0

    .line 1
    const-string p1, "applyFocusProperties called on wrong node"

    .line 2
    .line 3
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    throw p1
.end method

.method public final i(Lp0/h;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lq0/c;->s:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS/p;->d:LS/p;

    .line 7
    .line 8
    iget-boolean v1, v0, LS/p;->p:Z

    .line 9
    .line 10
    if-eqz v1, :cond_b

    .line 11
    .line 12
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 13
    .line 14
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :goto_0
    if-eqz v1, :cond_a

    .line 19
    .line 20
    iget-object v2, v1, Lq0/D;->y:LG/t;

    .line 21
    .line 22
    iget-object v2, v2, LG/t;->f:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v2, LS/p;

    .line 25
    .line 26
    iget v2, v2, LS/p;->g:I

    .line 27
    .line 28
    and-int/lit8 v2, v2, 0x20

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    if-eqz v2, :cond_8

    .line 32
    .line 33
    :goto_1
    if-eqz v0, :cond_8

    .line 34
    .line 35
    iget v2, v0, LS/p;->f:I

    .line 36
    .line 37
    and-int/lit8 v2, v2, 0x20

    .line 38
    .line 39
    if-eqz v2, :cond_7

    .line 40
    .line 41
    move-object v2, v0

    .line 42
    move-object v4, v3

    .line 43
    :goto_2
    if-eqz v2, :cond_7

    .line 44
    .line 45
    instance-of v5, v2, Lp0/e;

    .line 46
    .line 47
    if-eqz v5, :cond_0

    .line 48
    .line 49
    check-cast v2, Lp0/e;

    .line 50
    .line 51
    invoke-interface {v2}, Lp0/e;->l()LY/d;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {v5, p1}, LY/d;->N(Lp0/h;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_6

    .line 60
    .line 61
    invoke-interface {v2}, Lp0/e;->l()LY/d;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0, p1}, LY/d;->S(Lp0/h;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1

    .line 70
    :cond_0
    iget v5, v2, LS/p;->f:I

    .line 71
    .line 72
    and-int/lit8 v5, v5, 0x20

    .line 73
    .line 74
    if-eqz v5, :cond_6

    .line 75
    .line 76
    instance-of v5, v2, Lq0/m;

    .line 77
    .line 78
    if-eqz v5, :cond_6

    .line 79
    .line 80
    move-object v5, v2

    .line 81
    check-cast v5, Lq0/m;

    .line 82
    .line 83
    iget-object v5, v5, Lq0/m;->r:LS/p;

    .line 84
    .line 85
    const/4 v6, 0x0

    .line 86
    :goto_3
    const/4 v7, 0x1

    .line 87
    if-eqz v5, :cond_5

    .line 88
    .line 89
    iget v8, v5, LS/p;->f:I

    .line 90
    .line 91
    and-int/lit8 v8, v8, 0x20

    .line 92
    .line 93
    if-eqz v8, :cond_4

    .line 94
    .line 95
    add-int/lit8 v6, v6, 0x1

    .line 96
    .line 97
    if-ne v6, v7, :cond_1

    .line 98
    .line 99
    move-object v2, v5

    .line 100
    goto :goto_4

    .line 101
    :cond_1
    if-nez v4, :cond_2

    .line 102
    .line 103
    new-instance v4, LI/d;

    .line 104
    .line 105
    const/16 v7, 0x10

    .line 106
    .line 107
    new-array v7, v7, [LS/p;

    .line 108
    .line 109
    invoke-direct {v4, v7}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_2
    if-eqz v2, :cond_3

    .line 113
    .line 114
    invoke-virtual {v4, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    move-object v2, v3

    .line 118
    :cond_3
    invoke-virtual {v4, v5}, LI/d;->b(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    :cond_4
    :goto_4
    iget-object v5, v5, LS/p;->i:LS/p;

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_5
    if-ne v6, v7, :cond_6

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_6
    invoke-static {v4}, Lq0/f;->f(LI/d;)LS/p;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    goto :goto_2

    .line 132
    :cond_7
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_8
    invoke-virtual {v1}, Lq0/D;->s()Lq0/D;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    if-eqz v1, :cond_9

    .line 140
    .line 141
    iget-object v0, v1, Lq0/D;->y:LG/t;

    .line 142
    .line 143
    if-eqz v0, :cond_9

    .line 144
    .line 145
    iget-object v0, v0, LG/t;->e:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v0, Lq0/n0;

    .line 148
    .line 149
    goto/16 :goto_0

    .line 150
    .line 151
    :cond_9
    move-object v0, v3

    .line 152
    goto/16 :goto_0

    .line 153
    .line 154
    :cond_a
    iget-object p1, p1, Lp0/h;->a:LD1/j;

    .line 155
    .line 156
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    return-object p1

    .line 161
    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 162
    .line 163
    const-string v0, "visitAncestors called on an unattached node"

    .line 164
    .line 165
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw p1
.end method

.method public final l()LY/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/c;->r:Lp0/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lp0/b;->c:Lp0/b;

    .line 7
    .line 8
    :goto_0
    return-object v0
.end method

.method public final o0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lq0/c;->w0(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final p0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lq0/c;->x0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final w()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/lang/ClassCastException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final w0(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LS/p;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 6
    .line 7
    iget v1, p0, LS/p;->f:I

    .line 8
    .line 9
    and-int/lit8 v1, v1, 0x20

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    instance-of v1, v0, Lp0/c;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v1, Lq0/b;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, p0, v2}, Lq0/b;-><init>(Lq0/c;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lr0/w;

    .line 28
    .line 29
    iget-object v2, v2, Lr0/w;->s0:LI/d;

    .line 30
    .line 31
    invoke-virtual {v2, v1}, LI/d;->h(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_0

    .line 36
    .line 37
    invoke-virtual {v2, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    instance-of v1, v0, Lp0/f;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    move-object v1, v0

    .line 45
    check-cast v1, Lp0/f;

    .line 46
    .line 47
    iget-object v2, p0, Lq0/c;->r:Lp0/a;

    .line 48
    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    invoke-interface {v1}, Lp0/f;->getKey()Lp0/h;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v2, v3}, Lp0/a;->N(Lp0/h;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    iput-object v1, v2, Lp0/a;->c:Lp0/f;

    .line 62
    .line 63
    invoke-static {p0}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Lr0/w;

    .line 68
    .line 69
    invoke-virtual {v2}, Lr0/w;->getModifierLocalManager()Lp0/d;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v1}, Lp0/f;->getKey()Lp0/h;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iget-object v3, v2, Lp0/d;->b:LI/d;

    .line 78
    .line 79
    invoke-virtual {v3, p0}, LI/d;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    iget-object v3, v2, Lp0/d;->c:LI/d;

    .line 83
    .line 84
    invoke-virtual {v3, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Lp0/d;->a()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    new-instance v2, Lp0/a;

    .line 92
    .line 93
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-object v1, v2, Lp0/a;->c:Lp0/f;

    .line 97
    .line 98
    iput-object v2, p0, Lq0/c;->r:Lp0/a;

    .line 99
    .line 100
    invoke-static {p0}, Lq0/f;->d(Lq0/c;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_2

    .line 105
    .line 106
    invoke-static {p0}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Lr0/w;

    .line 111
    .line 112
    invoke-virtual {v2}, Lr0/w;->getModifierLocalManager()Lp0/d;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-interface {v1}, Lp0/f;->getKey()Lp0/h;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    iget-object v3, v2, Lp0/d;->b:LI/d;

    .line 121
    .line 122
    invoke-virtual {v3, p0}, LI/d;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iget-object v3, v2, Lp0/d;->c:LI/d;

    .line 126
    .line 127
    invoke-virtual {v3, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2}, Lp0/d;->a()V

    .line 131
    .line 132
    .line 133
    :cond_2
    :goto_0
    iget v1, p0, LS/p;->f:I

    .line 134
    .line 135
    and-int/lit8 v1, v1, 0x4

    .line 136
    .line 137
    const/4 v2, 0x2

    .line 138
    if-eqz v1, :cond_3

    .line 139
    .line 140
    if-nez p1, :cond_3

    .line 141
    .line 142
    invoke-static {p0, v2}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v1}, Lq0/Z;->O0()V

    .line 147
    .line 148
    .line 149
    :cond_3
    iget v1, p0, LS/p;->f:I

    .line 150
    .line 151
    and-int/2addr v1, v2

    .line 152
    if-eqz v1, :cond_5

    .line 153
    .line 154
    invoke-static {p0}, Lq0/f;->d(Lq0/c;)Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-eqz v1, :cond_4

    .line 159
    .line 160
    iget-object v1, p0, LS/p;->k:Lq0/Z;

    .line 161
    .line 162
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    move-object v3, v1

    .line 166
    check-cast v3, Lq0/y;

    .line 167
    .line 168
    invoke-virtual {v3, p0}, Lq0/y;->f1(Lq0/w;)V

    .line 169
    .line 170
    .line 171
    iget-object v1, v1, Lq0/Z;->G:Lq0/e0;

    .line 172
    .line 173
    if-eqz v1, :cond_4

    .line 174
    .line 175
    invoke-interface {v1}, Lq0/e0;->invalidate()V

    .line 176
    .line 177
    .line 178
    :cond_4
    if-nez p1, :cond_5

    .line 179
    .line 180
    invoke-static {p0, v2}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-virtual {p1}, Lq0/Z;->O0()V

    .line 185
    .line 186
    .line 187
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-virtual {p1}, Lq0/D;->A()V

    .line 192
    .line 193
    .line 194
    :cond_5
    instance-of p1, v0, Ls/p;

    .line 195
    .line 196
    if-eqz p1, :cond_6

    .line 197
    .line 198
    move-object p1, v0

    .line 199
    check-cast p1, Ls/p;

    .line 200
    .line 201
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    iget-object p1, p1, Ls/p;->a:Ls/u;

    .line 206
    .line 207
    iput-object v1, p1, Ls/u;->j:Lq0/D;

    .line 208
    .line 209
    :cond_6
    iget p1, p0, LS/p;->f:I

    .line 210
    .line 211
    and-int/lit16 p1, p1, 0x100

    .line 212
    .line 213
    if-eqz p1, :cond_7

    .line 214
    .line 215
    instance-of p1, v0, Lt/d;

    .line 216
    .line 217
    if-eqz p1, :cond_7

    .line 218
    .line 219
    invoke-static {p0}, Lq0/f;->d(Lq0/c;)Z

    .line 220
    .line 221
    .line 222
    move-result p1

    .line 223
    if-eqz p1, :cond_7

    .line 224
    .line 225
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-virtual {p1}, Lq0/D;->A()V

    .line 230
    .line 231
    .line 232
    :cond_7
    iget p1, p0, LS/p;->f:I

    .line 233
    .line 234
    and-int/lit8 p1, p1, 0x8

    .line 235
    .line 236
    if-eqz p1, :cond_8

    .line 237
    .line 238
    invoke-static {p0}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    check-cast p1, Lr0/w;

    .line 243
    .line 244
    invoke-virtual {p1}, Lr0/w;->B()V

    .line 245
    .line 246
    .line 247
    :cond_8
    return-void

    .line 248
    :cond_9
    const-string p1, "initializeModifier called on unattached node"

    .line 249
    .line 250
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    const/4 p1, 0x0

    .line 254
    throw p1
.end method

.method public final x(Lo0/p;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final x0()V
    .locals 5

    .line 1
    iget-boolean v0, p0, LS/p;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lq0/c;->q:LS/o;

    .line 6
    .line 7
    iget v1, p0, LS/p;->f:I

    .line 8
    .line 9
    and-int/lit8 v1, v1, 0x20

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    instance-of v1, v0, Lp0/f;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-static {p0}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lr0/w;

    .line 22
    .line 23
    invoke-virtual {v1}, Lr0/w;->getModifierLocalManager()Lp0/d;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    move-object v2, v0

    .line 28
    check-cast v2, Lp0/f;

    .line 29
    .line 30
    invoke-interface {v2}, Lp0/f;->getKey()Lp0/h;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v3, v1, Lp0/d;->d:LI/d;

    .line 35
    .line 36
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v3, v4}, LI/d;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object v3, v1, Lp0/d;->e:LI/d;

    .line 44
    .line 45
    invoke-virtual {v3, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Lp0/d;->a()V

    .line 49
    .line 50
    .line 51
    :cond_0
    instance-of v1, v0, Lp0/c;

    .line 52
    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    check-cast v0, Lp0/c;

    .line 56
    .line 57
    sget-object v1, Lq0/f;->a:Lq0/d;

    .line 58
    .line 59
    invoke-interface {v0, v1}, Lp0/c;->j(Lp0/g;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    iget v0, p0, LS/p;->f:I

    .line 63
    .line 64
    and-int/lit8 v0, v0, 0x8

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    invoke-static {p0}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Lr0/w;

    .line 73
    .line 74
    invoke-virtual {v0}, Lr0/w;->B()V

    .line 75
    .line 76
    .line 77
    :cond_2
    return-void

    .line 78
    :cond_3
    const-string v0, "unInitializeModifier called on unattached node"

    .line 79
    .line 80
    invoke-static {v0}, LY/h;->I(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    throw v0
.end method

.method public final y0()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LS/p;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lq0/c;->s:Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 8
    .line 9
    .line 10
    invoke-static {p0}, Lq0/f;->u(Lq0/l;)Lq0/f0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lr0/w;

    .line 15
    .line 16
    invoke-virtual {v0}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lq0/e;->f:Lq0/e;

    .line 21
    .line 22
    new-instance v2, Lq0/b;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-direct {v2, p0, v3}, Lq0/b;-><init>(Lq0/c;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p0, v1, v2}, Lq0/h0;->a(Lq0/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final z(J)V
    .locals 0

    .line 1
    return-void
.end method
