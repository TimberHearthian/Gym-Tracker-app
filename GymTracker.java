import java.util.Scanner;

public class GymTracker {

    //membership prices//
    private static final double BASIC_PRICE = 29.99;
    private static final double STANDARD_PRICE = 49.99;
    private static final double PREMIUM_PRICE = 79.99;
    private static final double ptsessionPrice = 25.00;
    private static final double lockerRentalPrice = 10.00;

    //global stats//
    private static double totalRevenue = 0.0;
    private static int totalMembers = 0;
    private static int totalVisits = 0;

    //plan counters//
    private static int basicCount = 0;
    private static int standardCount = 0;
    private static int premiumCount = 0;

    //duration counters//
    private static int oneToThreeMonths = 0;
    private static int fourToSixMonths = 0;
    private static int sevenToTwelveMonths = 0;


    //add on counters//
    private static int ptSessionAddOn = 0;
    private static int lockerRentalPerMonth = 0;

    //registration details//
    private static String lastMemberName = "";
    private static double totalPrice = 0.0;
    private static int lastMemberVisits = 0;
    private static boolean hasLastRegistration = false;
    private static String lastMemberPlan = "";
    private static int lastMemberDuration = 0;
    private static boolean lastMemberPT = false;
    private static int lastMemberPtSessions= 0;
    private static boolean lastMemberLocker = false;
    private static double lastMemberMonthlyAddOns = 0.0;
    private static double lastMemberSubtotal = 0.0;
    private static double lastMemberPlanPrice = 0.0;

    //saving previous stats for the cancel function
    private static double prevTotalRevenue = 0.0;
    private static int prevTotalMembers = 0;
    private static int prevBasicCount =0;
    private static int prevStandardCount =0;
    private static int prevPremiumCount =0;
    private static int prevOnetToThree =0;
    private static int prevFourToSix =0;
    private static int prevSevenToTwelve =0;
    private static int prevPtSessionAddOn =0;
    private static int prevLockerRental =0;
    private static int prevTotalVisits =0;





    //menu loop//
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int menuChoice = 0;

        while (menuChoice != 9) {
            //display main menu//
            displayMenu();

            //get users choice//
            System.out.println("Enter your choice please: ");
            //found hasNextInt researching how to make the invalid input not crash//
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid choice please enter a number! ");
                scanner.next(); //also found when tackling this issue//
                System.out.println("Enter your choice please: ");

            }
            menuChoice = scanner.nextInt();

