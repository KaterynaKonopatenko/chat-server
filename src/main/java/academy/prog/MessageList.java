package academy.prog;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class MessageList {
	private static final MessageList msgList = new MessageList();

    private final Gson gson;
	private final List<Message> list = new LinkedList<>();
	
	public static MessageList getInstance() {
		return msgList;
	}
  
  	private MessageList() {
		gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();
	}
	
	public synchronized void add(Message m) {
		list.add(m);
	}
	
	public synchronized String toJSON(int n, String login) {
		if (n < 0 || n >= list.size()) return null;
		List<Message> filtered = new ArrayList<>();
		for(int i = n; i < list.size(); i++) {
			Message m = list.get(i);
			String to = m.getTo();
			String from = m.getFrom();

			if(to == null || to.equals(login) || from.equals(login)) filtered.add(m);
		}
		if(filtered.isEmpty()) return null;
		return gson.toJson(filtered);
	}
}
