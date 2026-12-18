
        Scanner input = new Scanner(System.in);

String date = input.nextLine();

String[] parts = date.split("-");

int day = Integer.parseInt(parts[0]);
int month = Integer.parseInt(parts[1]);
int year = Integer.parseInt(parts[2]);

  int days = 0;


if (month == 1 || month == 3 || month == 5 || month == 7 ||
month == 8 || month == 10 || month == 12) {
    days = 31;
} 
else if (month == 4 || month == 6 || month == 9 || month == 11) {
days = 30;
} 
else if (month == 2) {

    if (year % 4 == 0 ) {
        days = 29;
    } 
else {
    days = 28;
    }
}

if (day < days) {
day = day + 1;
} else {
    day = 1;
    month = month + 1;

    if (month > 12) {
    month = 1;
    year = year + 1;
    }
}


System.out.print("Next Date: ");
System.out.print(day);
System.out.print("-");
System.out.print(month);
System.out.print("-");
System.out.println(year);


