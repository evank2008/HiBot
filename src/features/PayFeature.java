package features;

import java.util.Random;

import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.GenericEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public class PayFeature extends Feature{
	boolean usePrefix = true;
	String command="pay";
	String helpDsc="transfer funds. format: `hi pay [user] [amount]`";
	String inDepthDsc="Transfer funds to another user with the syntax `hi pay [user] [amount]`. Reference a user either by their User ID Number or a mention(@).";
	
	@Override
	public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;
        if(event.getMessage().getContentStripped().toLowerCase().startsWith((usePrefix?"hi ":"")+command)) {
			String argsInput = event.getMessage().getContentStripped().substring(command.length()+(usePrefix?3:0));
			String[] args=null;
			if(argsInput.length()>0) args = argsInput.substring(1).split(" ");
			//			  0. verify proper syntax (two args)
			if(argsInput.length()==0||args.length<2) {
				System.out.println("syntax");
				event.getMessage().reply("Invalid syntax! Try the following: `hi pay [user] [amount]`").queue();
				return;
			}
			String userInput=args[0];
			String amountInput = args[args.length-1];
			for(int i = 1; i<args.length-1;i++) {
				userInput+=" "+args[i];
			}
			
//			  1. get user as a string and amount as a number
//			  2. verify number is valid(is a number, is less or equal to funds, is positive (can be 0)
			int amount;
			try {
				amount=Integer.parseInt(amountInput);
			} catch (Exception e) {
				event.getMessage().reply("Amount must hi be a number").queue();
				return;
			}
			if(amount>MoneyTracker.getBalance(event.getMember().getId())) {
				String s = "Can't pay more than your balance";
				if(new Random().nextInt(8)==2) s+=" broke ahh :3";
				event.getMessage().reply(s).queue();
				return;
			}
			if(amount<0) {
				event.getMessage().reply("Nice try but you can't pay someone negative hi").queue();
				return;
			}
			Member payTarget=null;
			try{
				payTarget = MemberFinder.getMember(userInput, event);
			} catch(Exception e) {
				event.getMessage().reply("Multiple \""+userInput+"\"s found in the server! Use ID instead!").queue();
				return;
			}
			if(payTarget==null) {
				event.getMessage().reply("No such user found.  Use ID if display name doesn't work.").queue();
				return;
			}
//			  3. obtain user as member
//			  		3a. find if they references an id, nick, or @
//			  		3b. if nick, this will be tricky. good luck
//			  4. verify that target can receive funds
			if(MoneyTracker.getBalance(payTarget.getId())+amount>31) {
				event.getMessage().reply(payTarget.getEffectiveName()+"'s balance can't hold all that hi").queue();
				return;
			}
//			  5. transfer funds
			boolean b = true;
			b=b&MoneyTracker.subtractMoney(event.getAuthor().getId(), amount);
			b=b&MoneyTracker.addMoney(payTarget.getId(), amount);
			
//			  6. send confirmation message of transfer(do not ping)
			if(b) {
				event.getChannel().sendMessage("Successfully wired "+amount+" hi to "+payTarget.getEffectiveName()).queue();
			} else {
				event.getChannel().sendMessage("Uhhhhhhhh error?").queue();
			}
			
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
