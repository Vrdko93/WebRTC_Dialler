$(document).ready(function () {

	let currentCallId = null;
	
	$("#dialBtn").click(async () => {
		
	    const response =
	        await fetch(
	            "http://localhost:8080/api/calls",
	            {
	                method: "POST",
	                headers: authHeaders()
	            });
	
	    const call = await response.json();
	
	    currentCallId = call.id;
	
	    $("#callStatus").text(call.status);
		
		connectWebSocket(currentCallId);
	});
	
	$("#answerBtn").click(async () => {
	
	    const response =
	        await fetch(
	            "http://localhost:8080/api/calls/" +
	            currentCallId +
	            "/answer",
	            {
	                method: "POST",
	                headers: authHeaders()
	            });
	
	    const call = await response.json();
	
	    $("#callStatus").text(call.status);
	});
	
	$("#hangupBtn").click(async () => {
	
	    const response =
	        await fetch(
	            "http://localhost:8080/api/calls/" +
	            currentCallId +
	            "/hangup",
	            {
	                method: "POST",
	                headers: authHeaders()
	            });
	
	    const call = await response.json();
	
	    $("#callStatus").text(call.status);
	});
});