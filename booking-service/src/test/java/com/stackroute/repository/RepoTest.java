package com.stackroute.repository;


import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.stackroute.model.BookProperty;
import com.stackroute.model.Status;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.test.context.ActiveProfiles;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.api.InstanceOfAssertFactories.LIST;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@ActiveProfiles("test")
public class RepoTest {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private BookingRepo Repo;

    private ObjectMapper mapper = new ObjectMapper();

    @BeforeEach
    void setUp() throws Exception{
        Path resourceDirectory = Paths.get("src","test","resources");
        Path tstRes = resourceDirectory.resolve("data/eventCreate.json");
        String absolutePath = tstRes.toFile().getAbsolutePath();
        File file = new File(absolutePath);
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        mapper.setVisibility(VisibilityChecker.Std.defaultInstance().withFieldVisibility(JsonAutoDetect.Visibility.ANY));
        BookProperty[] events = mapper.readValue(file,BookProperty[].class);
        Arrays.stream(events).forEach(mongoTemplate::save);
    }


    @Test
    @DisplayName("Repository - Create Event")
    public void createEvent() throws  Exception{

        List<String> images = new ArrayList<>();
        images.add("front");
        images.add("back");
        //given
        var testEvent = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer1@gmail.com", Status.Booked);


        BookingRepo tutorRepo1 = org.mockito.Mockito.mock(BookingRepo.class);
        Mockito.when(tutorRepo1.save(any())).thenReturn(testEvent);
        // when
        var savedEvent = tutorRepo1.save(testEvent);

        //then
        then(savedEvent.getPropertyId())
                .as("Check if the Id generated for the saved Event")
                .isEqualTo("S2S01");
    }

    @Test
    @DisplayName("Repository - Find Event by Id")
    public void testFindEventsById(){

        List<String> images = new ArrayList<>();
        images.add("front");
        images.add("back");
        //given
        var testEvent = new BookProperty("S2S01",5000000, images,2500000,
                "owner1@gmail.com", "customer1@gmail.com", Status.Booked);

        BookingRepo tutorRepo1 = org.mockito.Mockito.mock(BookingRepo.class);
        Mockito.when(tutorRepo1.findById(any())).thenReturn(Optional.of(testEvent));

        // when
        Optional<BookProperty> fetchEvent = tutorRepo1.findById("S2S01");

        //then

        then("S2S01")
                .as("Validate the Id as saved same find.")
                .isEqualTo(fetchEvent.get().getPropertyId());
    }


}
