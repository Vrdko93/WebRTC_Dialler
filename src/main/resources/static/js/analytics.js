$(document).ready(async function () {

	function formatDate(dateString) {

	    if (!dateString) {
	        return "";
	    }

	    const date = new Date(dateString);

	    return date.toLocaleString();
	}
	
    const response = await fetch(
        "http://localhost:8080/api/analytics",
        {
            headers: authHeaders()
        });

    const data = await response.json();

    $("#totalCalls").text(
        "Total Calls: " + data.totalCalls);

    $("#avgDuration").text(
        "Average Duration: " +
        Math.round(data.averageCallDuration) +
        " seconds");

    $("#greetingRate").text(
        "Greeting Rate: " +
        data.greetingRate.toFixed(1) +
        "%");

    $("#topIntent").text(
        "Top Intent: " +
        data.topIntent);
		
		const callsResponse =
		    await fetch(
		        "http://localhost:8080/api/calls",
		        {
		            headers: authHeaders()
		        });

		const calls =
		    await callsResponse.json();
			
			const tbody =
			    $("#callsTable tbody");

			calls.forEach(call => {

			    tbody.append(`
			        <tr>
			            <td>${call.id}</td>
						<td>${call.tenantId}</td>
			            <td>${call.status}</td>
			            <td>${formatDate(call.startedAt)}</td>
			            <td>${formatDate(call.endedAt)}</td>
			        </tr>
			    `);
			});
});