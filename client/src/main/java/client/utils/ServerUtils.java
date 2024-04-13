/*
 * Copyright 2021 Delft University of Technology
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package client.utils;

import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;
import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON_TYPE;

import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

import commons.Event;
import commons.Expense;
import commons.User;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Form;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.client.ClientConfig;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

public class ServerUtils {

	private ConfigReader configReader;

	private static String server = "";

	private static StompSession session;

	public void setServer(String serverURL) {
		server = serverURL;
	}

	public void setWsServer(String wsServerURL) {
		session = connect(wsServerURL);
	}

	public Event getEventById(long id){
		return ClientBuilder.newClient(new ClientConfig()) //
				.target(server).path("api/v1/events/" + id) //
				.request(APPLICATION_JSON) //
				.accept(APPLICATION_JSON) //
				.get(new GenericType<Event>() {});
	}

	public List<Expense> getExpenses(long id){
		return ClientBuilder.newClient(new ClientConfig()) //
				.target(server).path("/api/v1/events/" + id + "/expenses/") //
				.request(APPLICATION_JSON) //
				.accept(APPLICATION_JSON) //
				.get(new GenericType<List<Expense>>() {});
	}

	public List<User> getUsers(long id){
		return ClientBuilder.newClient(new ClientConfig()) //
				.target(server).path("/api/v1/events/" + id + "/users") //
				.request(APPLICATION_JSON) //
				.accept(APPLICATION_JSON) //
				.get(new GenericType<List<User>>() {});
	}

	public Expense addExpense(long eventId, Expense expense) {
		return ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/events/" + eventId + "/expenses")
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.post(Entity.entity(expense, APPLICATION_JSON_TYPE), Expense.class);
	}

	public Event getEventByInviteCode(String inviteCode){
		return ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/events/invite/" + inviteCode)
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.get(new GenericType<Event>(){});
	}

	public Event createEvent(String title){
		Event event = new Event(title);
		//I created a new event constructor for now, we can delete it later,
		//but I don't know how to get the User instance associated to the actual user

		return ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/events")
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.post(Entity.entity(event, APPLICATION_JSON_TYPE), Event.class);

	}

	public Event resetInviteCode(long eventId){
		return ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/events/" + eventId + "/invite")
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.put(Entity.entity(Event.class, APPLICATION_JSON_TYPE), Event.class);
	}

	public Expense editExpense(Long eventId, Long expenseId, Expense expense) {
		return ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/events/" + eventId + "/expenses/" + expenseId)
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.put(Entity.entity(expense, APPLICATION_JSON_TYPE), Expense.class);
	}

	public void editEventTitle(Long eventId, Event updatedEvent) {
		ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/events/" + eventId)
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.put(Entity.entity(updatedEvent, APPLICATION_JSON_TYPE), Event.class);
	}

	private StompSession connect(String url) {
		var client = new StandardWebSocketClient();
		var stomp = new WebSocketStompClient(client);
		stomp.setMessageConverter(new MappingJackson2MessageConverter());
		try {
			return stomp.connect(url, new StompSessionHandlerAdapter() {
			}).get();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} catch (ExecutionException e) {
			throw new RuntimeException(e);
		}
		throw new IllegalStateException();
	}

	public <T> StompSession.Subscription registerForMessage(
			String dest, Class<T> type, Consumer<T> consumer){
		return session.subscribe(dest, new StompFrameHandler() {
			@Override
			public Type getPayloadType(StompHeaders headers) {
				return type;
			}

			@SuppressWarnings("unchecked")
			@Override
			public void handleFrame(StompHeaders headers, Object payload) {
				consumer.accept((T) payload);
			}
		});
	}

	public void send(String dest, Object o){
		session.send(dest, o);
	}

	public boolean validatePassword(String password){
		Form form = new Form();
		form.param("input", password);

		Response res =  ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/auth")
				.request()
				.post(Entity.form(form));

		// Process the response
		if (res.getStatus() == 200) {
			// Successful response, handle accordingly
			return res.readEntity(Boolean.class);
		} else {
			// Error handling
			System.err.println("Error: " + res.getStatus());
			throw new RuntimeException("Authentication response failure");
		}
	}

	public User getUserByName(String username){
		List<User> users =  ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/users")
				.request()
				.get(new GenericType<List<User>>() {});

		if (users != null){
			for (User u: users){
				if (u != null && u.getName().equals(username)){
					return u;
				}
			}
		}

		return null;
	}

	public User createUser(User user){
		return ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/users")
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.post(Entity.entity(user, APPLICATION_JSON_TYPE), User.class);
	}

	public void saveUser(User user){
		if (user == null || user.getId() == null) {
			throw new IllegalArgumentException("User needs to be created first");
		}

		ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/users/" + user.getId())
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.put(Entity.entity(user, APPLICATION_JSON_TYPE), User.class);
	}

	public List<Event> getEvents(){
		return ClientBuilder.newClient(new ClientConfig())
				.target("http://localhost:8080").path("/api/v1/events")
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.get(new GenericType<List<Event>>() {});
	}

	public boolean deleteEvent(long id){
		Response r =  ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/events/" + id)
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.delete();

		if (r.getStatus() == 200){
			return r.readEntity(Boolean.class);
		} else {
			throw new RuntimeException("Deletion failed");
		}
	}

	private static ExecutorService exec = Executors.newSingleThreadExecutor();

	public void registerEventForUpdates(Long eventId, Consumer<Event> consumer){
		if (exec.isShutdown()){
			exec = Executors.newSingleThreadExecutor();
		}
		exec.submit(() -> {
			while (!Thread.interrupted()){
				var res = ClientBuilder.newClient(new ClientConfig()) //
						.target(server).path("api/v1/events/" + eventId + "/updates")
						.request(APPLICATION_JSON)
						.accept(APPLICATION_JSON)
						.get(Response.class);
				if (res.getStatus() == 204){
					continue;
				}
				var e = res.readEntity(Event.class);
				consumer.accept(e);
			}
		});
	}

	public void stop(){
		exec.shutdownNow();
	}

	public Event addEvent(Event e){
		Response r = ClientBuilder.newClient(new ClientConfig())
				.target(server).path("api/v1/events")
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.post(Entity.json(e));

		if (r.getStatus() == 200){
			return r.readEntity(Event.class);
		} else {
			throw new RuntimeException("Failed to add an event: " + e + r);
		}
	}

	public User editUser(Long userId, User user) {
		return ClientBuilder.newClient(new ClientConfig())
				.target(server).path("/api/v1/users/" + userId)
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.put(Entity.entity(user, APPLICATION_JSON_TYPE), User.class);
	}
}
