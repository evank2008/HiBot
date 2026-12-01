package features;

import java.util.concurrent.TimeUnit;

import main.ControlPanel;
import main.HiBot;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.GenericEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public class TimeoutFeature extends Feature{
	boolean usePrefix = true;
	String command="timeout";
	String helpDsc="time out a member. authorization required.";
	String inDepthDsc="Time out a member. Format: `hi timeout [user] [minutes] [reason]`";
	boolean auth=false;
	
	@Override
	public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;
        if(event.getMessage().getContentStripped().toLowerCase().startsWith((usePrefix?"hi ":"")+command)) {
        	auth=false;
        	 event.getMember().getRoles().forEach(r->{if(r.getName().equals("hi killer")) {
        		 auth=true;
             }});
        	 if(!auth) {
        		 event.getMessage().reply("Unauthorized to use this command hi").queue();
        		 return;
        	 }
        	String arguments = event.getMessage().getContentStripped().substring(command.length()+(usePrefix?3:0));
			String[] args= {};
			if(!arguments.isBlank()) {
				args = arguments.substring(1).split(" ");
			}
			if(args.length<2) {
				event.getMessage().reply("Invalid syntax").queue();
				return;
			}
			try {
				Member target = MemberFinder.getMember(args[0], event);
				if(target==null) {
					event.getMessage().reply("Couldn't find that user").queue();
					return;
				}
				int mins = Integer.parseInt(args[1]);
				if(mins<0) throw new NumberFormatException();
				String reason="";
				if(args.length>2) {
					reason+=args[2];
					for(int i = 3; i<args.length;i++) {
						reason+=" "+args[i];
					}
				}
				target.timeoutFor(mins, TimeUnit.MINUTES).queue();
				String msg = "Timed out "+target.getEffectiveName()+" (#"+target.getId()+") for "+mins+" minutes.";
				if(!reason.isBlank()) msg+=" Reason: `"+reason+"`";
				event.getChannel().sendMessage(msg).queue();
				
			}catch (NumberFormatException e) {
				event.getMessage().reply("Invalid nuber of minutes").queue();
			}
			catch (Exception e) {
				event.getMessage().reply("Multiple "+args[0]+" members found").queue();
				e.printStackTrace();
				return;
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
