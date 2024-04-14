# Splitty

Splitty is an app designed for users to manage group expenses.

## Setup

1. Build and run the server:
    - `server/src/main/java/server/Main.java`

2. Build and run as many clients as you want:
    - `server/src/main/java/client/Main.java`

### Config file

There is a config file in the root directory, called `userconfig.properties`. In here, you can change the server address as well as the initial app language.

### Disabling persisting data

By default, data is set to be persistent. To make data persist in memory only, go to `server/src/main/resources/application.properties` and comment/uncomment lines as described in the file.

## Quickstart

### Creating an event

An event is where you and your friends can all add your expenses and see how much everyone has paid and still owes. To get started, we first need to create an event.

To create an event, simply enter the title of your event in the most bottom input and press the "Create new event" button! You should now go to your event's overview.

If you want to later edit the title of your event, you can click on the title at the top.

### Adding participants to your event

As you may have noticed, your event is still pretty empty. Let's start by adding some participants! At the bottom of the Participants tab, click on the "Add participant" button. Fill in the form and add your participant! Your newly created participant should now appear in the list.

To bring up the details of a participant you can click on them. This is also where you can change their details or remove them from your event.

You can add as many participants as you like! It is recommended to have at least 3 to demonstrate how expenses are split among participants.

### Adding expenses to your event

Now that we have participants added to our event, let's also add some expenses so that we can see who has paid for what, and what everyone owes each other. For that, we go to the Expenses tab.

To add an expense, click on the "Add expense" button. This should bring you to a new form where you can fill in the name of the expense, how much it cost, and which one of your participants paid for it. Once done, click "Add expense", and your expense should show up in the list.

Similar to participants, to see or change details of an expense, you can click on them. It probably doesn't need saying but, feel free to also add as many expenses as you like!

### Seeing event statistics

Back on the Participants tab, you can see that all users have a balance and a percentage next to their name. The balance is how much the user still needs to receive or owes.
- Positive (green) numbers means the user still needs to receive money.
- Negative (red) numbers means the user stills owes money.

> If an event has 3 participating users and **user 1 has paid 15 EUR**, then all users need to spend 5 EUR each. Since user 1 has already paid 15 EUR, he should still **receive 10 EUR**. User 2 and 3 are yet to pay a dime, so they both still **owe 5 EUR**.

The percentage is the share the user has had in the total costs in the event.

> Let's take the above example with 3 participants, but this time user 2 has also paid 5 EUR. Together, a total of 20 EUR has been spent. 75% of that has been paid for by user 1 and the remaining 25% was paid for by user 2. User 3 still hasn't paid a dime and has a share of 0%.

The total cost of the event can be found over on the Statistics tab.

### Inviting other users to your event

For other clients to see your event, you need to share the invite code with them. You can find the invite code on the Participants tab, somewhere near the top right.

Once you receive an invite code from a friend, you can join their event on the start screen. Towards the bottom, there's a separate input field for invite codes.

### Logging in as an admin

Admins have special privileges that normal users do not have. Not only can they see all events that have been created without the need for an invite code, they can change or delete them too, as well as import and export them.

When you start the application, you are first asked for a password. If you do not want to log in as an admin, simply click "Login". If you want to log in however, you can find a randomly generated password in the server console. Copy that, and paste it into the password input. Now if you log in, the text "Hello admin!" will be printed in your client's console, and you will have admin privileges.


## Developer comments

Due to time constraints after an unforeseen dropout of a team member, certain aspects of the application are not yet finalized or yet to be applied consistently throughout the application.

Below is a list of all features or design choices that we feel are worth highlighting:

- **Expandability.** The application is designed to be expandable. In fact, it used to have a full on user login system, which you can still see some of the remnants of. But also, things like the additional statistics or splitting expenses per person should be pretty straight forward to implement.
- **UI styling.** The Add/Edit expense scene and the Statistics tab are not yet styled. These do not yet include a live language switch either, like all other page. They are otherwise fully functional, however.
- **Custom components.** We are using a system that lets us design and use fully dynamic, custom components.
- **Modals.** Using these custom components, we created a system that allows us to bring up a modal on top of the current scene. These are currently used for the Preferences and Add Participant pages.
- **Keyboard navigation.** Pressing ESC closes the opened modal or takes you back to the previous page. Using the arrow keys to navigate does not work properly.
- **Editing the event title.** We are aware of an issue where you cannot exit out of the event title edit box without a keyboard.
- **Scalability.** Try scaling the window!
- **A select few translations are missing.** Good luck finding them though!
- **A lot of tests are missing.** We've tried to include at least some of every type, see the implementation list below.
- **Some No Live update.** Very few items don't update in real time and in such case going back out and back into the scene should do the trick.

Below are some file locations where implementations of technical requirements can be found:
- Long-Polling Example: `client/src/main/java/client/scenes/EventOverviewCtrl.java` line 261, server/src/main/java/server/api/EventController.java line 75
- Websockets Example: `client/src/main/java/client/scenes/EventParticipantsCtrl.java` line 76, setup() method
- Multiple testing methods: `server/src/test/java/server/api/EventJsonRestTest.java`, `server/src/test/java/server/api/EventControllerTest.java`
### We hope you enjoy using our application!