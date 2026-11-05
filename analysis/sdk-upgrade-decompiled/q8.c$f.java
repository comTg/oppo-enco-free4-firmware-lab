package q8;
public final class c$f extends q8.c$a {
    public final synthetic q8.c b;

    public c$f(q8.c p1)
    {
        this.b = p1;
        super("UpdateState");
        return;
    }

    public final void a()
    {
        return;
    }

    public final void b()
    {
        return;
    }

    public final boolean c(android.os.Message p10)
    {
        q8.c v0 = this.b;
        q8.c.h(v0, p10, this);
        q8.d v1_2 = p10.what;
        q8.c$b v2 = v0.h;
        if (v1_2 == 33542) {
            int v10_2 = ((o8.a) p10.obj);
            if (q8.c.j(v0, v10_2, 33554440)) {
                int v10_3 = v10_2.d;
                if (v10_3.length == 1) {
                    int v10_4 = v10_3[0];
                    I8.a.c("UpgradeStateMachine", new q8.d(v10_4, 0));
                    v0.e(16777225, v10_4);
                    v0.g(v2);
                    return 1;
                } else {
                    I8.a.f("UpgradeStateMachine", "The length of commit cfm data is not valid");
                    v0.e(16777225, 2);
                    v0.g(v2);
                    return 1;
                }
            } else {
                I8.a.l("UpgradeStateMachine", "Receive CMD_UPGRADE_COMMIT_CFM twice!!");
                return 1;
            }
        } else {
            if (v1_2 == 16777224) {
                if (v0.n != 1) {
                    q8.c.l(v0, 774, q8.c.y, 33554440);
                    return 1;
                } else {
                    I8.a.a("UpgradeStateMachine", "Background upgrade, just finish upgrading.");
                    v0.e(16777225, 0);
                    v0.g(v2);
                    return 1;
                }
            } else {
                switch (v1_2) {
                    case 33554433:
                    case 33554434:
                    case 33554435:
                    case 33554436:
                    case 33554437:
                    case 33554438:
                    case 33554439:
                    case 33554440:
                        v0.e(16777225, 5);
                        v0.g(v2);
                        return 1;
                    default:
                        return 0;
                }
            }
        }
    }
}
