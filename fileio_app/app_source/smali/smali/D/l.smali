.class public final LD/l;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p2, p0, LD/l;->e:I

    iput-object p1, p0, LD/l;->f:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 2
    .line 3
    iget-object v1, p0, LD/l;->f:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, LD/l;->e:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lx0/i;

    .line 11
    .line 12
    sget-object v2, Lx0/r;->a:[LJ1/d;

    .line 13
    .line 14
    sget-object v2, Lx0/p;->a:Lx0/s;

    .line 15
    .line 16
    invoke-static {v1}, LY/f;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1, v2, v1}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :pswitch_0
    check-cast p1, Lx0/i;

    .line 25
    .line 26
    sget-object v2, Lx0/r;->a:[LJ1/d;

    .line 27
    .line 28
    sget-object v2, Lx0/p;->a:Lx0/s;

    .line 29
    .line 30
    invoke-static {v1}, LY/f;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p1, v2, v1}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    const/4 v1, 0x5

    .line 38
    invoke-static {p1, v1}, Lx0/r;->d(Lx0/i;I)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :pswitch_1
    check-cast p1, Lx0/i;

    .line 43
    .line 44
    sget-object v2, Lx0/r;->a:[LJ1/d;

    .line 45
    .line 46
    sget-object v2, Lx0/p;->d:Lx0/s;

    .line 47
    .line 48
    sget-object v3, Lx0/r;->a:[LJ1/d;

    .line 49
    .line 50
    const/4 v4, 0x2

    .line 51
    aget-object v3, v3, v4

    .line 52
    .line 53
    invoke-virtual {v2, p1, v1}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