            switch (menuChoice) {
                case 1:
                    viewMembershipPlans();
                    break;
                case 2:
                    registerMember(scanner);
                    break;
                case 3:
                    recordVisit();
                    break;
                case 4:
                    viewMemberSummary();
                    break;
                case 5:
                    compareMembership(scanner);
                    break;
                case 6:
                    simulatePromoOffer(scanner);
                    break;
                case 7:
                    modifyLastRegistration(scanner);
                    break;
                case 8:
                    cancelLastRegistration();
                    break;
                case 9:
                    System.out.println("Thank you for using " + "Gym Tracker. Bye!!!!!");
                    break;
                default:
                    System.out.println("Invalid choice. please try again");
                    break;

            }
        }
    }

    //view memberships menu option//
    public static void viewMembershipPlans() {
        System.out.println("MEMBERSHIP PLANS");
        System.out.println("----------------------------------------------------------------------------");
        System.out.println("Plan         Monthly Price        Includes");
        System.out.println("Basic........$" + String.format("%.2f", BASIC_PRICE) + "..............Gym floor access only");
        System.out.println("Standard.....$" + String.format("%.2f", STANDARD_PRICE) + "..............Gym floor + Group classes");
        System.out.println("Premium......$" + String.format("%.2f", PREMIUM_PRICE) + "..............Gym floor + Group classes +pool + sauna");
        System.out.println("----------------------------------------------------------------------------");
        System.out.println("ADD ONS ");
        System.out.println("----------------------------------------------------------------------------");
        System.out.println("Add On                Monthly Price ");
        System.out.println("Personal Trainer      $25.00 per session/month");
        System.out.println("Locker Rental         $10.00 per month");
        System.out.println("----------------------------------------------------------------------------");
    }


    public static void displayMenu() {
        System.out.println("\n GYM MEMBERSHIP TRACKER");
        System.out.println("----------------------------");
        System.out.println("1. View Membership Plans");
        System.out.println("2. Register New Member");
        System.out.println("3. Record a Gym Visit");
        System.out.println("4. View Member Summary");
        System.out.println("5. Compare Two Membership Plans");
        System.out.println("6. Simulate Promotional Offer");
        System.out.println("7. Modify Last registration");
        System.out.println("8. Cancel last Registration");
        System.out.println("9. EXIT");

    }


    // register member function
    public static void registerMember(Scanner scanner) {
        scanner.nextLine();
        System.out.println("Please enter your name ");
        String memberName = scanner.nextLine();

        //asking for plan type//
        String plan = getPlanInput(scanner);

        // asking for duration
        int duration = getDurationInput(scanner);

        //asking for extras//
        System.out.println("Would you like any extras? (personal trainer/locker) Y/N ");
        String extras = scanner.next();
        while (!extras.equalsIgnoreCase("Y") && !extras.equalsIgnoreCase("N")) {
            System.out.println("Invalid input, please Enter Y or N: ");
            extras = scanner.next();
        }

        int ptSessions = 0;
        String pt = "N";
        String locker = "N";

        if  (extras.equalsIgnoreCase("Y")) {

            // asking if they want personal trainer
            System.out.println("Would you like a personal trainer Y/N? ");
            pt = scanner.next();

            while (!pt.equalsIgnoreCase("Y") && !pt.equalsIgnoreCase("N")) {
                System.out.println("Invalid input, please Enter Y or N: ");
                pt = scanner.next();
            }
            if (pt.equalsIgnoreCase("Y")) {
                System.out.println("how many sessions per month? (1-4) ");
                ptSessions = scanner.nextInt();

                while (ptSessions < 1 || ptSessions > 4) {
                    System.out.println("Invalid must be between 1 and 4: ");
                    ptSessions = scanner.nextInt();
                }
            }

            // asking if they want to rent a locker
            System.out.println("would you like to rent a locker Y/N? ");
            locker = scanner.next();

            while (!locker.equalsIgnoreCase("Y") && !locker.equalsIgnoreCase("N")) {
                System.out.println("Invalid input, please enter Y or N: ");
                locker = scanner.next();
            }
            if (locker.equalsIgnoreCase("Y")) {
                System.out.println("Ok you now have a locker!!");
            }
        }


        prevTotalRevenue = totalRevenue;
        prevTotalMembers = totalMembers;
        prevBasicCount = basicCount;
        prevStandardCount = standardCount;
        prevPremiumCount = premiumCount;
        prevOnetToThree = oneToThreeMonths;
        prevFourToSix = fourToSixMonths;
        prevSevenToTwelve = sevenToTwelveMonths;
        prevPtSessionAddOn = ptSessionAddOn;
        prevLockerRental = lockerRentalPerMonth;
        prevTotalVisits = totalVisits;



        double planPrice = getPlanPrice(plan);


        double monthlyAddOns = 0.0;
        if (pt.equalsIgnoreCase("y")) {
            monthlyAddOns += ptSessions * ptsessionPrice;
        }
        if (locker.equalsIgnoreCase("y")) {
            monthlyAddOns += lockerRentalPrice;
        }


        lastMemberPlanPrice = planPrice;
        lastMemberMonthlyAddOns = monthlyAddOns;
        lastMemberSubtotal = (planPrice + monthlyAddOns) * duration;

        //saving info for later
        totalPrice = calculateCost(planPrice, duration,monthlyAddOns);
        lastMemberName = memberName;
        lastMemberPlan = plan;
        hasLastRegistration = true;
        lastMemberDuration = duration;
        lastMemberPT = pt.equalsIgnoreCase("Y");
        lastMemberPtSessions = ptSessions;
        lastMemberLocker = locker.equalsIgnoreCase("Y");
        lastMemberVisits = 0;

        //plan counters
        if (plan.equalsIgnoreCase("Basic")){
            basicCount++;
        } else if (plan.equalsIgnoreCase("Standard")){
            standardCount++;
        } else {
            premiumCount++;
        }

        //duration counters
        if (duration <= 3) {
            oneToThreeMonths++;
        }else if (duration <=6) {
            fourToSixMonths++;
        }else {
            sevenToTwelveMonths++;
        }

        //add on counters
        if (pt.equalsIgnoreCase("Y")) {
            ptSessionAddOn++;
        }
        if (locker.equalsIgnoreCase("y")){
            lockerRentalPerMonth++;
        }

        //updating the global stat counters
        totalMembers++;
        totalRevenue += totalPrice;

        receipt();
    }

    //recoding a visit for a registered member
    public static void recordVisit() {

        if (!hasLastRegistration) {
            System.out.println("No one has registered yet");
            return;
        }

        lastMemberVisits++;
        totalVisits++;

        System.out.print("Visit recorded for " + lastMemberName + ". Total Visits:" + lastMemberVisits);

    }

    //checking if a member has joined yet
    public static void viewMemberSummary() {
        if (!hasLastRegistration) {
            System.out.println("No one has registered yet");
            return;
        }

        double average = totalRevenue / totalMembers;

        System.out.println("===========================================================");
        System.out.println("          MEMBER SUMMARY");
        System.out.println("===========================================================");
        System.out.println("Name              :" + lastMemberName);
        System.out.println("Plan              :" + lastMemberPlan);
        System.out.println("Duration          :" + lastMemberDuration + " Months");
        System.out.println("Add Ons           :");
        displayAddOns();
        System.out.println("Total cost        : $" + String.format("%.2f", totalPrice));
        System.out.println("Number of Visits  :" + lastMemberVisits);
        System.out.println("===========================================================");
        System.out.println("           GYM STATISTICS ");
        System.out.println("Total Members Registered   : " + totalMembers);
        System.out.println("Total revenue              : $" + String.format("%.2f", totalRevenue));
        System.out.println("Total Visits               : " + totalVisits);
        System.out.println("Average Registration Value : $" + String.format("%.2f",average));
        System.out.println("===========================================================");
    }

    //making the compare membership function
    //asking for the first plan
    public static void compareMembership(Scanner scanner) {
        System.out.println("what is the first plan you'd like to compare? (basic/standard/premium");
        String plan1 = scanner.next();

        while (!plan1.equalsIgnoreCase("basic")
                && !plan1.equalsIgnoreCase("standard")
                && !plan1.equalsIgnoreCase("premium")) {
            System.out.println("Invalid plan :( please try another: ");
            plan1 = scanner.next();
        }

        //asking for the second plan
        System.out.println("what is the second plan you'd like to compare? (basic/standard/premium");
        String plan2 = scanner.next();

        while (!plan2.equalsIgnoreCase("basic")
                && !plan2.equalsIgnoreCase("standard")
                && !plan2.equalsIgnoreCase("premium")
                || plan2.equalsIgnoreCase(plan1)) {
            System.out.println("Invalid plan :( please try another: ");
            plan2 = scanner.next();
        }

        //asking for duration
        int duration = getDurationInput(scanner);


        //getting prices for each plan

        double price1 = getPlanPrice(plan1);
        double price2 = getPlanPrice(plan2);

        //calculating the cost for each
        double total1 = calculateCost(price1, duration, 0);
        double total2 = calculateCost(price2, duration, 0);

        //diplay the result
        System.out.println("========================================");
        System.out.println("           PLAN COMPARISON");
        System.out.println("========================================");
        System.out.println(plan1 + " $" + String.format("%.2f", total1));
        System.out.println(plan2 + " $" + String.format("%.2f", total2));
        System.out.println("========================================");

        //comparing which one is cheaper
        if (total1 < total2) {
            System.out.println(plan1 + " is cheaper");
        } else if (total2 < total1){
            System.out.println(plan2 + " is cheaper");
        } else {
            System.out.println("Both plans cost the same!!");
        }
        System.out.println("========================================");
    }

    //making the random promo offer
    public static void simulatePromoOffer(Scanner scanner) {
        scanner.nextLine();
        System.out.println("please enter your name: ");
        String memberName = scanner.nextLine();

        String plan = getPlanInput(scanner);
        int duration = getDurationInput(scanner);

        //add ons
        System.out.println("Would you like any extras? (personal trainer/locker) Y/N ");
        String extras = scanner.next();
        while (!extras.equalsIgnoreCase("Y") && !extras.equalsIgnoreCase("N")) {
            System.out.println("Invalid input, please Enter Y or N: ");
            extras = scanner.next();
        }

        int ptSessions = 0;
        String pt = "N";
        String locker = "N";

        if (extras.equalsIgnoreCase("Y")) {
            System.out.println("Would you like a personal trainer? Y/N ");
            pt = scanner.next();
            while (!pt.equalsIgnoreCase("Y") && !pt.equalsIgnoreCase("N")) {
                System.out.println("invalid input, please enter y or n: ");
                pt = scanner.next();
            }

            if (pt.equalsIgnoreCase("Y")) {
                System.out.println("how many sessions per month? (1-4): ");
                ptSessions = scanner.nextInt();
                while (ptSessions < 1 || ptSessions > 4) {
                    System.out.println("Invalid must be between 1 and 4: ");
                    ptSessions = scanner.nextInt();
                }
            }

            System.out.println("Would you like to rent a locker? Y/N: ");
            locker = scanner.next();
            while (!locker.equalsIgnoreCase("Y") && !locker.equalsIgnoreCase("N")) {
                System.out.println("invalid input, please enter Y or N: ");
                locker = scanner.next();
            }
        }


        prevTotalRevenue = totalRevenue;
        prevTotalMembers = totalMembers;
        prevBasicCount = basicCount;
        prevStandardCount = standardCount;
        prevPremiumCount = premiumCount;
        prevOnetToThree = oneToThreeMonths;
        prevFourToSix = fourToSixMonths;
        prevSevenToTwelve = sevenToTwelveMonths;
        prevPtSessionAddOn = ptSessionAddOn;
        prevLockerRental = lockerRentalPerMonth;
        prevTotalVisits = totalVisits;

        double planPrice = getPlanPrice(plan);

        double monthlyAddOns = 0.0;
        if (pt.equalsIgnoreCase("Y")) {
            monthlyAddOns += ptSessions * ptsessionPrice;
        }
        if (locker.equalsIgnoreCase("Y")) {
            monthlyAddOns += lockerRentalPrice;
        }

        //promo offer logic
        double subtotal = (planPrice + monthlyAddOns) * duration;
        double discountedSubtotal = subtotal;
        int offer = (int)(Math.random() * 3) + 1;

        if (offer == 1) {
            System.out.println("Offer: first month free!!!");
            if (duration >= 2 ) {
                discountedSubtotal = subtotal - planPrice;
            } else {
                System.out.println("Duration too short, no discount sorry :( ");
            }
        } else if (offer == 2) {
            System.out.println("Offer: 20% off total!!! ");
            discountedSubtotal = subtotal * 0.80;
        } else {
            System.out.println("+-------------------------------------------+");
            System.out.println("|PROMO OFFER: Free locker for 3 months!!!   |");
            System.out.println("+-------------------------------------------+");
            if (locker.equalsIgnoreCase("Y")) {
                discountedSubtotal = subtotal - (lockerRentalPrice * Math.min(3, duration));
            } else {
                System.out.println("No locker rental, no discount :(");
            }
        }

        //calculating the final price
        double gst = discountedSubtotal * 0.10;
        totalPrice = discountedSubtotal + gst;

        //save details + updating counters
        lastMemberPlanPrice = planPrice;
        lastMemberMonthlyAddOns = monthlyAddOns;
        lastMemberSubtotal = discountedSubtotal;
        lastMemberName = memberName;
        lastMemberPlan = plan;
        lastMemberDuration = duration;
        lastMemberPT = pt.equalsIgnoreCase("Y");
        lastMemberPtSessions = ptSessions;
        lastMemberLocker = locker.equalsIgnoreCase("Y");
        lastMemberVisits = 0;
        hasLastRegistration = true;

        if (plan.equalsIgnoreCase("Basic")) {
            basicCount++;
        } else if (plan.equalsIgnoreCase("standard")) {
            standardCount++;
        } else {
            premiumCount++;
        }

        if (duration <= 3) {
            oneToThreeMonths++;
        } else if (duration <= 6) {
            fourToSixMonths++;
        } else {
            sevenToTwelveMonths++;
        }

        if (pt.equalsIgnoreCase("Y")) {
            ptSessionAddOn++;
        }
        if (locker.equalsIgnoreCase("Y")) {
            lockerRentalPerMonth++;
        }

        totalMembers++;
        totalRevenue += totalPrice;

        receipt();
    }

    public static void modifyLastRegistration(Scanner scanner) {
        if (!hasLastRegistration) {
            System.out.println("No member registered yet!");
            return;
        }

        //showing the current details
        System.out.println("==================================");
        System.out.println("      CURRENT REGISTRATION");
        System.out.println("==================================");
        System.out.println("Name      :" + lastMemberName);
        System.out.println("Plan      :" + lastMemberPlan);
        System.out.println("Duration  :" + lastMemberDuration + " Months");
        System.out.println("Total     : $" + String.format("%.2f", totalPrice));
        System.out.println("==================================");

        //what the user wants to change
        System.out.println("What would you like to change?");
        System.out.println("1. Plan");
        System.out.println("2. Duration");
        System.out.println("3. Both");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number: ");
            scanner.next();
        }

        int modifyChoice = scanner.nextInt();

        while (modifyChoice < 1 || modifyChoice > 3) {
            System.out.println("Invalid Choice Please enter 1, 2 or 3: ");
            modifyChoice = scanner.nextInt();
        }

        //saving the old values
        String oldPlan = lastMemberPlan;
        int oldDuration = lastMemberDuration;
        double oldTotalPrice = totalPrice;

        String newPlan = lastMemberPlan;
        int newDuration = lastMemberDuration;

        //getting the new plan/duration
        if (modifyChoice == 1 || modifyChoice == 3) {
            newPlan =getPlanInput(scanner);
        }

        if (modifyChoice == 2 || modifyChoice == 3) {
            newDuration = getDurationInput(scanner);
        }

        // updating the counters
        if (oldPlan.equalsIgnoreCase("basic")) {
            basicCount--;
        } else if (oldPlan.equalsIgnoreCase("standard")) {
            standardCount--;
        } else {
            premiumCount--;
        }

        if (newPlan.equalsIgnoreCase("Basic")) {
            basicCount++;
        } else if (newPlan.equalsIgnoreCase("Standard")) {
            standardCount++;
        } else {
            premiumCount++;
        }

