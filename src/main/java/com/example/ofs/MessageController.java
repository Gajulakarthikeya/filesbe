package com.example.ofs;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    // User sends a message
    @PostMapping("/send")
    public Message sendMessage(@RequestBody Message message) {
        return messageService.saveMessage(message);
    }

    // Admin fetches all messages
    @GetMapping
    public List<Message> getAllMessages() {
        return messageService.getAllMessages();
    }

    // Admin fetches a specific message
    @GetMapping("/{id}")
    public Message getMessage(@PathVariable Long id) {
        return messageService.getMessageById(id);
    }

    // Admin marks a message as viewed
    @PutMapping("/{id}/view")
    public Message markAsViewed(@PathVariable Long id) {
        return messageService.markAsViewed(id);
    }

    // Admin deletes a message
    @DeleteMapping("/{id}")
    public void deleteMessage(@PathVariable Long id) {
        messageService.deleteMessage(id);
    }
}
