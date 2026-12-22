package com.kiran.supportagent;

public class AgentApplication {
    public static void main(String[] args) {
        SupportAgent agent = new SupportAgent();
        System.out.println(agent.reply("Where is my order?"));
    }
}