// update duration counters
        if (oldDuration <= 3) {
            oneToThreeMonths--;
        } else if (oldDuration <= 6) {
            fourToSixMonths--;
        } else {
            sevenToTwelveMonths--;
        }

        if (newDuration <= 3) {
            oneToThreeMonths++;
        } else if (newDuration <= 6) {
            fourToSixMonths++;
        } else {
            sevenToTwelveMonths++;
        }

        //recalculating the cost
        double newPlanPrice = getPlanPrice(newPlan);
        double newSubtotal = (newPlanPrice + lastMemberMonthlyAddOns) * newDuration;
        double newGst = newSubtotal * 0.10;
        double newTotalPrice = newSubtotal + newGst;

        //update revenue
        totalRevenue -= oldTotalPrice;
        totalRevenue += newTotalPrice;

        //update the saved details
        lastMemberPlan = newPlan;
        lastMemberDuration = newDuration;
        lastMemberPlanPrice = newPlanPrice;
        lastMemberSubtotal = newSubtotal;
        totalPrice = newTotalPrice;

        System.out.println("Registration updated successfully!!!");
        receipt();
    }

    //canceling the last registered member
    public static void cancelLastRegistration() {
        if (!hasLastRegistration) {
            System.out.println("No member registered yet! ");
            return;
        }

        //reverting the counters after deletion
        totalRevenue = prevTotalRevenue;
        totalMembers = prevTotalMembers;
        basicCount = prevBasicCount;
        standardCount = prevStandardCount;
        premiumCount = prevPremiumCount;
        oneToThreeMonths = prevOnetToThree;
        fourToSixMonths = prevFourToSix;
        sevenToTwelveMonths = prevSevenToTwelve;
        ptSessionAddOn = prevPtSessionAddOn;
        lockerRentalPerMonth = prevLockerRental;
        totalVisits = prevTotalVisits;

        //confirmation
        hasLastRegistration = false;
        System.out.println("Registration for " + lastMemberName + " has been cancelled");
    }


    public static double calculateCost(double planPrice, int duration, double monthlyAddOns){
        double subtotal = (planPrice + monthlyAddOns) * duration;
        double gst = subtotal * 0.10;
        double totalPrice = subtotal+ gst;
        return totalPrice;
    }

    // making the receipt function display
    public static void receipt() {
        System.out.println("========================================");
        System.out.println("     GYM MEMBERSHIP REGISTRATION");
        System.out.println("========================================");
        System.out.println("Member Name : " + lastMemberName);
        System.out.println("Plan        : " + lastMemberPlan + "($" + String.format("%.2f", lastMemberPlanPrice) + "/mo)");
        System.out.println("duration    : " + lastMemberDuration + " months" );
        System.out.println("Add Ons     : ");

        // add ons if statements
        displayAddOns();

        // maths
        double monthlyTotal = lastMemberPlanPrice + lastMemberMonthlyAddOns;
        double gst = lastMemberSubtotal * 0.10;

        //rest of the reciept
        System.out.println("-------------------------------------------");
        System.out.println("Monthly Cost : $" + String.format("%.2f", monthlyTotal));
        System.out.println("Subtotal     : $" + String.format("%.2f", lastMemberSubtotal));
        System.out.println("GST (10%)    : $" + String.format("%.2f", gst));
        System.out.println("-------------------------------------------");
        System.out.println("TOTAL        : $" + String.format("%.2f", totalPrice));
        System.out.println("=============================================");
    }

    // HELPER FUNCTIONS//
    //add-ons as a function to call
    public static void displayAddOns(){
        if (lastMemberPT) {
            System.out.println("Personal Trainer   : " + lastMemberPtSessions + " sessions/mo ($" +
                    String.format("%.2f", ptsessionPrice * lastMemberPtSessions) + "/mo)");
        }
        if (lastMemberLocker) {
            System.out.println("Locker Rental   : Yes ($" + String.format("%.2f", lockerRentalPrice) + "/mo)" );
        }
        if (!lastMemberPT && !lastMemberLocker) {
            System.out.println("none");
        }
    }

    //function for getting plan inputs
    public static String getPlanInput(Scanner scanner) {
        System.out.println("Enter plan (Basic/Standard/Premium): ");
        String plan = scanner.next();
        while (!plan.equalsIgnoreCase("Basic")
                && !plan.equalsIgnoreCase("Standard")
                && !plan.equalsIgnoreCase("Premium")) {
            System.out.println("Invalid plan. Please try again: ");
            plan = scanner.next();
        }
        return plan;
    }

    //function for getting duration
    public static int getDurationInput(Scanner scanner) {
        System.out.println("enter the duration in months (1 - 12: ");
        int duration = scanner.nextInt();

        while (duration < 1 || duration > 12) {
            System.out.println("Invalid duration! must be within 1 and 12 months");
            duration = scanner.nextInt();
        }
        return duration;
    }

    public static double getPlanPrice(String plan) {
        if (plan.equalsIgnoreCase("Basic")) {
            return BASIC_PRICE;
        } else if (plan.equalsIgnoreCase("Standard")) {
            return STANDARD_PRICE;
        } else {
            return PREMIUM_PRICE;
        }
    }
}