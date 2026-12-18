          Scanner input = new Scanner(System.in);
          
          char zone = input.next().charAt(0);
          int weight = input.nextInt();
          String hazardous = input.next();
          String priority = input.next();
          
          double rate = 0;
          double base;
          double heavyFee = 0;
          double hazardFee = 0;
          double total;
          
          if (zone == 'N') {
              rate = 12;
          } else if (zone == 'S') {
              rate = 15;
          } else if (zone == 'E') {
              rate = 18;
          } else if (zone == 'W') {
              rate = 14;
          }
          
          base = weight * rate;
          
          
          if (weight > 50) {
              heavyFee = (10 * base) / 100;
          }
          
          
          if (hazardous.equalsIgnoreCase("Yes")) {
              hazardFee = 500;
          }
          
          
          total = base + heavyFee + hazardFee;
          
          
          if (priority.equalsIgnoreCase("Yes")) {
              total = total * 1.25;
          }
          
          
          System.out.print("Zone Base Charge  : Rs ");
          System.out.println(base);
          System.out.print("Heavy Fee (10%)   : Rs ");
          System.out.println(heavyFee);
          System.out.print("Hazard Escort Fee : Rs ");
          System.out.println(hazardFee);
          System.out.print("Priority Total    : Rs ");
          System.out.println(total);



