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

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

import commons.Event;
import commons.Expense;
import commons.Quote;
import commons.User;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;
import org.glassfish.jersey.client.ClientConfig;

public class ServerUtils {

	private static final String SERVER = "http://localhost:8080/";

	public void getQuotesTheHardWay() throws IOException, URISyntaxException {
		var url = new URI("http://localhost:8080/api/quotes").toURL();
		var is = url.openConnection().getInputStream();
		var br = new BufferedReader(new InputStreamReader(is));
		String line;
		while ((line = br.readLine()) != null) {
			System.out.println(line);
		}
	}

	public List<Quote> getQuotes() {
		return ClientBuilder.newClient(new ClientConfig()) //
				.target(SERVER).path("api/quotes") //
				.request(APPLICATION_JSON) //
				.accept(APPLICATION_JSON) //
                .get(new GenericType<List<Quote>>() {});
	}

	public Quote addQuote(Quote quote) {
		return ClientBuilder.newClient(new ClientConfig()) //
				.target(SERVER).path("api/quotes") //
				.request(APPLICATION_JSON) //
				.accept(APPLICATION_JSON) //
				.post(Entity.entity(quote, APPLICATION_JSON), Quote.class);
	}

	public Event getEventById(long id){
		return ClientBuilder.newClient(new ClientConfig()) //
				.target(SERVER).path("api/v1/events/" + id) //
				.request(APPLICATION_JSON) //
				.accept(APPLICATION_JSON) //
				.get(new GenericType<Event>() {});
	}

	public List<Expense> getExpenses(long id){
		return ClientBuilder.newClient(new ClientConfig()) //
				.target(SERVER).path("/api/v1/events/" + id + "/expenses/") //
				.request(APPLICATION_JSON) //
				.accept(APPLICATION_JSON) //
				.get(new GenericType<List<Expense>>() {});
	}

	public void addExpense(long eventId, Expense expense) {
		String queryParams =
				"?title=" + URLEncoder.encode(expense.getTitle(), StandardCharsets.UTF_8) +
						"&amount=" + expense.getAmount() +
						"&payer=" + expense.getPayer().getId() +
						"&event=" + eventId;
		if (expense.getOwingParticipants() != null && !expense.getOwingParticipants().isEmpty()) {
			String participants = expense.getOwingParticipants().stream()
					.map(User::getId)
					.map(String::valueOf)
					.collect(Collectors.joining(","));
			queryParams += "&owingParticipants=" +
					URLEncoder.encode(participants, StandardCharsets.UTF_8);
		}

		String url = SERVER + "api/v1/events/" + eventId + "/expenses" + queryParams;

		ClientBuilder.newClient(new ClientConfig())
				.target(url)
				.request()
				.post(null);
	}

	public Event getEventByInviteCode(String inviteCode){
		return ClientBuilder.newClient(new ClientConfig())
				.target(SERVER).path("api/v1/events/invite/" + inviteCode)
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.get(new GenericType<Event>(){});
	}

	public Event createEvent(String title){
		Event event = new Event(title);
		//I created a new event constructor for now, we can delete it later,
		//but I don't know how to get the User instance associated to the actual user

		return ClientBuilder.newClient(new ClientConfig())
				.target(SERVER).path("api/v1/events")
				.request(APPLICATION_JSON)
				.accept(APPLICATION_JSON)
				.post(Entity.entity(event, APPLICATION_JSON_TYPE), Event.class);

	}

}