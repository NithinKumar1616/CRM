package com.trasng.support.service;
import com.trasng.support.entity.Ticket;
import com.trasng.support.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class SupportService {
    @Autowired
    private TicketRepository ticketRepository;
    public List<Ticket> getTickets(String status) {
        if (status != null) {
            return ticketRepository.findByStatus(status);
        }
        return ticketRepository.findAll();
    }
    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }
    public void seedTickets(List<Ticket> tickets) {
        if (!ticketRepository.findAll().isEmpty()) return;
        ticketRepository.saveAll(tickets);
    }
}




