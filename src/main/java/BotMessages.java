import java.util.ArrayList;

public class BotMessages {
    public BotMessages() {

    }

    private final String helpMessage = """
            This is a help message: Here are all the commands you can use\s
            /start - Lets you start the bot\s
            /iwantcrepes - Lets you order crêpes from wherever you want on campus!\s
            /members - Learn more about our members\s
            /events - Find out about all the events we're hosting this week\s
            /arrest - Want to get arrested by our cute cops to get out of class? We got your back! \s
            /help - Sending /help will result in the same message to get some help\s
            /leaderboard - Will show you the leaderboard with the points attached \s
            If you experience any issues with the bot feel free to contact @antigonewong (but she can't guarantee anything can be done about it 😢)""";

    private final String membersMessage = """
            These are all the members of L'ore and Order:\s
            Loubna - General Secretary\s
            Rishi - Treasurer\s
            Max - Professional Relations\s
            Jeanne - Internal Relations\s
            Toma - Committees & Binets\s
            Nils - Infrastructure\s
            Sienna - Communications\s
            Juliette - Events\s
            Nohan - Integration\s
            Giulia - Sports\s
            Electrons - Antigone, Ioana, Nina, Sixtine, Vlad""";

    private final Long chatId = -4746025043L;

    private final Long arrestChatId = -4639474907L;
    private final String orderInitialise = "Would you like to order some delicious crêpes? \uD83E\uDD5E\uD83E\uDD24";
    private final String chooseQuantity = "Great choice! Now select how many crêpes you'd like:";
    private final String startMessage = "Hi! Welcome to the L'ore and Order bot";
    private final String eventsMessage = """
            These are all the awesome! events we're hosting this week: \s
            Midnight Riot 🤫 - Monday Night \s
            Pub Quiz ❓ - Tuesday Afternoon \s
            Outlaws Paradise 🏝️- Wednesday Afternoon \s
            Chill and Grill: Cops on Holiday 🔥- Thursday Afternoon \s
            Courtyard Lunch 😋 - Friday Lunchtime \s 
            Bilore Party 🥳- Friday Evening \s
            Clay n Order 🎨 - Saturday Morning \s
            Brunch & Board Games 🃏 - Sunday Lunch \s
            We hope you all take the time to show up & have LOTS of fun! """;

    private final String socialMessage = "These are all our socials! Go follow us. ";
    private final String startCommand = "/start";
    private final String helpCommand = "/help";
    private final String membersCommand = "/members";
    private final String eventsCommand = "/events";
    private final String orderCommand = "/iwantcrepes";
    private final String arrestCommand = "/arrest";
    private final String cancelOrderCommand = "/cancel_Ru1C1HXqzTERViDFMAh3";
    private final String enableOrderCommand = "/enable_OfkWvXPKb90teVUthnsr";
    private final String cancelArrestCommand = "/cancel_arrest_ExtyE0MsAJe535F8IBPs";
    private final String enableArrestCommand = "/enable_arrest_me0WEzUd6OaLybvBXVVc";
    private final String socialCommand = "/socials";
    private final String cancelOrderMessage = "Orders are now cancelled. You cannot place orders until they have been reactivated.";
    private final String enableOrderMessage = "Orders are now enabled. You can now place orders. (Be prepared...)";
    private final String cancelArrestMessage = "Arrests have now been cancelled. Temporarily, you are not allowed to request the arrest of anyone.";
    private final String enableArrestMessage = "Arrests are now enabled";
    private final String unavailableArrestMessage = "We're very sorry but you cannot request the arrest of anyone right now \uD83D\uDE14\uD83D\uDEAB Try again later.";
    private final String unavailableOrderMessage = "We're very sorry but you cannot place orders for crêpes right now \uD83D\uDE14\uD83D\uDEAB Try again later.";

    private final String arrestMessage = "Let us know who you want to arrest \uD83D\uDEA8❓";
    private final String orderMessage = "Would you like to order?";

    private final String orderConfirmMessage = "✅ Your order has been placed! We will deliver it as soon as possible.";
    private final String arrestConfirmMessage = "The suspect will be arrested by a member of our task force at the specified time and location. ✅ ";
    private final String addRedBullCommand = "/add_redbull_rWjoUH3v1bdZ1FzNfhrd";
    private final String removeRedBullCommand = "/remove_redbull_LzfQkH76Z3WyUnfQGLjF";
    private final String addAlcoholCommand = "/add_alcohol_1euLSAGelLb35ix0WmzE";
    private final String removeAlcoholCommand = "/remove_alcohol_f12saQo55WuoOhZi0O8F";
    private final String leaderboardCommand = "/leaderboard";
    private final String editLeaderboardCommand = "/edit_leaderboard_PtkkT4Aia1RQUYrvkNfO";



    private final String addMenuCommand = "/add_menu_9TbeCr9ugLvSnfsqUwvq";
    private final String removeMenuCommand = "/remove_menu_D8RNEJ5StyouiXClZWLl";
    private final Long maxID = 7052570329L;
    private final Long nohanID = 5353830686L;
    private final Long antigoneID = 8196145247L;

