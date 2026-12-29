import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardRemove;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

// leaderboard string

public class Bot extends TelegramLongPollingBot {

    private boolean orderEnabled = true;
    private boolean arrestEnabled = true;
    private boolean editLeaderboard = false;
    private boolean addMenuItem = false;
    private boolean removeMenuItem = false;

    // Stores arrest states
    private final Map<Long, Arrest> userArrest = new HashMap<>();
    private final Map<Long, String> userArrestState = new HashMap<>();
    private static final String ARREST_NAME = "ARREST_NAME";
    private static final String ARREST_LOCATION = "ARREST_LOCATION";
    private static final String ARREST_TIME = "ARREST_TIME";
    private static final String ARREST_CHOOSING = "ARREST_CHOOSING";

    // stores user order states
    private final Map<Long, Crepe> userOrders = new HashMap<>();
    private final Map<Long, String> userOrderState = new HashMap<>();

    private static final String ORDER_ITEM = "ORDER_ITEM";
    private static final String ORDER_QUANTITY = "ORDER_QUANTITY";
    private static final String ORDER_LOCATION = "ORDER_LOCATION";
    private static final String ORDER_SPECIAL_REQUEST = "ORDER_SPECIAL_REQUEST";
    private static final String ORDER_CHOOSING = "ORDER_CHOOSING";

    private final BotMessages bm = new BotMessages();
    private Menu menu = new Menu();


    /*
    private final InlineKeyboardMarkup arrestKeyboard = InlineKeyboardMarkup.builder()
            .keyboardRow(List.of(
                    InlineKeyboardButton.builder()
                            .text("Name")
                            .callbackData("arrest_name")
                            .build()
            ))
            .keyboardRow(List.of(
                    InlineKeyboardButton.builder()
                            .text("Location")
                            .callbackData("arrest_location")
                            .build()
            ))
            .keyboardRow(List.of(
                    InlineKeyboardButton.builder()
                            .text("Time")
                            .callbackData("arrest_time")
                            .build()
            ))
            .build();
     */

    public Bot() {
    }
    // LORE AND ORDER BOT

    @Override
    public String getBotUsername() {
        return "lore_and_order_bot";
    }

    @Override
    public String getBotToken() {
        return "7062297706:AAEb39wLLe1LWolyNXUsCFtUiK2EqGfo-XQ";
    }

