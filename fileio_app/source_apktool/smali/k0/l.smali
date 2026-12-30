.class public final Lk0/l;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LD1/t;


# direct methods
.method public synthetic constructor <init>(LD1/t;I)V
    .locals 0

    .line 1
    iput p2, p0, Lk0/l;->e:I

    iput-object p1, p0, Lk0/l;->f:LD1/t;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lk0/l;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lq0/p0;

    .line 7
    .line 8
    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"

    .line 9
    .line 10
    invoke-static {p1, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    check-cast p1, Lt/N;

    .line 14
    .line 15
    iget-object p1, p1, Lt/N;->q:Lt/A;

    .line 16
    .line 17
    iget-object v0, p0, Lk0/l;->f:LD1/t;

    .line 18
    .line 19
    iget-object v1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Ljava/util/List;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    filled-new-array {p1}, [Lt/A;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1}, Ls1/m;->I([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :goto_0
    iput-object v1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 38
    .line 39
    sget-object p1, Lq0/o0;->e:Lq0/o0;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_0
    check-cast p1, Lk0/m;

    .line 43
    .line 44
    iget-boolean v0, p1, Lk0/m;->q:Z

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iget-boolean v0, p1, Lk0/m;->r:Z

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    iget-object v0, p0, Lk0/l;->f:LD1/t;

    .line 53
    .line 54
    iput-object p1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 55
    .line 56
    :cond_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 57
    .line 58
    return-object p1

    .line 59
    :pswitch_1
    check-cast p1, Lk0/m;

    .line 60
    .line 61
    sget-object v0, Lq0/o0;->d:Lq0/o0;

    .line 62
    .line 63
    iget-boolean v1, p1, Lk0/m;->r:Z

    .line 64
    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    iget-object v1, p0, Lk0/l;->f:LD1/t;

    .line 68
    .line 69
    iput-object p1, v1, LD1/t;->d:Ljava/lang/Object;

    .line 70
    .line 71
    iget-boolean p1, p1, Lk0/m;->q:Z

    .line 72
    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    sget-object v0, Lq0/o0;->e:Lq0/o0;

    .line 76
    .line 77
    :cond_2
    return-object v0

    .line 78
    :pswitch_2
    check-cast p1, Lk0/m;

    .line 79
    .line 80
    iget-object v0, p0, Lk0/l;->f:LD1/t;

    .line 81
    .line 82
    iget-object v1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 83
    .line 84
    if-nez v1, :cond_3

    .line 85
    .line 86
    iget-boolean v2, p1, Lk0/m;->r:Z

    .line 87
    .line 88
    if-eqz v2, :cond_3

    .line 89
    .line 90
    iput-object p1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    if-eqz v1, :cond_4

    .line 94
    .line 95
    iget-boolean v1, p1, Lk0/m;->q:Z

    .line 96
    .line 97
    if-eqz v1, :cond_4

    .line 98
    .line 99
    iget-boolean v1, p1, Lk0/m;->r:Z

    .line 100
    .line 101
    if-eqz v1, :cond_4

    .line 102
    .line 103
    iput-object p1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 104
    .line 105
    :cond_4
    :goto_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 106
    .line 107
    return-object p1

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
