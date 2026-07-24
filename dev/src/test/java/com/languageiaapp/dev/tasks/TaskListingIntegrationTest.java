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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Import(TestcontainersConfig.class)
class TaskListingIntegrationTest {

	@Autowired
	private WebApplicationContext webApplicationContext;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private TaskRepository taskRepository;

	@BeforeEach
	void cleanDb() {
		// Limpieza para evitar contaminación entre tests (el contenedor MySQL se reutiliza entre tests).
		taskRepository.deleteAll();
		userRepository.deleteAll();
	}

	@Test
	void whenNoTasks_thenReturnsEmptyList() throws Exception {
		MockMvc mockMvc = webAppContextSetup(webApplicationContext).build();

		mockMvc.perform(get("/tasks").accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", Matchers.hasSize(0)));
	}

	@Test
	void whenTasksExist_thenReturnsOnlyFixedUserTasksOrderedDesc() throws Exception {
		// Arrange: asegurar usuarios
		User fixedUser = userRepository.findById(FixedUserContext.FIXED_USER_ID)
				.orElseGet(() -> userRepository.save(
						new User(FixedUserContext.FIXED_USER_ID, FixedUserContext.FIXED_USER_EMAIL)
				));

		User otherUser = userRepository.save(
				new User(java.util.UUID.randomUUID(), "other@example.com")
		);

		// Arrange: tareas para el usuario fijo (A y luego B, donde B debe ir primero)
		taskRepository.save(new Task(fixedUser, "Tarea A", null, TaskPriority.LOW, TaskStatus.PENDING, null));
		Thread.sleep(20);
		taskRepository.save(new Task(fixedUser, "Tarea B", null, TaskPriority.HIGH, TaskStatus.PENDING, null));

		// Arrange: tarea para otro usuario (no debe aparecer)
		taskRepository.save(new Task(otherUser, "Otra tarea", null, TaskPriority.MEDIUM, TaskStatus.PENDING, null));

		MockMvc mockMvc = webAppContextSetup(webApplicationContext).build();

		// Assert
		mockMvc.perform(get("/tasks").accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", Matchers.hasSize(2)))
				.andExpect(jsonPath("$[0].title").value("Tarea B"))
				.andExpect(jsonPath("$[1].title").value("Tarea A"))
				.andExpect(jsonPath("$[0].priority").value("high"))
				.andExpect(jsonPath("$[0].status").value("pending"));
	}
}

