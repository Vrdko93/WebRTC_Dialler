$(document).ready(function () {

	$("#loginBtn").click(async () => {
	
	    const response = await fetch(
	        "http://localhost:8080/api/auth/login",
	        {
	            method: "POST",
	            headers: {
	                "Content-Type": "application/json"
	            },
	            body: JSON.stringify({
	                username: $("#username").val(),
	                password: $("#password").val()
	            })
	        });
	
	    const data = await response.json();
	
	    localStorage.setItem("token", data.token);
	
	    window.location = "call-console.html";
	});
});