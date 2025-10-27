package com.example.botcommands.powerpointutilitypack;

import com.automationanywhere.bot.service.GlobalSessionContext;
import com.automationanywhere.botcommand.BotCommand;
import com.automationanywhere.botcommand.data.Value;
import com.automationanywhere.botcommand.exception.BotCommandException;
import com.automationanywhere.commandsdk.i18n.Messages;
import com.automationanywhere.commandsdk.i18n.MessagesFactory;
import java.lang.Boolean;
import java.lang.ClassCastException;
import java.lang.Deprecated;
import java.lang.Double;
import java.lang.Object;
import java.lang.String;
import java.lang.Throwable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class AddImageToSlideCommand implements BotCommand {
  private static final Logger logger = LogManager.getLogger(AddImageToSlideCommand.class);

  private static final Messages MESSAGES_GENERIC = MessagesFactory.getMessages("com.automationanywhere.commandsdk.generic.messages");

  @Deprecated
  public Optional<Value> execute(Map<String, Value> parameters, Map<String, Object> sessionMap) {
    return execute(null, parameters, sessionMap);
  }

  public Optional<Value> execute(GlobalSessionContext globalSessionContext,
      Map<String, Value> parameters, Map<String, Object> sessionMap) {
    logger.traceEntry(() -> parameters != null ? parameters.entrySet().stream().filter(en -> !Arrays.asList( new String[] {}).contains(en.getKey()) && en.getValue() != null).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)).toString() : null, ()-> sessionMap != null ?sessionMap.toString() : null);
    AddImageToSlide command = new AddImageToSlide();
    HashMap<String, Object> convertedParameters = new HashMap<String, Object>();
    if(parameters.containsKey("filePath") && parameters.get("filePath") != null && parameters.get("filePath").get() != null) {
      convertedParameters.put("filePath", parameters.get("filePath").get());
      if(convertedParameters.get("filePath") !=null && !(convertedParameters.get("filePath") instanceof String)) {
        throw new BotCommandException(MESSAGES_GENERIC.getString("generic.UnexpectedTypeReceived","filePath", "String", parameters.get("filePath").get().getClass().getSimpleName()));
      }
    }

    if(parameters.containsKey("imagePath") && parameters.get("imagePath") != null && parameters.get("imagePath").get() != null) {
      convertedParameters.put("imagePath", parameters.get("imagePath").get());
      if(convertedParameters.get("imagePath") !=null && !(convertedParameters.get("imagePath") instanceof String)) {
        throw new BotCommandException(MESSAGES_GENERIC.getString("generic.UnexpectedTypeReceived","imagePath", "String", parameters.get("imagePath").get().getClass().getSimpleName()));
      }
    }

    if(parameters.containsKey("slideIndex") && parameters.get("slideIndex") != null && parameters.get("slideIndex").get() != null) {
      convertedParameters.put("slideIndex", parameters.get("slideIndex").get());
      if(convertedParameters.get("slideIndex") !=null && !(convertedParameters.get("slideIndex") instanceof Double)) {
        throw new BotCommandException(MESSAGES_GENERIC.getString("generic.UnexpectedTypeReceived","slideIndex", "Double", parameters.get("slideIndex").get().getClass().getSimpleName()));
      }
    }

    if(parameters.containsKey("xPos") && parameters.get("xPos") != null && parameters.get("xPos").get() != null) {
      convertedParameters.put("xPos", parameters.get("xPos").get());
      if(convertedParameters.get("xPos") !=null && !(convertedParameters.get("xPos") instanceof Double)) {
        throw new BotCommandException(MESSAGES_GENERIC.getString("generic.UnexpectedTypeReceived","xPos", "Double", parameters.get("xPos").get().getClass().getSimpleName()));
      }
    }

    if(parameters.containsKey("yPos") && parameters.get("yPos") != null && parameters.get("yPos").get() != null) {
      convertedParameters.put("yPos", parameters.get("yPos").get());
      if(convertedParameters.get("yPos") !=null && !(convertedParameters.get("yPos") instanceof Double)) {
        throw new BotCommandException(MESSAGES_GENERIC.getString("generic.UnexpectedTypeReceived","yPos", "Double", parameters.get("yPos").get().getClass().getSimpleName()));
      }
    }

    if(parameters.containsKey("width") && parameters.get("width") != null && parameters.get("width").get() != null) {
      convertedParameters.put("width", parameters.get("width").get());
      if(convertedParameters.get("width") !=null && !(convertedParameters.get("width") instanceof Double)) {
        throw new BotCommandException(MESSAGES_GENERIC.getString("generic.UnexpectedTypeReceived","width", "Double", parameters.get("width").get().getClass().getSimpleName()));
      }
    }

    if(parameters.containsKey("height") && parameters.get("height") != null && parameters.get("height").get() != null) {
      convertedParameters.put("height", parameters.get("height").get());
      if(convertedParameters.get("height") !=null && !(convertedParameters.get("height") instanceof Double)) {
        throw new BotCommandException(MESSAGES_GENERIC.getString("generic.UnexpectedTypeReceived","height", "Double", parameters.get("height").get().getClass().getSimpleName()));
      }
    }

    if(parameters.containsKey("fillSlide") && parameters.get("fillSlide") != null && parameters.get("fillSlide").get() != null) {
      convertedParameters.put("fillSlide", parameters.get("fillSlide").get());
      if(convertedParameters.get("fillSlide") !=null && !(convertedParameters.get("fillSlide") instanceof Boolean)) {
        throw new BotCommandException(MESSAGES_GENERIC.getString("generic.UnexpectedTypeReceived","fillSlide", "Boolean", parameters.get("fillSlide").get().getClass().getSimpleName()));
      }
    }

    try {
      Optional<Value> result =  Optional.ofNullable(command.action((String)convertedParameters.get("filePath"),(String)convertedParameters.get("imagePath"),(Double)convertedParameters.get("slideIndex"),(Double)convertedParameters.get("xPos"),(Double)convertedParameters.get("yPos"),(Double)convertedParameters.get("width"),(Double)convertedParameters.get("height"),(Boolean)convertedParameters.get("fillSlide")));
      return logger.traceExit(result);
    }
    catch (ClassCastException e) {
      throw new BotCommandException(MESSAGES_GENERIC.getString("generic.IllegalParameters","action"));
    }
    catch (BotCommandException e) {
      logger.fatal(e.getMessage(),e);
      throw e;
    }
    catch (Throwable e) {
      logger.fatal(e.getMessage(),e);
      throw new BotCommandException(MESSAGES_GENERIC.getString("generic.NotBotCommandException",e.getMessage()),e);
    }
  }

  public Map<String, Value> executeAndReturnMany(GlobalSessionContext globalSessionContext,
      Map<String, Value> parameters, Map<String, Object> sessionMap) {
    return null;
  }
}
