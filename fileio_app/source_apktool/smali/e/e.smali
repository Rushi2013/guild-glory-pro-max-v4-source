.class public final synthetic Le/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/s;


# instance fields
.field public final synthetic d:Le/k;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Le/c;

.field public final synthetic g:Lf/a;


# direct methods
.method public synthetic constructor <init>(Le/k;Ljava/lang/String;Le/c;Lf/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le/e;->d:Le/k;

    iput-object p2, p0, Le/e;->e:Ljava/lang/String;

    iput-object p3, p0, Le/e;->f:Le/c;

    iput-object p4, p0, Le/e;->g:Lf/a;

    return-void
.end method


# virtual methods
.method public final b(Landroidx/lifecycle/u;Landroidx/lifecycle/n;)V
    .locals 5

    .line 1
    iget-object p1, p0, Le/e;->d:Le/k;

    .line 2
    .line 3
    const-string v0, "this$0"

    .line 4
    .line 5
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Le/e;->e:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p0, Le/e;->f:Le/c;

    .line 11
    .line 12
    const-string v2, "$callback"

    .line 13
    .line 14
    invoke-static {v1, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Le/e;->g:Lf/a;

    .line 18
    .line 19
    const-string v3, "$contract"

    .line 20
    .line 21
    invoke-static {v2, v3}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget-object v3, Landroidx/lifecycle/n;->ON_START:Landroidx/lifecycle/n;

    .line 25
    .line 26
    iget-object v4, p1, Le/k;->e:Ljava/util/LinkedHashMap;

    .line 27
    .line 28
    if-ne v3, p2, :cond_1

    .line 29
    .line 30
    new-instance p2, Le/f;

    .line 31
    .line 32
    invoke-direct {p2, v2, v1}, Le/f;-><init>(Lf/a;Le/c;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v4, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    iget-object p2, p1, Le/k;->f:Ljava/util/LinkedHashMap;

    .line 39
    .line 40
    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-interface {p2, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-object p2, v1

    .line 54
    check-cast p2, LQ/h;

    .line 55
    .line 56
    invoke-virtual {p2, v3}, LQ/h;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    iget-object p1, p1, Le/k;->g:Landroid/os/Bundle;

    .line 60
    .line 61
    invoke-static {v0, p1}, Li0/c;->v(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, Le/b;

    .line 66
    .line 67
    if-eqz p2, :cond_3

    .line 68
    .line 69
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget p1, p2, Le/b;->d:I

    .line 73
    .line 74
    iget-object p2, p2, Le/b;->e:Landroid/content/Intent;

    .line 75
    .line 76
    invoke-virtual {v2, p2, p1}, Lf/a;->c(Landroid/content/Intent;I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast v1, LQ/h;

    .line 81
    .line 82
    invoke-virtual {v1, p1}, LQ/h;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    sget-object v1, Landroidx/lifecycle/n;->ON_STOP:Landroidx/lifecycle/n;

    .line 87
    .line 88
    if-ne v1, p2, :cond_2

    .line 89
    .line 90
    invoke-interface {v4, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    sget-object v1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    .line 95
    .line 96
    if-ne v1, p2, :cond_3

    .line 97
    .line 98
    invoke-virtual {p1, v0}, Le/k;->d(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :cond_3
    :goto_0
    return-void
.end method
