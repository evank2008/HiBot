package features;

import net.dv8tion.jda.api.events.GenericEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public class PayFeature extends Feature{
	boolean usePrefix = true;
	String command="hi pay";
	String helpDsc="transfer funds. format: `hi pay [user] [amount]`";
	String inDepthDsc="Transfer funds to another user with the syntax `hi pay [user] [amount]`. Reference a user either by server nickname, user ID, or @ them.";
	
	@Override
	public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;
        if(event.getMessage().getContentStripped().toLowerCase().startsWith((usePrefix?"hi ":"")+command)) {
			String args = event.getMessage().getContentStripped().substring(command.length()+1+(usePrefix?3:0));
			
			/*
			 * 0. verify proper syntax (two args)
			 * 1. get user as a string and amount as a number
			 * 2. verify number is valid(is a number, is less or equal to funds, is positive (can be 0)
			 * 3. obtain user as member
			 * 		3a. find if they references an id, nick, or @
			 * 		3b. if nick, this will be tricky. good luck
			 * 4. verify that target can receive funds
			 * 5. transfer funds
			 * 6. send confirmation message of transfer(do not ping)
			 */
			
					}
	}

	@Override
	public String getCommand() {
		return command;
	}

	@Override
	public String getHelpDsc() {
		return helpDsc;
	}
	@Override
	public String getInDepthDsc() {
		return inDepthDsc;
	}

}