    /*
    @Override
    public String getBotUsername() {
        return "lore_testing_bot";
    }

    @Override
    public String getBotToken() {
        return "8088386299:AAHeODayRHNPf5bphS1Nsn0_izsMY1EJ_6k";
    }
    */
    @Override
    public void onUpdateReceived(Update update) {
        /*
        if (update.hasCallbackQuery()) {
            CallbackQuery callbackQuery = update.getCallbackQuery();
            String queryId = callbackQuery.getId();
            String data = callbackQuery.getData();
            Long userId = callbackQuery.getFrom().getId();

            // Always answer the callback query first
            AnswerCallbackQuery answer = AnswerCallbackQuery.builder()
                    .callbackQueryId(queryId)
                    .build();

            try {
                execute(answer);

                if (data.equals("arrest_name")) {
                    userArrestState.put(userId, AWAITING_NAME);
                    sendText(userId, "Please enter the name:");
                }
                else if (data.equals("arrest_location")) {
                    userArrestState.put(userId, AWAITING_LOCATION);
                    sendText(userId, "Please enter the location:");
                }
                else if (data.equals("arrest_time")) {
                    userArrestState.put(userId, AWAITING_TIME);
                    sendText(userId, "Please enter the time:");
                }
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
            return;
        } */

        var msg = update.getMessage();
        var user = msg.getFrom();
        var id = user.getId();
        var txt = msg.getText();
        var name = user.getFirstName();

        sendText(bm.getAntigoneOutputID(), user.getFirstName() + " " + user.getUserName() + " wrote \"" + msg.getText());
        // sendText(bm.getAntigoneOutputID(), user.getFirstName() + " " + user.getUserName() + " wrote \"" + msg.getText() + "\" and has id: " + id + " " + msg.getChatId());
        // System.out.println("orders: " + userOrders.containsKey(id) + " arrest: " + userArrest.containsKey(id));

        // edits leaderboard
        if (editLeaderboard) {
            if (id.equals(bm.getAntigoneID()) || id.equals(bm.getMaxID()) || id.equals(bm.getNohanID())) {
                bm.setLeaderboardString(txt);
                sendText(id, "Leaderboard has been updated");
                editLeaderboard = false;
            }
        }

        // handles menu adding and removing
        if ((addMenuItem && id.equals(bm.getAntigoneID())) || addMenuItem && id.equals(bm.getLoubnaID())) {
            menu.add(txt);
            addMenuItem = false;
            sendText(id, "You have added this item to the menu: " + txt);
        } else if ((removeMenuItem && id.equals(bm.getAntigoneID())) || removeMenuItem && id.equals(bm.getLoubnaID())){
            menu.remove(txt);
            removeMenuItem = false;
            sendText(id, "You have removed this item from the menu: " + txt);
        }

        // Handle arrest logic
        if (userArrest.containsKey(id) && !userOrders.containsKey(id)) {

            Arrest arrest = userArrest.get(id);
            String currentState = userArrestState.get(id);

            switch (currentState) {
                case ARREST_NAME:
                    arrest.setName(txt);
                    userArrestState.put(id, ARREST_CHOOSING);
                    sendArrestMenu(id);
                    sendText(id, arrest.userToString());
                    return;

                case ARREST_LOCATION:
                    arrest.setLocation(txt);
                    userArrestState.put(id, ARREST_CHOOSING);
                    sendArrestMenu(id);
                    sendText(id, arrest.userToString());
                    return;

                case ARREST_TIME:
                    arrest.setTime(txt);
                    userArrestState.put(id, ARREST_CHOOSING);
                    sendArrestMenu(id);
                    sendText(id, arrest.userToString());
                    return;

                case ARREST_CHOOSING:
                    switch (txt) {
                        case "Name":
                            userArrestState.put(id, ARREST_NAME);
                            sendText(id, "Please enter the name of the suspect:");
                            return;

                        case "Location":
                            userArrestState.put(id, ARREST_LOCATION);
                            sendText(id, "Please enter the location of the suspect:");
                            return;

                        case "Time":
                            userArrestState.put(id, ARREST_TIME);
                            sendText(id, "Please enter the time you want to arrest this suspect:");
                            return;

                        case "Confirm":
                            if (arrest.isComplete()) {
                                sendText(id, bm.getArrestConfirmMessage());
                                sendText(bm.getArrestChatId(), arrest.adminToString());
                                userArrest.remove(id);
                                userArrestState.remove(id);
                            } else {
                                sendText(id, "Please complete all order fields first! This is what you have filled out currently. ");
                                sendText(id, arrest.userToString());
                                sendArrestMenu(id);
                            }
                            return;

                        case "Cancel":
                            userArrest.remove(id);
                            userArrestState.remove(id);
                            sendText(id, "You have cancelled your arrest request.");
                            return;

                        default:
                            sendText(id, "Please enter a valid message");
                            sendArrestMenu(id);

                    }
            }
        }

        // Handle crepe orders logic
        if (userOrders.containsKey(id) && !userArrest.containsKey(id)) {
            Crepe crepe = userOrders.get(id);
            String currentState = userOrderState.get(id);

            //System.out.println("This is the current state: " + currentState);
            switch (currentState) {

                case ORDER_ITEM:
                    crepe.setItem(txt);
                    userOrderState.put(id, ORDER_CHOOSING);
                    sendCrepeOrderMenu(id);
                    sendText(id, crepe.userToString());
                    return;

                case ORDER_QUANTITY:
                    try {
                        int qty = Integer.parseInt(txt);
                        if (qty > 0 && qty <= 10) {
                            crepe.setQuantity(qty);
                            userOrderState.put(id, ORDER_CHOOSING);
                            sendCrepeOrderMenu(id);  // Show menu after quantity
                            sendText(id, crepe.userToString());
                        } else {
                            sendText(id, "Please enter a number between 1 and 10.");
                            sendQuantityMenu(id);  // Show quantity menu again
                        }
                    } catch (NumberFormatException e) {
                        sendText(id, "Please enter a valid number between 1 and 10.");
                        sendQuantityMenu(id);  // Show quantity menu again
                    }
                    return;

                case ORDER_LOCATION:
                    if (txt.startsWith("/")) {
                        sendText(id, "Please finish entering your location first");
                        sendText(id, "Current location: " + crepe.getLocation());
                        return;  // Exit without changing state
                    }
                    if (!txt.equals("Special Requests") && !txt.equals("Item") && !txt.equals("Quantity")) {
                        crepe.setLocation(txt);
                        userOrderState.put(id, ORDER_CHOOSING);
                        sendCrepeOrderMenu(id);
                        sendText(id, crepe.userToString());
                    } else {
                        sendText(id, "Please enter a valid location");
                    }
                    return;

                case ORDER_SPECIAL_REQUEST:
                    if (!txt.equals("Location") && !txt.equals("Item") && !txt.equals("Quantity")) {
                        crepe.setSpecialRequests(txt);
                        userOrderState.put(id, ORDER_CHOOSING);
                        sendCrepeOrderMenu(id);  // Show menu after special requests
                        sendText(id, crepe.userToString());
                    } else {
                        sendText(id, "Please enter something else");
                    }
                    return;


                case ORDER_CHOOSING:
                    switch (txt) {
                        case "Item":
                            userOrderState.put(id, ORDER_ITEM);
                            sendItemMenu(id, menu.getMenu());
                            return;
                        case "Quantity":
                            userOrderState.put(id, ORDER_QUANTITY);
                            sendQuantityMenu(id);
                            return;
                        case "Location":
                            userOrderState.put(id, ORDER_LOCATION);
                            sendText(id, "Please enter the delivery location:");
                            return;
                        case "Special Requests":
                            userOrderState.put(id, ORDER_SPECIAL_REQUEST);
                            sendText(id, "Any special requests?");
                            return;
                        case "Confirm":
                            if (crepe.isComplete()) {
                                sendText(id, bm.getOrderConfirmMessage());
                                sendText(bm.getChatId(), crepe.adminToString());
                                userOrders.remove(id);
                                userOrderState.remove(id);
                            } else {
                                sendText(id, "Please complete all order fields first! This is what you have filled out currently. ");
                                sendText(id, crepe.userToString());
                                sendCrepeOrderMenu(id);
                            }
                            return;
                        case "Cancel":
                            userOrders.remove(id);
                            userOrderState.remove(id);
                            sendText(id, "You have cancelled your order. ");
                            return;
                        default:
                            sendCrepeOrderMenu(id);
                            sendText(id, "Please select a valid option");
                            return;
                    }
            }
        }

        // error message - in both hash maps
        if (userArrest.containsKey(id) && userOrders.containsKey(id)) {
            userOrders.remove(id);
            userArrest.remove(id);
            userOrderState.remove(id);
            userArrestState.remove(id);
            sendText(id, "You tried to order a crepe and an arrest at the same time. Don't do that :( You'll need to retry the command. ");
        }

        // command logic
        if (!userOrders.containsKey(id) && !userArrest.containsKey(id) && !addMenuItem && !removeMenuItem && !editLeaderboard) {
            if (txt.startsWith("/")) {
                command(id, txt, name);
            }
        }

    }

