package com.example.bookingservice.ejb;

import com.example.bookingservice.client.CatalogClient;
import com.example.bookingservice.client.UserClient;
import com.example.bookingservice.dto.BookingRequestDTO;
import com.example.bookingservice.dto.OfferDTO;
import com.example.bookingservice.dto.UserDTO;
import com.example.bookingservice.entity.Booking;
import com.example.bookingservice.rabbitmq.RabbitMQPublisher;
import com.example.bookingservice.repository.BookingRepository;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class BookingService {

    @EJB
    private BookingRepository bookingRepository;

    @EJB
    private UserClient userClient;

    @EJB
    private CatalogClient catalogClient;

    @EJB
    private RabbitMQPublisher rabbitMQPublisher;

    public String createBooking(BookingRequestDTO request) {

        UserDTO customer = userClient.getUserById(request.getCustomerId());

        if (customer == null) {
            return "Customer not found";
        }

        OfferDTO offer = catalogClient.getOfferById(request.getOfferId());

        if (offer == null) {
            return "Offer not found";
        }

        if (!offer.isActive()) {
            return "Offer is not active";
        }

        if (customer.getWalletBalance().compareTo(offer.getPrice()) < 0) {
            rabbitMQPublisher.publishNotification(
                    "Booking rejected for customer " + customer.getUsername()
                            + " because of insufficient balance"
            );

            return "Booking rejected: insufficient balance";
        }

        boolean deducted = userClient.deductWallet(customer.getId(), offer.getPrice());

        if (!deducted) {
            rabbitMQPublisher.publishNotification(
                    "Booking rejected for customer " + customer.getUsername()
                            + " because wallet deduction failed"
            );

            return "Booking rejected: wallet deduction failed";
        }

        Booking booking = new Booking();
        booking.setCustomerId(customer.getId());
        booking.setCustomerName(customer.getUsername());
        booking.setProviderId(offer.getProviderId());
        booking.setProviderName(offer.getProviderName());
        booking.setOfferId(offer.getId());

        if (offer.getCategory() != null) {
            booking.setCategoryName(offer.getCategory().getName());
        }

        booking.setPrice(offer.getPrice());
        booking.setStatus("CONFIRMED");
        booking.setBookingDate(LocalDateTime.now());

        bookingRepository.save(booking);

        rabbitMQPublisher.publishNotification(
                "Booking confirmed. Customer: " + customer.getUsername()
                        + ", Provider: " + offer.getProviderName()
                        + ", Price: " + offer.getPrice()
        );

        return "Booking confirmed successfully";
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> getBookingsByCustomer(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    public List<Booking> getBookingsByProvider(Long providerId) {
        return bookingRepository.findByProviderId(providerId);
    }
}
