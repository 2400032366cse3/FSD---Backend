package com.example.demo.config;

import com.example.demo.entity.User;
import com.example.demo.entity.Topic;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;

@Component
public class AdminSeeder implements CommandLineRunner {

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_EMAIL = "ellurusaiyaswanth@gmail.com";
    private static final String ADMIN_PASSWORD = "123456";

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TopicRepository topicRepository;

    @Override
    public void run(String... args) {
        // Ensure an admin account exists with the requested email/password.
        Optional<User> existing = userRepository.findByEmail(ADMIN_EMAIL);
        User admin;

        if (existing.isPresent()) {
            admin = existing.get();
        } else {
            admin = new User();
            admin.setUsername(ADMIN_USERNAME);
            admin.setEmail(ADMIN_EMAIL);
            admin.setRole("admin");
        }

        admin.setPassword(ADMIN_PASSWORD);
        if (admin.getUserCode() == null || admin.getUserCode().trim().isEmpty()) {
            // If not yet persisted, userCode will be filled after initial save.
            admin.setUserCode("TR");
        }
        if (admin.getCreatedAt() == null) admin.setCreatedAt(Instant.now());
        if (admin.getIsActive() == null) admin.setIsActive(true);

        admin = userRepository.save(admin);

        // If userCode placeholder, finalize it with ID.
        if ("TR".equals(admin.getUserCode())) {
            admin.setUserCode("TR" + admin.getId());
            userRepository.save(admin);
        }

        // Seed sample topics/courses
        if (topicRepository.count() == 0) {
            topicRepository.save(new Topic("Renewable Energy", "Explore solar, wind, hydro, geothermal, and bioenergy technologies for a cleaner future", "Dr. Sarah Green", "Beginner", "https://www.energy.gov/eere/renewable-energy"));
            topicRepository.save(new Topic("Waste Reduction", "Learn recycling, composting, circular economy, and zero waste strategies for sustainable living", "Prof. Michael Chen", "Beginner", "https://www.epa.gov/recycle"));
            topicRepository.save(new Topic("Eco-friendly Lifestyle Choices", "Discover sustainable transportation, food, water, and shopping habits to reduce your footprint", "Ms. Emma Rodriguez", "Beginner", "https://www.epa.gov/sustainability"));
            topicRepository.save(new Topic("Climate Change Science", "Understand climate systems, greenhouse gases, and mitigation strategies for global resilience", "Dr. James Thompson", "Intermediate", "https://www.ipcc.ch"));
            topicRepository.save(new Topic("Environmental Conservation", "Study biodiversity, habitat protection, and conservation planning for healthy ecosystems", "Prof. Lisa Park", "Intermediate", "https://www.worldwildlife.org/initiatives/conservation"));
            topicRepository.save(new Topic("Sustainable Agriculture", "Master climate-smart farming, soil health, and water-efficient food systems", "Mr. David Kumar", "Intermediate", "https://www.fao.org/sustainable-agriculture"));
            topicRepository.save(new Topic("Green Business & Entrepreneurship", "Build sustainable business models, circular supply chains, and impact-driven ventures", "Ms. Rachel Adams", "Advanced", "https://www.ellenmacarthurfoundation.org"));
            topicRepository.save(new Topic("Environmental Policy & Law", "Learn environmental regulations, climate policy, and international sustainability agreements", "Prof. Thomas Wright", "Advanced", "https://www.unep.org"));
            topicRepository.save(new Topic("Environmental Science & Technology", "Apply monitoring, pollution control, and clean technology to real-world environmental problems", "Dr. Maria Santos", "Advanced", "https://www.nature.com/subjects/environmental-science"));
            topicRepository.save(new Topic("Global Environmental Challenges", "Explore global systems, planetary boundaries, and solutions for environmental justice", "Prof. Ahmed Hassan", "Advanced", "https://www.un.org/sustainabledevelopment"));
        }
    }
}

