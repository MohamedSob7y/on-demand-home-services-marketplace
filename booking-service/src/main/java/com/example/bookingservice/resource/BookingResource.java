package com.example.bookingservice.resource;

import com.example.bookingservice.dto.BookingRequestDTO;
import com.example.bookingservice.ejb.BookingService;
import com.example.bookingservice.entity.Booking;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/bookings")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class BookingResource {

    @EJB
    private BookingService bookingService;

    @POST
    public Response createBooking(BookingRequestDTO request) {
        String result = bookingService.createBooking(request);

        if (result.contains("confirmed")) {
            return Response.ok(result).build();
        }

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(result)
                .build();
    }

    @GET
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GET
    @Path("/customer/{customerId}")
    public List<Booking> getBookingsByCustomer(@PathParam("customerId") Long customerId) {
        return bookingService.getBookingsByCustomer(customerId);
    }

    @GET
    @Path("/provider/{providerId}")
    public List<Booking> getBookingsByProvider(@PathParam("providerId") Long providerId) {
        return bookingService.getBookingsByProvider(providerId);
    }
}
