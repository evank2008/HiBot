package features;

import java.util.List;

import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.entities.channel.unions.MessageChannelUnion;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public class MemberFinder {

	public static Member getMember(String inputt, MessageReceivedEvent event) throws Exception {
		//input must be an @ or an id
		String input = inputt.strip();
		TextChannel ch = event.getChannel().asTextChannel();
		Member mem = null;
		//1. by mention
		mem = getMemberFromMention(input, ch);
		if(mem!=null) return mem;
		//2. by id
		mem = getMemberFromId(input, ch);
		if(mem!=null) return mem;
		//3. by nick
		mem = getMemberFromNick(input, ch);
		if(mem!=null) return mem;
		
		return null;
		}
	public static Member getMemberFromMention(String input, TextChannel ch) throws Exception {
			return getMemberFromNick(input.substring(1),ch);
		}
	public static Member getMemberFromId(String id, TextChannel ch) {
		for(Member mem: ch.getMembers()) {
			
			if(mem.getId().equals(id)) return mem;
		}
		return null;
	}
	public static Member getMemberFromNick(String nick, TextChannel ch) throws Exception{
		Member m = null;
		for(Member mem: ch.getMembers()) {
			if(mem.getEffectiveName().equalsIgnoreCase(nick)) {
				if(m==null) m=mem;
				else throw new Exception("Multiple name matches for name: "+nick);
			}
		}
		return m;
	}

}