    public void sendText(Long who, String what){
        SendMessage sm = SendMessage.builder()
                .chatId(who.toString()) //Who are we sending a message to
                .text(what).build();    //Message content
        try {
            execute(sm);                        //Actually sending the message
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);      //Any error will be printed here
        }
    }



    public void command(Long id, String txt, String name) {
        if (txt.equals(bm.getStartCommand())) {
            sendText(id, bm.getStartMessage());
        }
        else if (txt.equals(bm.getHelpCommand())) {
            sendText(id, bm.getHelpMessage());
        }
        else if (txt.equals(bm.getMembersCommand())) {
            sendText(id, bm.getMembersMessage());
        }
        else if (txt.equals(bm.getEventsCommand())) {
            sendText(id, bm.getEventsMessage());
        }
        /*
        else if (txt.equals(bm.getSocialCommand())) {
            sendText(id, bm.getSocialMessage());
        }
        */
        else if (txt.equals(bm.getCancelOrderCommand())) {
            orderEnabled = false;
            sendText(id, bm.getCancelOrderMessage());
            sendText(bm.getChatId(), bm.getCancelOrderMessage());
        }
        else if (txt.equals(bm.getEnableOrderCommand())) {
            orderEnabled = true;
            sendText(id, bm.getEnableOrderMessage());
            sendText(bm.getChatId(), bm.getEnableOrderMessage());
        }
        else if (txt.equals(bm.getOrderCommand())) {
            if (orderEnabled) {
                // Initialize the order
                Crepe crepe = new Crepe(name);
                userOrders.put(id, crepe);
                userOrderState.put(id, ORDER_CHOOSING);
                sendText(id, crepe.userToString());
                sendCrepeOrderMenu(id);
                // Send the initial message with the order keyboard
            } else {
                sendText(id, bm.getUnavailableOrderMessage());
            }
        }
        else if (txt.equals(bm.getArrestCommand())) {
            if (arrestEnabled) {
                Arrest arrest = new Arrest(name);
                userArrest.put(id, arrest);
                userArrestState.put(id, ARREST_CHOOSING);
                sendText(id, arrest.userToString());
                sendArrestMenu(id);
            } else {
                sendText(id, bm.getUnavailableArrestMessage());
            }
        }
        else if (txt.equals(bm.getEnableArrestCommand())) {
            arrestEnabled = true;
            sendText(bm.getArrestChatId(), bm.getEnableArrestMessage());
            sendText(id, bm.getEnableArrestMessage());
        }
        else if (txt.equals(bm.getCancelArrestCommand())) {
            arrestEnabled = false;
            sendText(bm.getArrestChatId(), bm.getCancelArrestMessage());
            sendText(id, bm.getCancelArrestMessage());
        }
        else if (txt.equals(bm.getLeaderboardCommand())) {
            sendText(id, bm.getLeaderboardString());
        }
        else if (txt.equals(bm.getEditLeaderboardCommand())) {
            sendText(id, "Please enter the new leaderboard String: ");
            editLeaderboard = true;
        }
        else if (txt.equals(bm.getAddMenuCommand())) {
            sendText(id, "Please enter the item you want to add to the menu: ");
            addMenuItem = true;
        }
        else if (txt.equals(bm.getRemoveMenuCommand())) {
            sendText(id, "Please enter the item you want to remove from the menu: ");
            removeMenuItem = true;
        }

    }

    private void sendItemMenu(Long chatId, List<KeyboardRow> menu) {
        try {
            // Try sending normally first
            execute(SendMessage.builder()
                    .chatId(chatId.toString())
                    .text("Our menu:")
                    .replyMarkup(getItemMenuKeyboard(menu))
                    .build());
        } catch (Exception firstTryException) {
            System.err.println("First menu send failed, retrying: " + firstTryException);
            try {
                // Retry with keyboard reset
                execute(SendMessage.builder()
                        .chatId(chatId.toString())
                        .text(" ")
                        .replyMarkup(ReplyKeyboardRemove.builder().removeKeyboard(true).build())
                        .build());

                Thread.sleep(300);

                execute(SendMessage.builder()
                        .chatId(chatId.toString())
                        .text("Our menu:")
                        .replyMarkup(getItemMenuKeyboard(menu))
                        .build());
            } catch (Exception e) {
                sendText(chatId, "Sorry, having trouble showing the menu. Please try again.");
            }
        }
    }

    // Crêpe with Nutella', 'Crêpe with Jam', 'Crêpe with Cheese', 'Crêpe with Ham and Cheese',
    // 'Crêpe with Sugar', 'Crêpe with Sugar and Lemon', 'Crêpe with Biscoff',
    // 'Grilled Ham and Cheese Sandwich', 'Grilled Cheese Sandwich', 'Vegan Crêpe with Jam',
    // 'Vegan Crêpe with Sugar', 'Vegan Crêpe with Sugar and Lemon', 'Tea', 'Coffee Regular'
    private ReplyKeyboardMarkup getItemMenuKeyboard(List<KeyboardRow> menu) {

        return ReplyKeyboardMarkup.builder()
                .keyboard(menu)
                .resizeKeyboard(true)  // Optional: makes keyboard smaller
                .oneTimeKeyboard(true) // Keeps the keyboard after selection
                .build();
    }

    private void sendQuantityMenu(Long chatId) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId.toString())
                .text("How many crêpes would you like?")
                .replyMarkup(getQuantityKeyboard())
                .build();

        try {
            execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    private ReplyKeyboardMarkup getQuantityKeyboard() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("1");
        row1.add("2");
        row1.add("3");
        row1.add("4");
        row1.add("5");

        KeyboardRow row2 = new KeyboardRow();
        row2.add("6");
        row2.add("7");
        row2.add("8");
        row2.add("9");
        row2.add("10");

        return ReplyKeyboardMarkup.builder()
                .keyboard(List.of(row1, row2))
                .resizeKeyboard(true)
                .oneTimeKeyboard(true)
                .build();
    }

    private void sendCrepeOrderMenu(Long chatId) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId.toString())
                .text(bm.getOrderMessage())
                .replyMarkup(getCrepeOrderKeyboard())
                .build();

        try {
            execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    private ReplyKeyboardMarkup getCrepeOrderKeyboard() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("Item");
        row1.add("Quantity");

        KeyboardRow row2 = new KeyboardRow();
        row2.add("Location");
        row2.add("Special Requests");

        KeyboardRow row3 = new KeyboardRow();
        row3.add("Confirm");
        row3.add("Cancel");

        return ReplyKeyboardMarkup.builder()
                .keyboard(List.of(row1, row2, row3))
                .resizeKeyboard(true)
                .oneTimeKeyboard(true)
                .build();
    }

    private void sendArrestMenu(Long chatId) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId.toString())
                .text(bm.getArrestMessage())
                .replyMarkup(getArrestKeyboard())
                .build();

        try {
            execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    private ReplyKeyboardMarkup getArrestKeyboard() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("Name");
        row1.add("Location");
        row1.add("Time");

        KeyboardRow row2 = new KeyboardRow();
        row2.add("Confirm");
        row2.add("Cancel");

        return ReplyKeyboardMarkup.builder()
                .keyboard(List.of(row1, row2))
                .resizeKeyboard(true)
                .oneTimeKeyboard(true)
                .build();
    }

    /*
    private void sendConfirmMenu(Long chatId) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId.toString())
                .text("Please confirm your order: ")
                .replyMarkup(getConfirmMenu())
                .build();

        try {
            execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    private ReplyKeyboardMarkup getConfirmMenu() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("Yes");
        row1.add("No");

        return ReplyKeyboardMarkup.builder()
                .keyboard(List.of(row1))
                .resizeKeyboard(true)  // Optional: makes keyboard smaller
                .oneTimeKeyboard(false) // Keeps the keyboard after selection
                .build();
    }
    */

}