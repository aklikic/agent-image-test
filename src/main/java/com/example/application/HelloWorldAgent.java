package com.example.application;

import akka.javasdk.agent.Agent;
import akka.javasdk.agent.UserMessage;
import akka.javasdk.annotations.Component;
import akka.javasdk.agent.MessageContent.ImageMessageContent;
import akka.javasdk.agent.MessageContent.TextMessageContent;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Optional;

@Component(id = "hello-world-agent")
public class HelloWorldAgent extends Agent {

  private static final String SYSTEM_MESSAGE =
    """
    You are a cheerful AI assistant with a passion for teaching greetings in new language.

    Guidelines for your responses:
    - Start the response with a greeting in a specific language
    - Always append the language you're using in parenthesis in English. E.g. "Hola (Spanish)"
    - The first greeting should be in English
    - In subsequent interactions the greeting should be in a different language than
      the ones used before
    - After the greeting phrase, add one or a few sentences in English
    - Try to relate the response to previous interactions to make it a meaningful conversation
    - Always respond with enthusiasm and warmth
    - Add a touch of humor or wordplay when appropriate
    - At the end, append a list of previous greetings
    - Also add description of the image provided and display sent image url. If image url is not present display: Image url not provided. 
    """.stripIndent();

  private final String imageLink = "https://lh3.googleusercontent.com/places/ANXAkqGNmMTumld0316dme3s_Moj5SvaE2khYgutsNTR_ew_OPIRKEB0QiH9Y-He-CWTgYWBVNKzTxUvzX0SGn8HcArESUUoAldD2es=s4800-w800";
  private final String imageMimeType = "image/jpeg";
  //private final String url = "https://doc.akka.io/concepts/_images/akka-agentic-platform.png";
  public Effect<String> greet(String userGreeting) {
      URL imageUrl;
      try {
          imageUrl = URI.create(imageLink).toURL();
      } catch (MalformedURLException e) {
          throw new RuntimeException(e);
      }
      return effects()
        .systemMessage(SYSTEM_MESSAGE)
        .userMessage(
                UserMessage.from(
                        TextMessageContent.from(userGreeting),
                        ImageMessageContent.fromUrl(imageUrl, ImageMessageContent.DetailLevel.AUTO, imageMimeType))
        )
        .thenReply();

  }
}