    public Long getAntigoneOutputID() {
        return antigoneOutputID;
    }

    private final Long antigoneOutputID = 7188341131L;

    private final Long loubnaID = 7012030352L;

    private String leaderboardString = "Prison Break is officially live!\n" +
            "Players are joining, challenges are unlocking, and the battle for the top spot is about to begin.\n" +
            "Stay tuned – the first leaderboard update will be posted tonight!";

    public String getStartCommand() {
        return startCommand;
    }

    public String getHelpCommand() {
        return helpCommand;
    }

    public String getMembersCommand() {
        return membersCommand;
    }

    public String getEventsCommand() {
        return eventsCommand;
    }

    public String getOrderCommand() {
        return orderCommand;
    }
    public String getHelpMessage() {
        return helpMessage;
    }

    public String getMembersMessage() {
        return membersMessage;
    }

    public String getArrestCommand() {return arrestCommand; }

    public String getOrderInitialise() {
        return orderInitialise;
    }
    public String getOrderMessage() {return orderMessage;}
    public String getArrestConfirmMessage() {
        return arrestConfirmMessage;
    }
    public Long getChatId() {
        return chatId;
    }

    public String getAdminOrderMessage(String name, String item, int quantity, String location, String specialRequest) {
        return String.format(
                """
                        You have received an order with the following details:\s
                        Name: %s
                        Item: %s
                        Quantity: %d
                        Location: %s
                        Special Requests: %s""",
                name, item, quantity, location, specialRequest
        );
    }

    public String getUserOrderMessage(String item, int quantity, String location, String specialRequest) {
        return String.format(
                """
                        You have input an order with the following details 🛒📋:\s
                        Item: %s
                        Quantity: %d
                        Location: %s
                        Special Requests: %s""",
                item, quantity, location, specialRequest
        );
    }

    public String getUserArrestMessage(String name, String location, String time) {
        return String.format(
                """
                       Your arrest details are as follows  ✍️👮‍♂️: \s
                       Name: %s
                       Location: %s
                       Time: %s
                       """,
                name, location, time
        );
    }

    public String getAdminArrestMessage(String police, String name, String location, String time) {
        return String.format(
                """
                       %s has requested the arrest with the following details ✍️👮‍♂️: \s
                       Name: %s
                       Location: %s
                       Time: %s
                       """,
                police, name, location, time
        );
    }
    public String getStartMessage() {
        return startMessage;
    }

    public String getEventsMessage() {
        return eventsMessage;
    }

    public String getChooseQuantity() {
        return chooseQuantity;
    }

    public String getCancelOrderMessage() {
        return cancelOrderMessage;
    }

    public String getCancelOrderCommand() {
        return cancelOrderCommand;
    }

    public String getUnavailableOrderMessage() {
        return unavailableOrderMessage;
    }

    public String getEnableOrderCommand() {
        return enableOrderCommand;
    }

    public String getEnableOrderMessage() {
        return enableOrderMessage;
    }

    public String getSocialMessage() {
        return socialMessage;
    }

    public String getSocialCommand() {
        return socialCommand;
    }

    public Long getArrestChatId() {
        return arrestChatId;
    }

    public String getArrestMessage() {
        return arrestMessage;
    }

    public String getCancelArrestCommand() {
        return cancelArrestCommand;
    }

    public String getEnableArrestCommand() {
        return enableArrestCommand;
    }

    public String getCancelArrestMessage() {
        return cancelArrestMessage;
    }

    public String getEnableArrestMessage() {
        return enableArrestMessage;
    }

    public String getUnavailableArrestMessage() {
        return unavailableArrestMessage;
    }

    public String getAddRedBullCommand() {
        return addRedBullCommand;
    }

    public String getRemoveRedBullCommand() {
        return removeRedBullCommand;
    }

    public String getAddAlcoholCommand() {
        return addAlcoholCommand;
    }

    public String getRemoveAlcoholCommand() {
        return removeAlcoholCommand;
    }

    public String getOrderConfirmMessage() {
        return orderConfirmMessage;
    }

    public String getLeaderboardCommand() {
        return leaderboardCommand;
    }

    public String getEditLeaderboardCommand() {
        return editLeaderboardCommand;
    }

    public String getLeaderboardString() {
        return leaderboardString;
    }

    public void setLeaderboardString(String leaderboardString) {
        this.leaderboardString = leaderboardString;
    }

    public Long getMaxID() {
        return maxID;
    }

    public Long getNohanID() {
        return nohanID;
    }

    public Long getAntigoneID() {
        return antigoneID;
    }

    public String getAddMenuCommand() {
        return addMenuCommand;
    }

    public String getRemoveMenuCommand() {
        return removeMenuCommand;
    }
    public Long getLoubnaID() {
        return loubnaID;
    }

}
