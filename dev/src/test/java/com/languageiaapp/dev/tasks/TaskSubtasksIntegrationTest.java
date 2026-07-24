package com.languageiaapp.dev.tasks;

import com.languageiaapp.dev.config.TestcontainersConfig;
import com.languageiaapp.dev.entity.Task;
import com.languageiaapp.dev.entity.User;
import com.languageiaapp.dev.enums.TaskPriority;
import com.languageiaapp.dev.enums.TaskStatus;
import com.languageiaapp.dev.repository.TaskRepository;
import com.languageiaapp.dev.repository.UserRepository;
import com.languageiaapp.dev.security.FixedUserContext;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Import(TestcontainersConfig.class)
class TaskSubtasksIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    @BeforeEach
    void cleanDb() {
        taskRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void whenTaskHasDescription_thenGeneratesSubtasks() throws Exception {
        User fixedUser = userRepository.findById(FixedUserContext.FIXED_USER_ID)
                .orElseGet(() -> userRepository.save(
                        new User(FixedUserContext.FIXED_USER_ID, FixedUserContext.FIXED_USER_EMAIL)
                ));

        Task parent = taskRepository.save(
                new Task(fixedUser, "Tarea principal", "Subtarea A. Subtarea B.", TaskPriority.NONE, TaskStatus.PENDING, null)
        );

        MockMvc mockMvc = webAppContextSetup(webApplicationContext).build();

        mockMvc.perform(post("/tasks/" + parent.getId() + "/subtasks").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$", Matchers.hasSize(2)))
                .andExpect(jsonPath("$[*].title", Matchers.hasItems("Subtarea A", "Subtarea B")));
    }

    @Test
    void whenTaskHasCommaSeparatedDescription_thenGeneratesSubtasks() throws Exception {
        User fixedUser = userRepository.findById(FixedUserContext.FIXED_USER_ID)
                .orElseGet(() -> userRepository.save(
                        new User(FixedUserContext.FIXED_USER_ID, FixedUserContext.FIXED_USER_EMAIL)
                ));

        Task parent = taskRepository.save(
                new Task(fixedUser, "Tarea principal", "Subtarea A, Subtarea B, Subtarea C", TaskPriority.NONE, TaskStatus.PENDING, null)
        );

        MockMvc mockMvc = webAppContextSetup(webApplicationContext).build();

        mockMvc.perform(post("/tasks/" + parent.getId() + "/subtasks").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$", Matchers.hasSize(3)))
                .andExpect(jsonPath("$[*].title", Matchers.hasItems("Subtarea A", "Subtarea B", "Subtarea C")));
    }
}
