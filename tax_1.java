        Scanner input = new Scanner(System.in);
        int sal = input.nextInt();
        int bTax;
        int cess;
        int tTax;
        int netTake;

        if (sal<300000) {
        bTax=0;
        cess=0;



        } else if (sal < 700000){
            

            bTax = (5*sal)/100;
            cess = (4*bTax)/100;

        }
         else if (sal < 1200000 ){
           bTax = (10*sal)/100;
            cess = (4*bTax)/100;
        }
         else {
           bTax = (15*sal)/100;
            cess = (4*bTax)/100;
        }
 
        tTax = bTax+cess;

        System.out.print("Base Tax       : Rs ");
        System.out.println(bTax);
        System.out.print("Cess (4%)       : Rs ");
        System.out.println(cess);
        System.out.print("Total Tax       : Rs ");
        System.out.println(tTax);
        System.out.print("Net Take-Home       : Rs ");
        System.out.println(sal - tTax);
