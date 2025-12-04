package com.example.tp7.web;

import com.example.tp7.service.PhoneManager;
import com.example.tp7.service.dto.PhoneDTO;
import com.example.tp7.service.dto.PhoneInput;
import lombok.AllArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@Controller
@AllArgsConstructor
public class PhoneGraphQLController {
    private final PhoneManager phoneManager;
    private final Sinks.Many<PhoneDTO> phoneSink = Sinks.many().multicast().onBackpressureBuffer();
    private final Sinks.Many<Long> deleteSink = Sinks.many().multicast().onBackpressureBuffer();

    @QueryMapping
    public PhoneDTO getPhoneById(@Argument Long id) {
        return phoneManager.getPhoneById(id);
    }

    @QueryMapping
    public PhoneDTO getPhoneByIMEI(@Argument String imei) {
        return phoneManager.getPhoneByIMEI(imei);
    }

    @QueryMapping
    public Iterable<PhoneDTO> getPhones() {
        return phoneManager.getPhones();
    }

    @QueryMapping
    public Iterable<PhoneDTO> getPhoneByModel(@Argument String model) {
        return phoneManager.getPhoneByModel(model);
    }

    @QueryMapping
    public Iterable<PhoneDTO> getPhoneByModelAndPrice(@Argument String model, @Argument Double price) {
        return phoneManager.getPhoneByModelAndPrice(model, price);
    }

    @QueryMapping
    public Iterable<PhoneDTO> getPhonesByPriceRange(@Argument Double min, @Argument Double max) {
        return phoneManager.getPhonesByPriceRange(min, max);
    }

    @MutationMapping
    public PhoneDTO savePhone(@Argument PhoneInput phone) {
        PhoneDTO saved = phoneManager.savePhone(phone);
        phoneSink.tryEmitNext(saved);
        return saved;
    }

    @MutationMapping
    public PhoneDTO updatePhone(@Argument Long id, @Argument PhoneInput phone) {
        PhoneDTO updated = phoneManager.updatePhone(id, phone);
        phoneSink.tryEmitNext(updated);
        return updated;
    }

    @MutationMapping
    public PhoneDTO updatePhonePrice(@Argument Long id, @Argument Double price) {
        PhoneDTO updated = phoneManager.updatePhonePrice(id, price);
        phoneSink.tryEmitNext(updated);
        return updated;
    }

    @MutationMapping
    public PhoneDTO deletePhone(@Argument Long id) {
        PhoneDTO deleted = phoneManager.deletePhone(id);
        deleteSink.tryEmitNext(id);
        return deleted;
    }

    @SubscriptionMapping
    public Flux<PhoneDTO> phoneAdded() {
        return phoneSink.asFlux();
    }

    @SubscriptionMapping
    public Flux<PhoneDTO> phoneUpdated() {
        return phoneSink.asFlux();
    }

    @SubscriptionMapping
    public Flux<Long> phoneDeleted() {
        return deleteSink.asFlux();
    }
}